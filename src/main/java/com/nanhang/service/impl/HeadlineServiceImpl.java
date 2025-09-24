package com.nanhang.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nanhang.Pojo.Headline;
import com.nanhang.Pojo.Vo.PortalVo;
import com.nanhang.Util.JwtHelper;
import com.nanhang.Util.Result;
import com.nanhang.service.HeadlineService;
import com.nanhang.mapper.HeadlineMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
* @author 徐
* @description 针对表【news_headline】的数据库操作Service实现
* @createDate 2025-06-13 15:49:25
*/
@Service
public class HeadlineServiceImpl extends ServiceImpl<HeadlineMapper, Headline>
    implements HeadlineService{
    @Autowired
    private HeadlineMapper headlineMapper;
    @Autowired
    private JwtHelper jwtHelper;

    /**
     * 首页数据查询
     * 搜索Service
     * 将搜索到的的新闻存放在List中，每个新闻的属性存放在Map中最后方案List<Map>集合
     * @param portalVo
     * @return
     *
     */
    @Override
    public Result findNewsPage(PortalVo portalVo) {
        IPage<Map> page= new Page<>(portalVo.getPageNum(),portalVo.getPageSize());
            //portalVo里面的属性是我们搜索的条件,会把符合条件的新闻查询出来，存放在page中
             headlineMapper.selectMyPage(page ,portalVo);
        List<Map> records = page.getRecords();
        Map data = new HashMap();
             //这里存入的每个Map集合对应FindJsonCanKao参考图片中pageData中的对象



        //将查询到的新闻集合存放在Map中
        data.put("pageData",records);//获取查询到的新闻集合，放入Map中，对应FindJsonCanKao参考图片中pageData
        data.put("pageNum",page.getCurrent());//获取当前页,对应FindJsonCanKao参考图片中pageNum
        data.put("pageSize",page.getSize());//获取每页显示的条数，对应FindJsonCanKao参考图片中pageSize
        data.put("totalSize",page.getPages());//获取总条数，对应FindJsonCanKao参考图片中totalSize
        data.put("totalPage",page.getTotal());//获取总页数，对应FindJsonCanKao参考图片中totalPage
        //到这里，参考图片的第二层pageinfo就已经完成了

        //创建第三层data
        Map pageInfo= new HashMap();
        //将第二层pageInfo放入第三层data中
        pageInfo.put("pageInfo",data);
        //到这里，参考图片的第一层data就已经完成了


        //返回数据，Result.ok()方法会补FindJsonCanKao参考图片的code和message属性
        return Result.ok(pageInfo);
    }

    /**
     * 查询头条详情
     *前端会传递id
     * @param hid
     * @return
     */
    /**
     * 详情数据查询
     * "headline":{
     * "hid":"1",                     // 新闻id
     * "title":"马斯克宣布 ... ...",   // 新闻标题
     * "article":"... ..."            // 新闻正文
     * "type":"1",                    // 新闻所属类别编号
     * "typeName":"科技",             // 新闻所属类别
     * "pageViews":"40",              // 新闻浏览量
     * "pastHours":"3" ,              // 发布时间已过小时数
     * "publisher":"1" ,              // 发布用户ID
     * "author":"张三"                 // 新闻作者
     * }
     * 注意: 是多表查询 , 需要更新浏览量+1
     *
     * @param hid
     * @return
     */
    @Override
    public Result showHeadlineDetail(Integer hid) {

        //1.实现根据id的查询(多表
        Map headLineDetail = headlineMapper.selectDetailMap(hid);
        //2.拼接头条对象(阅读量和version)进行数据更新
        Headline headline = new Headline();
        headline.setHid(hid);
        headline.setPageViews((Integer) headLineDetail.get("pageViews")+1); //阅读量+1
        headline.setVersion((Integer) headLineDetail.get("version")); //设置版本
        headlineMapper.updateById(headline);

        Map<String,Object> pageInfoMap=new HashMap<>();
        pageInfoMap.put("headline",headLineDetail);
        return Result.ok(pageInfoMap);
    }

    /**
     * 发布头条
     * 1前端发布页面 传进方法的HeadLine只传递了标题(title),内容(article),类别(type)
     *  hid是主键，会自增长，阅读数量(pageViews)设置初始值为0，乐观锁和逻辑删除都有默认值
     *  我们需要拿到作者(publisher)id,发布时间(createTime),修改时间(updateTime)
     *
     * @param headline
     * @return
     */
    @Override
    public Result publish(Headline headline,String token) {
        //我们需要拿到上面需要的信息，我们首先要拿到当前用户id,使用工具类
        int userId = jwtHelper.getUserId(token).intValue();
        //补全缺少的数据
        headline.setPublisher(userId);
        headline.setPageViews(0);
        headline.setCreateTime(new Date());
        headline.setUpdateTime(new Date());

        headlineMapper.insert(headline);

        return Result.ok(null);
    }

    /**
     *首先得要获取乐观锁版本号
     * 修改时间更改为当前时间
     * 剩下的内容是前端修改界面传递过来的
     * @param headline
     * @return
     */
    @Override
    public Result updateDate(Headline headline) {
        //获取乐观锁版本号
        Integer version = headlineMapper.selectById(headline.getHid()).getVersion();
        headline.setVersion(version);
        headline.setUpdateTime(new Date());

        headlineMapper.updateById(headline);

        return Result.ok(null);
    }
}




