# Lập trình mạng với Java (java.net)

Bài tập tìm hiểu lập trình mạng với Java, thực hành theo bài viết:
- https://gpcoder.com/3664-lap-trinh-mang-voi-java/
- Tham khảo thêm: https://viettuts.vn/lap-trinh-mang-voi-java

## Cấu trúc
```
src/com/gpcoder/net/
  UrlExample.java            # Lớp URL: tách các thành phần của một URL
  URLConnectionExample.java  # Lớp URLConnection: đọc nội dung + header của trang web
  InetAddressExample.java    # Lớp InetAddress: lấy tên host / địa chỉ IP
screenshot/                  # Ảnh chụp code (Eclipse) và kết quả chạy
```

## Kiến thức chính
- **Socket**: API cho phép hai tiến trình giao tiếp qua mạng.
- **Port** (0-65535): 0-1023 well-known, 1024-49151 registered, 49152-65535 dynamic.
- **IP address** phân biệt máy; **port** phân biệt tiến trình trên cùng một máy.
- **TCP** (hướng kết nối, tin cậy, chậm hơn) vs **UDP** (không kết nối, nhanh, không đảm bảo).
- `java.net.URL`, `URLConnection`, `InetAddress`.

## Chạy
Eclipse: File > Import > Existing Projects (hoặc tạo Java Project, copy thư mục `src`), chuột phải file > Run As > Java Application.

Dòng lệnh (JDK 11+):
```
cd src
javac -d ../bin com/gpcoder/net/*.java
java -cp ../bin com.gpcoder.net.UrlExample
java -cp ../bin com.gpcoder.net.URLConnectionExample
java -cp ../bin com.gpcoder.net.InetAddressExample
```

## Ghi chú
- Trong bài viết gốc, URL bị lỗi hiển thị `&amp;amp;amp;`; code ở đây đã sửa thành `&`.
- Từ Java 20, constructor `new URL(String)` bị đánh dấu deprecated (chỉ cảnh báo, vẫn chạy). Có thể thay bằng `URI.create(...).toURL()`.
- `URLConnectionExample` và `InetAddressExample` cần có Internet.
