package org.wang.entity.generate;

import lombok.Data;

@Data
public class TableField {

    private String columnName;

    private String jdbcType;

    private String propertyName;

    private String propertyType;

    //注释
    private String annotation;

    /**
     * 将数据库字段 映射成 实体的属性
     */
    public void mappingProperty(){
        //wh-todo
    }

}
