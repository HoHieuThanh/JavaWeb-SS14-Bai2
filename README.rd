Phần 1:
Khi không sử dụng Transaction, mỗi thao tác cập nhật sẽ được thực thi độc lập.
Nếu một bước sau bị lỗi, các bước trước đó không thể rollback, dẫn đến dữ liệu không nhất quán giữa đơn hàng và kho.
Thiệt hại: đơn hàng đã bị huỷ nhưng kho không được hoàn lại