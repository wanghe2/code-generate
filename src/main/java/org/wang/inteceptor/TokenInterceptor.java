package org.wang.inteceptor;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.wang.entity.user.User;
import org.wang.util.TokenUtil;

@Component
public class TokenInterceptor implements HandlerInterceptor {

    private String tokenCookieName = "userToken";

    @Autowired
    private TokenUtil tokenUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        Boolean isAllow = checkToken(request);
        if(!isAllow){
            //走登录
            response.sendRedirect(request.getContextPath() + "/login/page");
            return false;
        }
        //直接放行
        return true;
    }

    private Boolean checkToken(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if(cookies == null || cookies.length == 0){
            return false;
        }
        for(Cookie cookie : cookies){
            if(!tokenCookieName.equals(cookie.getName())){
                continue;
            }
            //校验token正确性
            String value = cookie.getValue();
            User user = tokenUtil.parseToken(value);
            if(user != null) {
                request.setAttribute("userName", user.getName());
                return true;
            }
        }
        return false;
    }


}
