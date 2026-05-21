<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Khai Báo Việc Làm</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f7f6; padding: 20px; }
        .container { background-color: white; padding: 20px; border-radius: 8px; box-shadow: 0 0 10px #ccc; max-width: 600px; margin: auto; }
        .form-group { margin-bottom: 15px; }
        label { display: block; font-weight: bold; margin-bottom: 5px; }
        input[type="text"], input[type="email"], input[type="date"], select { width: 100%; padding: 8px; border: 1px solid #ccc; border-radius: 4px; }
        .btn-submit { background-color: #28a745; color: white; padding: 10px 15px; border: none; border-radius: 4px; cursor: pointer; width: 100%; font-size: 16px;}
        .btn-submit:hover { background-color: #218838; }
        .alert { color: red; font-weight: bold; text-align: center; margin-bottom: 15px;}
    </style>
</head>
<body>

<div class="container">
    <h2 style="text-align: center; color: #0056b3;">KHAI BÁO THÔNG TIN TỐT NGHIỆP</h2>

    <c:if test="${not empty message}">
        <div class="alert">${message}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/nhap-thong-tin" method="post">
        <div class="form-group">
            <label>Số CMND (*):</label>
            <input type="text" name="soCMND" required>
        </div>
        <div class="form-group">
            <label>Họ Tên:</label>
            <input type="text" name="hoTen">
        </div>
        <div class="form-group">
            <label>Email:</label>
            <input type="email" name="email">
        </div>
        <div class="form-group">
            <label>Số điện thoại:</label>
            <input type="text" name="soDT">
        </div>
        <div class="form-group">
            <label>Địa chỉ:</label>
            <input type="text" name="diaChi">
        </div>

        <hr>

        <div class="form-group">
            <label>Trường Tốt Nghiệp (*):</label>
            <select name="maTruong" required>
                <option value="">-- Chọn trường --</option>
                <c:forEach var="truong" items="${listTruong}">
                    <option value="${truong.maTruong}">${truong.tenTruong}</option>
                </c:forEach>
            </select>
        </div>

        <div class="form-group">
            <label>Ngành Tốt Nghiệp (*):</label>
            <select name="maNganh" required>
                <option value="">-- Chọn ngành --</option>
                <c:forEach var="nganh" items="${listNganh}">
                    <option value="${nganh.maNganh}">${nganh.tenNganh}</option>
                </c:forEach>
            </select>
        </div>

        <div class="form-group">
            <label>Ngày Tốt Nghiệp (*):</label>
            <input type="date" name="ngayTN" required>
        </div>

        <button type="submit" class="btn-submit">LƯU KHAI BÁO</button>


        <a href="${pageContext.request.contextPath}/" style="display: block; text-align: center; width: 100%; padding: 10px; background-color: #6c757d; color: white; text-decoration: none; border-radius: 4px; font-weight: bold; box-sizing: border-box;">🏠 VỀ TRANG CHỦ</a>
    </form>
</div>

</body>
</html>