<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Đăng ký</title>
</head>
<body>
    <h1>Đăng ký</h1>
    <form action="register" method="post">
        Họ tên: <input type="text" name="fullname" required><br>
        Email: <input type="email" name="email" required><br>
        Mật khẩu: <input type="password" name="password" required><br>
        Số điện thoại: <input type="text" name="phone" required><br>
        <input type="submit" value="Đăng ký">
    </form>
    <p><a href="login.jsp">Đã có tài khoản? Đăng nhập</a></p>
</body>
</html>