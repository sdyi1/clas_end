package com.nanhang.interceptors;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nanhang.Util.JwtHelper;
import com.nanhang.Util.Result;
import com.nanhang.Util.ResultCodeEnum;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

/**
 * 拦截器，用于检测用户的登陆状态
 * 有效就放行，无效返回504
 */
@Component
public class LoginProtectedInterceptors implements HandlerInterceptor {

    @Autowired
    private JwtHelper jwtHelper;

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {


    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //从请求头中获取Token 笔记在javaWeb3 Servlet中
        String token = request.getHeader("token");
        //判断token是否过期
        boolean expiration = jwtHelper.isExpiration(token);

        //如果没过期，返回false
        if (!expiration){
            return true ;
        }

        //创建返回的Result对象
        Result<Object> build = Result.build(null, ResultCodeEnum.NOTLOGIN);
        ObjectMapper objectMapper = new ObjectMapper();
        //将Result对象转换为JSON字符串
        String json = objectMapper.writeValueAsString(build);
        //
        response.getWriter().print(json);
        return false;
    }
}
