package com.nanhang.service.impl;

import com.alibaba.druid.util.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nanhang.Pojo.User;
import com.nanhang.Util.JwtHelper;
import com.nanhang.Util.MD5Util;
import com.nanhang.Util.Result;
import com.nanhang.Util.ResultCodeEnum;
import com.nanhang.service.UserService;
import com.nanhang.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
* @author 徐家豪
* @description 针对表【news_user】的数据库操作Service实现
* @createDate 2025-06-13 15:49:25
*/


@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private JwtHelper jwtHelper;

    /**
     * 登录
     * @param user
     * @return Result
     */
    @Override
    public Result login(User user) {

        //创建LambdaQueryWrapper对象,配置查询条件
        LambdaQueryWrapper<User> UserLambdaQueryWrapper = new LambdaQueryWrapper<>();
        UserLambdaQueryWrapper.eq(User::getUsername, user.getUsername());
        //查询用户是否存在
        //如果不存在，会返回null
        //如果存在，会返回User对象,装配到one中
        User one = userMapper.selectOne(UserLambdaQueryWrapper);

        //用户不存在
       if(one==null){
           return Result.build(null, ResultCodeEnum.USERNAME_ERROR);
           }
        //密码正确
                //判断密码是否为null或者空字符串
        if(!StringUtils.isEmpty(one.getUserPwd())
                //判断密码加密后是否和数据库中的密码一致
            &&one.getUserPwd().equals(MD5Util.encrypt(user.getUserPwd())))
        {
            //账号密码正确
            //使用工具类，根据用户唯一标识生成token,因为是Integer类型，所以要将其转换为Long类型
            String token = jwtHelper.createToken(Long.valueOf(one.getUid()));
            //将token返回给前端
            Map data = new HashMap();
            data.put("token",token);
            System.out.println("日志，转化为JSON数据"+token);

            return Result.ok(data);
        }
        //密码错误
        return Result.build(null,ResultCodeEnum.PASSWORD_ERROR);
    }

    /**
     * 根据token查询用户信息
     * @param token
     * @return Result
     */

    @Override
    public Result getUserInfo(String token) {

        //使用工具类判断token是否过期 true 过期
        boolean expiration = jwtHelper.isExpiration(token);
        if(expiration){
            //token过期
            return Result.build(null,ResultCodeEnum.NOTLOGIN);
        }

        //没有过期，通过工具类查询id转换成int类型
        int i = jwtHelper.getUserId(token).intValue();
        //根据id查询用户信息
        User user = userMapper.selectById(i);
        //不能将密码返回给前端
        user.setUserPwd(" ");
        Map data = new HashMap();
        data.put("loginUser",user);
        return Result.ok(data);
    }


    /**
     * 判断用户名是否存在
     * @param userName
     * @return Result
     */
    @Override
    public Result checkUserName(String userName) {
        //创建LambdaQueryWrapper对象,配置查询条件
        LambdaQueryWrapper<User> objectLambdaQueryWrapper = new LambdaQueryWrapper<>();
        objectLambdaQueryWrapper.eq(User::getUsername,userName);

        Long l = userMapper.selectCount(objectLambdaQueryWrapper);
        //查询用户是否存在

        if(l==0){
            //用户名不存在，可以使用
            return Result.ok(null);
        }
        //用户名存在
        return Result.build(null,ResultCodeEnum.USERNAME_USED);

    }

    /**
     * 注册
     * @param user
     * @return
     */
    @Override
    public Result register(User user) {
        //创建LambdaQueryWrapper对象,配置查询条件,检查用户是否重复
        LambdaQueryWrapper<User> objectLambdaQueryWrapper = new LambdaQueryWrapper<>();
        objectLambdaQueryWrapper.eq(User::getUsername,user.getUsername());

        Long l = userMapper.selectCount(objectLambdaQueryWrapper);
        //查询用户是否存在

        if(l>0){
            //用户名不存在，可以使用
            return Result.build(null,ResultCodeEnum.USERNAME_USED);
        }

        user.setUserPwd(MD5Util.encrypt(user.getUserPwd()));
        //注册
        userMapper.insert(user);
        return Result.ok(null);

    }


}




