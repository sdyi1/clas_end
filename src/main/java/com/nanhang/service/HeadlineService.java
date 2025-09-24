package com.nanhang.service;

import com.nanhang.Pojo.Headline;
import com.baomidou.mybatisplus.extension.service.IService;
import com.nanhang.Pojo.Vo.PortalVo;
import com.nanhang.Util.Result;

/**
* @author 徐
* @description 针对表【news_headline】的数据库操作Service
* @createDate 2025-06-13 15:49:25
*/
public interface HeadlineService extends IService<Headline> {



    Result findNewsPage(PortalVo portalVo);

    Result showHeadlineDetail(Integer hid);

    Result publish(Headline headline,String token);

    Result updateDate(Headline headline);
}
