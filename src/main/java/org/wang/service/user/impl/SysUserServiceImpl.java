package org.wang.service.user.impl;

import org.springframework.stereotype.Service;
import org.wang.entity.user.User;
import org.wang.service.user.SysUserService;

import java.util.Arrays;
import java.util.List;

@Service
public class SysUserServiceImpl implements SysUserService {

    @Override
    public User getUser(String userName) {
        List<User> userList = getUserList();
        for(User user : userList){
            if(user.getName().equals(userName)){
                return user;
            }
        }
        return null;
    }

    private List<User> getUserList(){
        User user = new User("wang","5a8825c42559b8e92fa8084a6f2b99db");
        return Arrays.asList(user);
    }
}
