package org.wang.entity;

import lombok.Data;

/**
 * 分页参数
 */
@Data
public class PageDto {

    private Integer pageNum = 1;

    private Integer pageSize = 10;
}
