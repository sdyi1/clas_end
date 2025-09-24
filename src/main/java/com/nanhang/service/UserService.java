package com.nanhang.service;

import com.nanhang.Pojo.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.nanhang.Util.Result;
import org.apache.ibatis.annotations.Mapper;

/**
* @author 徐
* @description 针对表【news_user】的数据库操作Service
* @createDate 2025-06-13 15:49:25
*/

public interface UserService extends IService<User> {

    Result login(User user);

    Result getUserInfo(String token);

    Result checkUserName(String userName);

    Result register(User user);
}
