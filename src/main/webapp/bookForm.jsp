<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title><c:if test="${book != null}">Sửa sách</c:if><c:if test="${book == null}">Thêm sách mới</c:if></title>
</head>
<body>
    <h1><c:if test="${book != null}">Sửa sách</c:if><c:if test="${book == null}">Thêm sách mới</c:if></h1>
    <form action="books?action=<c:if test="${book != null}">update</c:if><c:if test="${book == null}">insert</c:if>" method="post">
        <c:if test="${book != null}">
            <input type="hidden" name="id" value="<c:out value='${book.id}' />" />
        </c:if>
        Tiêu đề: <input type="text" name="title" value="<c:out value='${book.title}' />" required><br>
        Tác giả: <input type="text" name="author" value="<c:out value='${book.author}' />" required><br>
        Giá: <input type="number" name="price" step="0.01" value="<c:out value='${book.price}' />" required><br>
        Số lượng tồn kho: <input type="number" name="stock" value="<c:out value='${book.stock}' />" required><br>
        <input type="submit" value="Lưu">
    </form>
    <p><a href="books">Quay lại danh sách sách</a></p>
</body>
</html>