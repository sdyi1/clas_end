package com.nanhang.service;

import com.nanhang.Pojo.Type;
import com.baomidou.mybatisplus.extension.service.IService;
import com.nanhang.Util.Result;

/**
* @author 徐
* @description 针对表【news_type】的数据库操作Service
* @createDate 2025-06-13 15:49:25
*/
public interface TypeService extends IService<Type> {

    Result findAllTypes();
}
