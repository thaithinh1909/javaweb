<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Sửa Thông Tin Sinh Viên</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f7f6; padding: 20px; }
        .container { background-color: white; padding: 20px; border-radius: 8px; max-width: 500px; margin: auto; }
        .form-group { margin-bottom: 15px; }
        label { display: block; font-weight: bold; margin-bottom: 5px; }
        input[type="text"], input[type="email"] { width: 100%; padding: 8px; border: 1px solid #ccc; border-radius: 4px; }
        .btn-submit { background-color: #ffc107; padding: 10px 15px; border: none; border-radius: 4px; font-weight: bold; width: 100%; cursor: pointer;}
    </style>
</head>
<body>

<div class="container">
    <h2 style="text-align: center; color: #d39e00;">CẬP NHẬT THÔNG TIN</h2>

    <form action="${pageContext.request.contextPath}/sua-sinh-vien" method="post">
        <div class="form-group">
            <label>Số CMND (Không được sửa):</label>
            <input type="text" name="soCMND" value="${sv.soCMND}" readonly style="background-color: #e9ecef;">
        </div>
        <div class="form-group">
            <label>Họ Tên:</label>
            <input type="text" name="hoTen" value="${sv.hoTen}">
        </div>
        <div class="form-group">
            <label>Email:</label>
            <input type="email" name="email" value="${sv.email}">
        </div>
        <div class="form-group">
            <label>Số điện thoại:</label>
            <input type="text" name="soDT" value="${sv.soDT}">
        </div>
        <div class="form-group">
            <label>Địa chỉ:</label>
            <input type="text" name="diaChi" value="${sv.diaChi}">
        </div>

        <button type="submit" class="btn-submit">LƯU THAY ĐỔI</button>


        <a href="${pageContext.request.contextPath}/" style="display: block; text-align: center; width: 100%; padding: 10px; background-color: #6c757d; color: white; text-decoration: none; border-radius: 4px; font-weight: bold; box-sizing: border-box;">🏠 VỀ TRANG CHỦ</a>
    </form>
</div>

</body>
</html>