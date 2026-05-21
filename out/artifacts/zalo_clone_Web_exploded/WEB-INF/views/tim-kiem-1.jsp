<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Tìm Kiếm Cơ Bản</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; background-color: #f9f9f9; }
        .search-box { margin-bottom: 20px; padding: 15px; background: white; border-radius: 5px; box-shadow: 0 0 5px #ccc;}
        table { width: 100%; border-collapse: collapse; margin-top: 15px; background: white; }
        th, td { padding: 10px; border: 1px solid #ddd; text-align: left; }
        th { background-color: #0056b3; color: white; }
        input[type="text"] { padding: 8px; width: 300px; border: 1px solid #ccc; border-radius: 4px; }
        button { padding: 8px 15px; background-color: #0056b3; color: white; border: none; border-radius: 4px; cursor: pointer; }
        button:hover { background-color: #004494; }
        .btn-home { display: inline-block; padding: 10px 20px; background-color: #6c757d; color: white; text-decoration: none; border-radius: 4px; font-weight: bold; margin-bottom: 15px; transition: 0.3s;}
        .btn-home:hover { background-color: #5a6268; }
    </style>
</head>
<body>

<h2>Tìm Kiếm Sinh Viên Cơ Bản</h2>

<div class="search-box">
    <form action="${pageContext.request.contextPath}/tim-kiem-1" method="get">
        <label>Nhập CMND hoặc Họ Tên:</label>
        <input type="text" name="keyword" value="${tuKhoa}" placeholder="Nhập từ khóa tìm kiếm...">
        <button type="submit">Tìm Kiếm</button>
    </form>
</div>

<a href="${pageContext.request.contextPath}/" class="btn-home">🏠 VỀ TRANG CHỦ</a>

<c:if test="${not empty message}">
    <p style="color: red; font-weight: bold;">${message}</p>
</c:if>

<c:if test="${not empty listSV}">
    <table>
        <thead>
        <tr>
            <th>Số CMND</th>
            <th>Họ Tên</th>
            <th>Email</th>
            <th>Số Điện Thoại</th>
            <th>Địa Chỉ</th>
            <th style="text-align: center;">Thao tác</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="sv" items="${listSV}">
            <tr>
                <td>${sv.soCMND}</td>
                <td>${sv.hoTen}</td>
                <td>${sv.email}</td>
                <td>${sv.soDT}</td>
                <td>${sv.diaChi}</td>
                <td style="text-align: center;">
                    <a href="${pageContext.request.contextPath}/sua-sinh-vien?soCMND=${sv.soCMND}" style="color: white; background-color: #ffc107; padding: 5px 10px; text-decoration: none; border-radius: 3px;">Sửa</a>
                    <a href="${pageContext.request.contextPath}/xoa-sinh-vien?soCMND=${sv.soCMND}" onclick="return confirm('Ông có chắc chắn muốn xóa sinh viên này không?');" style="color: white; background-color: #dc3545; padding: 5px 10px; text-decoration: none; border-radius: 3px; margin-left: 5px;">Xóa</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</c:if>

</body>
</html>