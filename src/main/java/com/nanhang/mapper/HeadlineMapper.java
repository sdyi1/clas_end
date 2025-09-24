package com.nanhang.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.nanhang.Pojo.Headline;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nanhang.Pojo.Vo.PortalVo;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
* @author 徐
* @description 针对表【news_headline】的数据库操作Mapper
* @createDate 2025-06-13 15:49:25
* @Entity com.nanhang.Pojo.Headline
*/
public interface HeadlineMapper extends BaseMapper<Headline> {


    IPage<Map> selectMyPage(IPage page, @Param("portalVo") PortalVo portalVo);

    /**
     * 分页查询头条详情
     *
     * @param hid
     * @return
     */
    Map selectDetailMap(Integer hid);


}




