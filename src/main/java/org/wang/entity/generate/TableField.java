package org.wang.entity.generate;

import lombok.Data;
import org.wang.constant.JdbcTypeMapEnum;
import org.wang.util.StringUtil;

@Data
public class TableField {

    private String columnName;

    private String jdbcType;

    private String propertyName;

    private String propertyType;

    private Class propertyClass;

    private String mybatisType;

    //注释
    private String annotation;

    /**
     * 将数据库字段 映射成 实体的属性
     */
    public void mappingProperty(){
        if(columnName == null || jdbcType == null){
            return;
        }
        //将字段转化成驼峰属性
        this.propertyName = StringUtil.toCamelCase(columnName);
        //将数据库类型转换成java类型
        JdbcTypeMapEnum jdbcTypeMapping = JdbcTypeMapEnum.getByJdbcType(jdbcType);
        if(jdbcTypeMapping == null){
            propertyType = "Object";
            propertyClass = Object.class;
            mybatisType = "VARCHAR";
            return;
        }
        propertyType = jdbcTypeMapping.getPropertyType();
        propertyClass = jdbcTypeMapping.getPropertyClazz();
        mybatisType = jdbcTypeMapping.getMybatisType();
    }

}
