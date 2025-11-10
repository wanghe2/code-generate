package org.wang.service.user;

import org.wang.entity.user.User;

public interface SysUserService {

    /**
     * 根据用户名校验是否存在
     * @param userName
     * @return
     */
    User getUser(String userName);
}
