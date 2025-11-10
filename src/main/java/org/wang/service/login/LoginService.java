package org.wang.service.login;

import org.wang.entity.ResultsVo;
import org.wang.entity.user.User;

public interface LoginService {

    ResultsVo<?> doLogin(User user);
}
