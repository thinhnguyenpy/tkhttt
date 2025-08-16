<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Trang chủ</title>
</head>
<body>
    <h1>Xin chào, ${user.fullname}</h1>
    <a href="books">Quản lý sách (CRUD)</a><br>
    <a href="search.jsp">Tìm kiếm sách</a><br>
    <a href="logout">Đăng xuất</a>
</body>
</html>