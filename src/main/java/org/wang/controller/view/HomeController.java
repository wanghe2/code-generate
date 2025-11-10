package org.wang.controller.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.wang.service.generate.CodeGenerateService;

import java.util.List;

@Controller
@RequestMapping("/home")
public class HomeController {

    @Autowired
    private CodeGenerateService codeGenerateService;

    @GetMapping("page")
    public String index(Model model){
        List<String> folders = codeGenerateService.getFolderList();
        model.addAttribute("folderList",folders);
        return "home";
    }

}
