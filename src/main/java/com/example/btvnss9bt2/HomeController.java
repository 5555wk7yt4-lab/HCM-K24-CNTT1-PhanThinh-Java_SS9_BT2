package com.example.btvnss9bt2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String homePage(@CookieValue(value = "guest_name", required = false, defaultValue = "Khách lạ") String guestName, Model model) {
        model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
        return "home-page";
    }
}
//Đoạn check if (guestName == null) ở bên trong hàm hoàn toàn vô dụng và không bao giờ được chạy tới vì:
//
//Khi sử dụng @CookieValue("guest_name") với required = true (mặc định), Spring Boot sẽ:
//
//Kiểm tra sự tồn tại của cookie guest_name trong request
//Nếu cookie không tồn tại, Spring Boot ném MissingRequestCookieException TRƯỚC KHI method homePage được thực thi
//Exception này gây ra HTTP 400 Bad Request và method không bao giờ được gọi
//        Do đó, guestName không bao giờ có thể là null bên trong method - hoặc nó có giá trị từ cookie, hoặc method không được thực thi chút nào.
