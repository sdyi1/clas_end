package com.nanhang.Controller;

import com.nanhang.Pojo.Vo.PortalVo;
import com.nanhang.Util.JwtHelper;
import com.nanhang.Util.Result;
import com.nanhang.Util.ResultCodeEnum;
import com.nanhang.service.HeadlineService;
import com.nanhang.service.TypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RequestMapping("portal")
@RestController
@CrossOrigin//允许跨域访问
public class PortalController {
    @Autowired
    private TypeService typeService;
    @Autowired
    private HeadlineService headlineService;



    /**
     * 查询所有类型
     * @return
     */
    @GetMapping("findAllTypes")
    public Result findAllTypes(){
      Result result = typeService.findAllTypes();

        return result;
    }

    /**
     * 搜索头条
     * @param portalVo
     * @return
     */
    @PostMapping("findNewsPage")
    public Result findNewsPage(@RequestBody PortalVo portalVo){
        Result result = headlineService.findNewsPage(portalVo);
        return result;
    }


    /**
     * 根据id查询头条
     * 作者和详情信息不在一张表中，需要使用到夺标查询，根据id查询作者
     * 夺标查询需要字节写Sql语句
     * TNND滚回去复习多表查!!!!!!!!
     * @param hid
     * @return
     */
    /**
     * 首页详情接口
     * @param hid
     * @return
     */
    @PostMapping("showHeadlineDetail")
    public Result showHeadlineDetail(Integer hid){
        Result result = headlineService.showHeadlineDetail(hid);
        return result;
    }









}
