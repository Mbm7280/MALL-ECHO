package com.macro.mall.tiny.common.api;

import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

import java.util.List;

@Data
public class CommonPage<T> {
    private Integer pageNum;
    private Integer pageSize;
    private Long totalPage;
    private Long total;
    private List<T> list;

    /**
     *  将MyBatis Plus 分页结果转化为通用结果
     * [pageResult]
     * com.macro.mall.tiny.common.api.CommonPage<T>
     * @author Echo
     * @date 2026-12-19 14:58:45
     */
    public static <T> CommonPage<T> restPage(Page<T> pageResult) {
        CommonPage<T> result = new CommonPage<>();
        result.setPageNum(Convert.toInt(pageResult.getCurrent()));
        result.setPageSize(Convert.toInt(pageResult.getSize()));
        result.setTotal(pageResult.getTotal());
        result.setTotalPage(pageResult.getPages());
        result.setList(pageResult.getRecords());
        return result;
    }
}
