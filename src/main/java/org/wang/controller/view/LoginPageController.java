package org.wang.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/login")
public class LoginPageController {

    @GetMapping("page")
    public String loginPage(Model model){
        model.addAttribute("userName","王贺");
        return "login";
    }

}
