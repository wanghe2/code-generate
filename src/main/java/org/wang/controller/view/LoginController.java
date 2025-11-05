package org.wang.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/login")
public class LoginController {

    @GetMapping("page")
    public String loginPage(Model model){
        model.addAttribute("userName","王贺");
        return "login";
    }

    @GetMapping("pageCopy")
    public ModelAndView loginPageCopy(ModelAndView modelAndView){
        modelAndView.addObject("userName","王贺1");
        modelAndView.setViewName("login");
        return modelAndView;
    }

}
