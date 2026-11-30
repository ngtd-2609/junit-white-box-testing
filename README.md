# Bài tập kiểm thử hộp trắng với JUnit

**Đề tài:** Bao phủ câu lệnh (Statement Coverage) và bao phủ đường đi
(Path Coverage) cho chương trình Java đếm số nguyên dương.

Chương trình và các ca kiểm thử được hoàn thiện với sự hỗ trợ của ChatGPT.
Phương thức [`PositiveCounter.countPositive(int a, int b)`](src/main/java/PositiveCounter.java)
có vòng lặp `for` và rẽ nhánh `if`. Số 0 không phải số dương.

**Kết quả chạy thực tế:** 4 test PASS; tất cả câu lệnh và 4/4 đường đi khả thi
của `countPositive()` được bao phủ.

## 1. Cấu trúc và môi trường

```text
.
├── .github/workflows/test.yml
├── demo/Demo.java
├── src/main/java/PositiveCounter.java
├── src/test/java/StatementCoverageTest.java
├── src/test/java/PathCoverageTest.java
├── .gitignore
├── pom.xml
└── README.md
```

- JDK 17 trở lên; Maven 3.9 trở lên.
- JUnit 5.13.4; JaCoCo 0.8.12.
- Biên dịch với `--release 17`; GitHub Actions sử dụng JDK 17.
- Đã chạy local bằng Temurin JDK 21.0.11 và Maven 3.9.9.

## 2. Chạy chương trình và kiểm thử

```sh
git clone https://github.com/ngtd-2609/junit-white-box-testing.git
cd junit-white-box-testing
mvn clean verify
```

JUnit chạy tự động và JaCoCo tạo báo cáo tại `target/site/jacoco/index.html`.
Mở lớp `PositiveCounter`, chọn dòng phương thức `countPositive(int, int)`
để xem độ phủ trong phạm vi bài tập.

Chạy demo trong Git Bash/Linux/macOS:

```sh
mkdir -p target/demo
javac --release 17 -d target/demo src/main/java/PositiveCounter.java demo/Demo.java
java -cp target/demo Demo
```

Trong PowerShell, thay lệnh đầu bằng `New-Item -ItemType Directory -Force target/demo`.
Kết quả chương trình:

```text
countPositive(5, 3) = 2
countPositive(5, -3) = 1
countPositive(-5, 3) = 1
countPositive(-5, 0) = 0
```

Nếu Maven trên Windows lỗi khi truyền đường dẫn có dấu cho Java agent,
clone repo vào đường dẫn ASCII, chẳng hạn `C:/projects/junit-white-box-testing`,
rồi chạy lại. Bản kiểm thử local được chạy từ bản sao có nội dung mã nguồn
giống hệt trong thư mục tạm ASCII.

## 3. Đồ thị luồng điều khiển (CFG)

```mermaid
flowchart TD
    S([Bắt đầu]) --> A["numbers = {a, b}; count = 0; i = 0"]
    A --> L{"i < numbers.length?"}
    L -->|True| C{"numbers[i] > 0?"}
    C -->|True| P["count++"]
    C -->|False| U["i++"]
    P --> U
    U --> L
    L -->|False| R["return count"]
    R --> E([Kết thúc])
```

Mảng luôn có hai phần tử; `i` bắt đầu bằng 0 và tăng một sau mỗi lần lặp.
Vì vậy vòng lặp luôn chạy đúng hai lần. Chuỗi kết quả kiểm tra điều kiện
vòng lặp luôn là True, True, False. Mỗi lần lặp, điều kiện `numbers[i] > 0`
có hai kết quả. Số đường đi khả thi khi thực thi bình thường là **2² = 4**.
Sau `i++`, luồng quay về kiểm tra điều kiện vòng lặp.

| Đường đi | if lần 1 | if lần 2 | Đầu vào (a, b) | Kết quả | Ca kiểm thử |
|---|---|---|---|---|---|
| P1 | True | True | (5, 3) | 2 | `countsTwoPositiveNumbers` |
| P2 | True | False | (5, -3) | 1 | `countsOnePositiveNumber` |
| P3 | False | True | (-5, 3) | 1 | `countsOnlySecondPositiveNumber` |
| P4 | False | False | (-5, 0) | 0 | `countsNoPositiveNumbers` |

Các đầu vào trong bảng chứng minh cả bốn đường đi đều khả thi.

## 4. Issue #1 — Bao phủ câu lệnh

[Issue #1: Write JUnit tests for statement coverage](https://github.com/ngtd-2609/junit-white-box-testing/issues/1)
được giải quyết bằng [`StatementCoverageTest`](src/test/java/StatementCoverageTest.java).

Ca `(5, -3)` trả về 1. Lần lặp đầu thực thi `count++`; lần lặp sau đi qua
nhánh False. Mọi câu lệnh trong phương thức, gồm khởi tạo, điều kiện vòng lặp,
rẽ nhánh, tăng biến lặp và `return`, đều được thực thi. Hai nhánh của `if`
và hai nhánh của điều kiện vòng lặp đều được đi qua.

Đã chạy thực tế: **1 test, 0 failure, 0 error, 0 skipped**.
Ca này chỉ bao phủ P2, tương ứng **1/4 = 25% Path Coverage**.

Commit: `test: achieve statement coverage`, có footer `Closes #1`.

## 5. Issue #2 — Bao phủ đường đi

[Issue #2: Write JUnit tests for path coverage](https://github.com/ngtd-2609/junit-white-box-testing/issues/2)
được giải quyết bằng [`PathCoverageTest`](src/test/java/PathCoverageTest.java).

Bổ sung P1, P3, P4 và giữ lại P2 của issue #1, tránh lặp lại ca kiểm thử.
**Hai lớp test kết hợp** bao phủ toàn bộ 4/4 đường đi khả thi.

Đã chạy `mvn clean verify` thực tế:

```text
PathCoverageTest:      Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
StatementCoverageTest: Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
Total:                Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Commit: `test: cover remaining feasible paths`, có footer `Closes #2`.

## 6. Tổng hợp độ phủ

Phạm vi: **phương thức `countPositive()`**.

| Tiêu chí | Sau issue #1 | Sau issue #2 | Cách xác định |
|---|---|---|---|
| Tổng số ca kiểm thử | 1 | 4 | JUnit/Surefire |
| Statement Coverage | 100% | 100% | Phân tích câu lệnh mã nguồn |
| Instruction Coverage | 28/28 = 100% | 28/28 = 100% | JaCoCo XML |
| Line Coverage | 6/6 = 100% | 6/6 = 100% | JaCoCo XML |
| Branch Coverage | 4/4 = 100% | 4/4 = 100% | JaCoCo XML |
| Path Coverage | 1/4 = 25% | 4/4 = 100% | CFG và bảng bốn đường đi |

JaCoCo đo lệnh bytecode, dòng và nhánh; không trực tiếp đo Path Coverage
hay đếm statement của mã nguồn. Kết luận bao phủ đường đi dựa trên phân tích
CFG và dữ liệu kiểm thử. Bao phủ nhánh 100% chưa đủ để kết luận bao phủ
đường đi 100%, như bộ test của issue #1 cho thấy.

Constructor mặc định do Java sinh được JaCoCo hiển thị riêng và không được
gọi trong bài này. Vì vậy báo cáo tổng của lớp còn 3 instruction và 1 dòng
chưa phủ; không được lấy tỷ lệ 100% của phương thức gán cho toàn lớp.
`Demo.java` đặt ngoài `src/main` để minh họa cách gọi phương thức.

## 7. Trình tự thực hiện và minh chứng GitHub

1. Chạy chương trình, tạo và push commit `feat: implement positive number counter`.
2. Tạo hai issue trên GitHub.
3. Viết và chạy test bao phủ câu lệnh; commit và push riêng để đóng issue #1.
4. Bổ sung và chạy test cho các đường đi còn lại; commit và push riêng để đóng issue #2.

Xem [lịch sử ba commit](https://github.com/ngtd-2609/junit-white-box-testing/commits/main/)
và [hai issue](https://github.com/ngtd-2609/junit-white-box-testing/issues?q=is%3Aissue).

[GitHub Actions](https://github.com/ngtd-2609/junit-white-box-testing/actions/workflows/test.yml)
chạy JUnit, tạo báo cáo JaCoCo và chạy demo trên JDK 17 sau mỗi push.
Tải artifact `junit-jacoco-reports` của lần chạy tương ứng để xem báo cáo.
Surefire XML ghi kết quả từng test; `jacoco/jacoco.xml` ghi các bộ đếm độ phủ.

## Tài liệu chính thức

- [JUnit 5 User Guide](https://docs.junit.org/5.13.4/user-guide/).
- [JaCoCo Coverage Counters](https://www.jacoco.org/jacoco/trunk/doc/counters.html).
- [Maven Installation](https://maven.apache.org/install.html).
