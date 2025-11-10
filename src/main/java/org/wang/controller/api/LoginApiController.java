package org.wang.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.wang.entity.ResultsVo;
import org.wang.entity.user.User;
import org.wang.service.login.LoginService;

@RestController
@RequestMapping("/login")
public class LoginApiController {

    @Autowired
    private LoginService loginService;

    @PostMapping("doLogin")
    public ResultsVo<?> doLogin(@RequestBody User user){
        ResultsVo<?> res = loginService.doLogin(user);
        return res;
    }

}
