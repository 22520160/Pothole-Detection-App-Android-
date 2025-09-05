package com.example.myapplication;

public class User {
    private String id;       // ID của người dùng
    private String name;     // Tên của người dùng
    private String email;    // Email của người dùng
    private String password; // Mật khẩu của người dùng

    // Constructor không tham số (bắt buộc với các thư viện như Gson)
    public User() {}

    // Constructor đầy đủ (sử dụng khi khởi tạo tất cả thông tin người dùng)
    public User(String id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Constructor không có ID (sử dụng cho trường hợp tạo tài khoản mới)
    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Constructor chỉ với email (sử dụng trong các trường hợp cần email, ví dụ: đăng nhập)
    public User(String email) {
        this.email = email;
    }

    // Getter và Setter cho các trường
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Phương thức toString (hữu ích khi debug)
    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
