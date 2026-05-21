# Phân tích bảo mật OTP bằng Custom Annotation

## Input

- amount
- toUser
- otp

## Output

- Thành công nếu OTP hợp lệ
- Ném exception nếu OTP rỗng hoặc sai

## Vấn đề hiện tại

Logic kiểm tra OTP đang bị viết lặp lại trong nhiều phương thức:

- withdraw()
- transfer()

Điều này gây:

- Code duplication
- Code tangling
- Khó bảo trì
- Dễ quên validate khi thêm chức năng mới

## Tại sao Custom Annotation tốt hơn Pointcut theo tên hàm?

Nếu dùng pointcut theo tên hàm:

execution(* *withdraw*(..))

thì:

- Phụ thuộc tên method
- Dễ sai khi đổi tên hàm
- Không linh hoạt
- Khó mở rộng

Custom Annotation cho phép:

@RequiresOTP

được gắn trực tiếp lên method cần bảo mật.

Ưu điểm:

- Rõ ràng
- Dễ đọc
- Không phụ thuộc tên method
- Dễ mở rộng
- Chỉ cần thêm annotation là tự động có bảo mật
- http://localhost:8080/withdraw?amount=1000&otp=999999
- http://localhost:8080/withdraw?amount=1000&otp=123456