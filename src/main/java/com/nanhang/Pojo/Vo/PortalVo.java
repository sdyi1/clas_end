package com.nanhang.Pojo.Vo;
//这是一个接收前端搜索的json数据的实体类

import lombok.Data;

@Data
public class PortalVo {

    private String keyWords;
    private Integer type=0;
    private Integer pageNum=1;
    private Integer pageSize=10;

    //为什么要传入pageNum和pageSize?
/*
即使你只需要根据关键词（keyWords）和类型（type）进行搜索，但当数据量较大时，不可能一次性将所有数据返回给前端。这样会导致：
网络传输压力大
响应时间变长
前端渲染卡顿
因此，引入了分页机制，即每次只加载当前页的数据，提高性能与用户体验。

✅ 2. pageNum 与 pageSize 的作用
字段名
含义
pageNum
当前请求的是第几页（例如：第 1 页、第 2 页）
pageSize
每一页显示多少条数据（例如：每页显示 10 条）
它们用于告诉后端：
“我正在查看第 X 页，每页展示 Y 条数据，请给我这部分数据。”
 */
}
