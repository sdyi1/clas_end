package com.nanhang.Controller;

import com.nanhang.Pojo.Headline;
import com.nanhang.Util.Result;
import com.nanhang.mapper.HeadlineMapper;
import com.nanhang.service.HeadlineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.awt.event.PaintEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.PrimitiveIterator;

@RestController
@RequestMapping("/headline")
@CrossOrigin
public class HeadLineController {

    @Autowired
    private HeadlineService headlineService;

    /**
     * 发布头条（实际上就是往数据库插入一条数据）
     * @param headline
     * @return
     */
    @PostMapping("publish")
    public Result publish(@RequestBody Headline headline,@RequestHeader String token){

        Result result = headlineService.publish(headline,token);
        return result;
    }

    /**
     * 根据id查询头条(头条回显)
     * @param hid
     * @return
     */
    @PostMapping("findHeadlineByHid")
    public Result findHeadlineByHid(Integer hid){
        Headline headline = headlineService.getById(hid);
        Map date = new HashMap();
        date.put("headline",headline);
        return Result.ok(date);
    }

    /**
     * 修改头条
     * @param headline
     * @return
     */
    @PostMapping("update")
    public Result update(@RequestBody Headline headline){
        Result result = headlineService.updateDate(headline);
        return result;
    }

    @PostMapping("removeByHid")
    public Result removeByHid(Integer hid) {
        headlineService.removeById(hid);
        return Result.ok(null);
    }

}
