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
