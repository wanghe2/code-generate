package org.wang.service.login.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.wang.entity.ResultsVo;
import org.wang.entity.user.User;
import org.wang.service.login.LoginService;
import org.wang.service.user.SysUserService;
import org.wang.util.TokenUtil;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private TokenUtil tokenUtil;

    @Override
    public ResultsVo<?> doLogin(User user) {
        //检查用户是否存在
        User userDb = sysUserService.getUser(user.getName());
        if(userDb == null){
            return ResultsVo.fail("用户不存在");
        }
        //校验密码
        String md5Pwd = TokenUtil.getMd5Str(user.getPassword());
        if(!userDb.getPassword().equals(md5Pwd)){
            return ResultsVo.fail("密码有误");
        }
        String token = tokenUtil.generateToken(userDb);
        return ResultsVo.success(token);
    }
}
