<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>Tìm kiếm sách</title>
</head>
<body>
    <h1>Tìm kiếm sách</h1>
    <form action="search" method="get">
        Từ khóa: <input type="text" name="keyword" value="${param.keyword}">
        <input type="submit" value="Tìm kiếm">
    </form>
    <form action="createOrder" method="post">
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Tiêu đề</th>
                <th>Tác giả</th>
                <th>Giá</th>
                <th>Kho</th>
                <th>Chọn</th>
                <th>Số lượng</th>
            </tr>
            <c:forEach var="book" items="${results}">
                <tr>
                    <td><c:out value="${book.id}" /></td>
                    <td><c:out value="${book.title}" /></td>
                    <td><c:out value="${book.author}" /></td>
                    <td><c:out value="${book.price}" /></td>
                    <td><c:out value="${book.stock}" /></td>
                    <td><input type="checkbox" name="selectedBooks" value="${book.id}"></td>
                    <td><input type="number" name="quantity" min="1" max="${book.stock}" value="1"></td>
                </tr>
            </c:forEach>
        </table>
        <input type="submit" value="Tạo đơn hàng">
    </form>
    <% if (request.getAttribute("message") != null) { %>
        <p style="color:red;"><%= request.getAttribute("message") %></p>
    <% } %>
    <p><a href="home.jsp">Quay lại trang chủ</a></p>
</body>
</html>