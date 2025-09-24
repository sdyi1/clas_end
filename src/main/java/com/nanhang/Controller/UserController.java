package com.nanhang.Controller;

import com.nanhang.Pojo.User;
import com.nanhang.Util.JwtHelper;
import com.nanhang.Util.Result;
import com.nanhang.Util.ResultCodeEnum;
import com.nanhang.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
//Controller层，接收JSON数据，转化为User对象，传递给service层
@RequestMapping("/user")
@RestController
@CrossOrigin//允许跨域访问
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private JwtHelper jwtHelper;

    /**
     *登录
     * @param user
     * @return
     */
    @PostMapping("login")
    public Result login(@RequestBody User user){
        Result result = userService.login(user);
        return result;
    }

    /**
     * 获取用户信息
     * @param token
     * @return
     */
    @GetMapping("getUserInfo")
    public Result getUserInfo(@RequestHeader String token){
        Result result = userService.getUserInfo(token);
        return result;
    }

    /**
     * 检查用户名是否存在
     * @param userName
     * @return
     */
    @PostMapping("checkUserName")
    public Result checkUserName(String userName){
        Result result = userService.checkUserName(userName);
        return result;
    }

    /**
     *注册
     * @param user
     * @return
     */
    @PostMapping("regist")
    public Result register(@RequestBody User user){
        //根据id查询新闻
        Result result = userService.register(user);
        //访问数量+1
        return result;
    }
    @GetMapping("checkLogin")
    public Result checkLogin(@RequestHeader String token){
        //利用工具类判断token是否过期
        boolean expiration = jwtHelper.isExpiration(token);
        if(expiration){
            //token过期
            return Result.build(null, ResultCodeEnum.NOTLOGIN);

        }
        return Result.ok(null);
    }

}
