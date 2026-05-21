<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Hệ Thống Quản Lý Việc Làm</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f7f6; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .menu-container { background: white; padding: 40px; border-radius: 10px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); text-align: center; width: 400px; }
        h1 { color: #0056b3; margin-bottom: 30px; font-size: 24px; }
        .menu-btn { display: block; width: 100%; padding: 15px; margin-bottom: 15px; background-color: #28a745; color: white; text-decoration: none; font-size: 18px; border-radius: 5px; font-weight: bold; transition: 0.3s; box-sizing: border-box; }
        .menu-btn:hover { background-color: #218838; transform: translateY(-2px); }
        .btn-search-1 { background-color: #17a2b8; }
        .btn-search-1:hover { background-color: #138496; }
        .btn-search-2 { background-color: #dc3545; }
        .btn-search-2:hover { background-color: #c82333; }
    </style>
</head>
<body>

<div class="menu-container">
    <h1>🎓 TRANG CHỦ QUẢN LÝ</h1>

    <a href="${pageContext.request.contextPath}/nhap-thong-tin" class="menu-btn">📝 Khai Báo Tốt Nghiệp</a>

    <a href="${pageContext.request.contextPath}/tim-kiem-1" class="menu-btn btn-search-1">🔍 Tìm Kiếm Cơ Bản</a>

    <a href="${pageContext.request.contextPath}/tim-kiem-2" class="menu-btn btn-search-2">🚀 Tìm Kiếm Nâng Cao</a>
</div>

</body>
</html>