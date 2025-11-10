package org.wang;

import org.junit.jupiter.api.Test;
import org.wang.entity.user.User;
import org.wang.service.user.impl.SysUserServiceImpl;
import org.wang.util.TokenUtil;

public class TokenTest {

    @Test
    public void token(){
        TokenUtil tokenUtil = new TokenUtil();
        tokenUtil.setSysUserService(new SysUserServiceImpl());
        User user = new User("wang","5a8825c42559b8e92fa8084a6f2b99db");
        String token = tokenUtil.generateToken(user);
        System.err.println(token);
        User userDb = tokenUtil.parseToken(token);
        System.err.println(userDb);
    }

}
