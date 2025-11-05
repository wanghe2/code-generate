package org.wang.constant;

import java.util.Date;

public enum JdbcTypeMapEnum {

    字符串("varchar","VARCHAR","String",String.class),

    整数型("int","INTEGER","Integer",Integer.class),

    长整型("bigint","BIGINT","Long", Long.class),

    时间类型("datetime","TIMESTAMP","Date", Date.class),

    日期类型("date","TIMESTAMP","Date", Date.class),

    浮点数("float","FLOAT","float", Float.class),

    双精度浮点数("double","DOUBLE","double", Double.class);


    JdbcTypeMapEnum(String columnType ,String mybatisType,String propertyType,Class clazz){
        this.columnType = columnType;
        this.mybatisType = mybatisType;
        this.propertyType = propertyType;
        this.propertyClazz = clazz;

    }

    private String columnType;

    private String propertyType;

    private Class propertyClazz;

    private String mybatisType;

    public static JdbcTypeMapEnum getByJdbcType(String type){
        JdbcTypeMapEnum[] enums = JdbcTypeMapEnum.values();
        for(JdbcTypeMapEnum jdbcTypeMapEnum : enums){
            if(jdbcTypeMapEnum.getColumnType().equals(type)){
                return jdbcTypeMapEnum;
            }
        }
        return null;
    }

    public String getColumnType() {
        return columnType;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public Class getPropertyClazz() {
        return propertyClazz;
    }

    public String getMybatisType(){
        return mybatisType;
    }
}
