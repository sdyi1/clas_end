package com.nanhang.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nanhang.Pojo.Type;
import com.nanhang.Util.Result;
import com.nanhang.service.TypeService;
import com.nanhang.mapper.TypeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author 徐
* @description 针对表【news_type】的数据库操作Service实现
* @createDate 2025-06-13 15:49:25
*/
@Service
public class TypeServiceImpl extends ServiceImpl<TypeMapper, Type>
    implements TypeService{

    @Autowired
    private TypeMapper typeMapper;

    /**
     * 查询所有类型
     * @return
     */
    @Override
    public Result findAllTypes() {

        List<Type> types = typeMapper.selectList(null);

        return Result.ok(types);
    }
}




