package controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Khi Tomcat vừa chạy lên (vào đường dẫn gốc "/"), nó sẽ gọi hàm này
    @GetMapping("/")
    public String hienThiTrangChu() {
        return "index"; // Trả về file giao diện index.jsp
    }
}