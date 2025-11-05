package org.wang.controller.api;

import freemarker.template.TemplateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.wang.dao.UserMapper;
import org.wang.entity.User;
import org.wang.util.FreeMarkerUtil;

import java.io.IOException;

@RestController
@RequestMapping("/generate")
public class GeneratorController {

    @Autowired
    private FreeMarkerUtil freeMarkerUtil;

    @Autowired
    private UserMapper userMapper;

    @GetMapping("generateController")
    public String generateController(String domainName) throws IOException, TemplateException {
        User user = userMapper.selectById(5);
        System.err.println(user.getName());
        Boolean isSuccess = freeMarkerUtil.generateCodeByType(domainName,"controller");
        return isSuccess ? "执行成功" : "执行失败";
    }
}
