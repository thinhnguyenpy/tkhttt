<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>Quản lý sách</title>
</head>
<body>
    <h1>Danh sách sách</h1>
    <a href="books?action=new">Thêm sách mới</a>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Tiêu đề</th>
            <th>Tác giả</th>
            <th>Giá</th>
            <th>Kho</th>
            <th>Hành động</th>
        </tr>
        <c:forEach var="book" items="${listBooks}">
            <tr>
                <td><c:out value="${book.id}" /></td>
                <td><c:out value="${book.title}" /></td>
                <td><c:out value="${book.author}" /></td>
                <td><c:out value="${book.price}" /></td>
                <td><c:out value="${book.stock}" /></td>
                <td>
                    <a href="books?action=edit&id=<c:out value='${book.id}' />">Sửa</a>
                    <a href="books?action=delete&id=<c:out value='${book.id}' />">Xóa</a>
                </td>
            </tr>
        </c:forEach>
    </table>
    <p><a href="home.jsp">Quay lại trang chủ</a></p>
</body>
</html>