package controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {
    @GetMapping("/test")
    public String hienThiTrangTest() {
        return "nhap-mon"; // Tên file jsp
    }
}