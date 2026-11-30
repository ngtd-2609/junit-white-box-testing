# Kiểm thử hộp trắng với JUnit

Chương trình Java đếm số nguyên dương trong hai số đầu vào. Phương thức
`PositiveCounter.countPositive(int a, int b)` có vòng lặp `for` và rẽ nhánh `if`.
Vòng lặp luôn chạy đúng hai lần; số 0 không phải số dương.

Yêu cầu môi trường: JDK 17 trở lên và Maven 3.9 trở lên. Mã được biên dịch
với `--release 17`. Dùng JUnit 5.13.4 và JaCoCo 0.8.12.

## Chạy chương trình

```sh
mkdir -p target/demo
javac --release 17 -d target/demo src/main/java/PositiveCounter.java demo/Demo.java
java -cp target/demo Demo
```

Trong PowerShell, thay lệnh đầu bằng `New-Item -ItemType Directory -Force target/demo`.

Kết quả:

```text
countPositive(5, 3) = 2
countPositive(5, -3) = 1
countPositive(-5, 3) = 1
countPositive(-5, 0) = 0
```

## Phạm vi kiểm thử

Kiểm thử các câu lệnh và đường đi khả thi của `countPositive()`.
Demo đặt riêng ngoài `src/main` để minh họa cách gọi phương thức.

Hai yêu cầu sẽ được thực hiện theo từng issue và commit riêng:

1. Viết JUnit đạt bao phủ tất cả câu lệnh của phương thức.
2. Bổ sung JUnit bao phủ toàn bộ bốn đường đi khả thi.

Sau khi có test, chạy `mvn clean verify`. Báo cáo JaCoCo được tạo tại
`target/site/jacoco/index.html`.

## Issue #1 — Bao phủ câu lệnh

[`StatementCoverageTest`](src/test/java/StatementCoverageTest.java) dùng
`countPositive(5, -3)` và kiểm tra kết quả bằng `assertEquals(1, ...)`.
Lần lặp đầu chạy `count++`; lần lặp sau đi qua nhánh False. Sau `i++`,
chương trình quay lại kiểm tra điều kiện vòng lặp, rồi trả về `count`.
Vì vậy mọi câu lệnh trong phương thức đều được thực thi.

Đã chạy JUnit thực tế: **1 test, 0 failure, 0 error, 0 skipped**.
JaCoCo xác nhận instruction, line và branch coverage của `countPositive()`
đều đạt **100%**. Theo phân tích luồng điều khiển, ca này bao phủ đường đi
True–False, tức **1/4 = 25% Path Coverage**.

Các tỷ lệ này áp dụng cho phương thức `countPositive()`. Constructor mặc định
do Java sinh được JaCoCo hiển thị riêng và chưa được gọi; vì vậy tỷ lệ tổng
cho toàn lớp có thể thấp hơn tỷ lệ của phương thức. Instruction coverage
là độ phủ lệnh bytecode; line coverage là độ phủ dòng, không phải bộ đếm
statement trực tiếp. Bao phủ câu lệnh được kết luận từ phân tích mã nguồn.

GitHub Actions chạy JUnit và tạo báo cáo khi push hoặc mở pull request.
Tải artifact `junit-jacoco-reports` tại tab **Actions**, rồi mở `index.html`
trong thư mục báo cáo JaCoCo để xem kết quả của phương thức.
