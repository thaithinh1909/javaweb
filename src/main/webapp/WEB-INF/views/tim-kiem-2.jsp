<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Tìm Kiếm Nâng Cao</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; background-color: #f9f9f9; }
        .search-box { margin-bottom: 20px; padding: 15px; background: white; border-radius: 5px; box-shadow: 0 0 5px #ccc;}
        table { width: 100%; border-collapse: collapse; margin-top: 15px; background: white; }
        th, td { padding: 10px; border: 1px solid #ddd; text-align: left; }
        th { background-color: #28a745; color: white; }
        input[type="text"] { padding: 8px; width: 300px; border: 1px solid #ccc; border-radius: 4px; }
        button { padding: 8px 15px; background-color: #28a745; color: white; border: none; border-radius: 4px; cursor: pointer; }
        button:hover { background-color: #218838; }
        .btn-home { display: inline-block; padding: 10px 20px; background-color: #6c757d; color: white; text-decoration: none; border-radius: 4px; font-weight: bold; margin-bottom: 15px; transition: 0.3s;}
        .btn-home:hover { background-color: #5a6268; }
    </style>
</head>
<body>

<h2>Tìm Kiếm Thông Tin Tốt Nghiệp & Việc Làm</h2>

<div class="search-box">
    <form action="${pageContext.request.contextPath}/tim-kiem-2" method="get">
        <label>Nhập CMND hoặc Họ Tên:</label>
        <input type="text" name="keyword" value="${tuKhoa}" placeholder="Nhập từ khóa tìm kiếm...">
        <button type="submit">Tìm Kiếm</button>
    </form>
</div>

<a href="${pageContext.request.contextPath}/" class="btn-home">🏠 VỀ TRANG CHỦ</a>

<c:if test="${not empty message}">
    <p style="color: red; font-weight: bold;">${message}</p>
</c:if>

<c:if test="${not empty listSVNangCao}">
    <table>
        <thead>
        <tr>
            <th>Số CMND</th>
            <th>Họ Tên</th>
            <th>Mã Ngành (tốt nghiệp)</th>
            <th>Mã Trường (tốt nghiệp)</th>
            <th>Mã Ngành (công ty)</th>
            <th>Tên Công Ty</th>
            <th>Thời Gian Làm Việc (Tháng)</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="sv" items="${listSVNangCao}">
            <tr>
                <td>${sv.soCMND}</td>
                <td>${sv.hoTen}</td>
                <td>${sv.maNganhTN}</td>
                <td>${sv.maTruongTN}</td>
                <td>
                    <c:choose>
                        <c:when test="${empty sv.maNganhCTy}">Chưa đi làm</c:when>
                        <c:otherwise>${sv.maNganhCTy}</c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${empty sv.tenCongTy}">Chưa đi làm</c:when>
                        <c:otherwise>${sv.tenCongTy}</c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${empty sv.thoiGianLamViec}"></c:when>
                        <c:otherwise>${sv.thoiGianLamViec}</c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</c:if>

</body>
</html>