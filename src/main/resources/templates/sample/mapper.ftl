<?xml version="1.0" encoding="UTF-8" ?>
<!DOCTYPE mapper PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN" "http://mybatis.org/dtd/mybatis-3-mapper.dtd" >
<mapper namespace="${rootPath}.dao.${baseFolder}.${entityName}Mapper" >
    <resultMap id="BaseResultMap" type="${rootPath}.entity.${baseFolder}.${entityName}" >
<#list fieldList as field>
    <#if field.propertyName = "id">
        <id column="id" property="id" jdbcType="${field.mybatisType}" />
    </#if>
    <#if field.propertyName != 'id' >
        <result column="${field.columnName}" property="${field.propertyName}" jdbcType="${field.mybatisType}" />
    </#if>
</#list>
    </resultMap>
</mapper>