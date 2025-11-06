package org.wang.entity.generate.dto;

import lombok.Data;
import org.springframework.util.StringUtils;
import org.wang.util.StringUtil;

/**
 * 生成的参数
 */
@Data
public class GenerateParamDto {

    //表名
    private String tableName;

    //实体类名称 （不填，则默认）
    private String entityName;

    //文件夹名称(通常按业务命名)，不填则默认
    private String folderName;

    //项目编码 ，针对不同项目的包路径做处理
    private String projectCode;

    public String getEntityNameNotNull(){
        if(StringUtils.hasText(entityName)){
            return entityName;
        }
        String validTableName = tableName;
        if(tableName.indexOf("t_") == 0){
            validTableName = tableName.substring(2);
        }
        String entityName = StringUtil.toCamelCase(validTableName);
        return StringUtil.capitalizeInitial(entityName);
    }

    public String getFolderNameNotNull(){
        if(StringUtils.hasText(folderName)){
            return folderName;
        }
        String entityName = getEntityNameNotNull();
        return StringUtil.lowerCaseInitial(entityName);
    }
}
