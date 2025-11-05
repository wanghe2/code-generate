package org.wang.entity.generate;

import lombok.Data;

import java.util.List;

@Data
public class DataTable {

    private String tableName;

    private String entityName;

    List<TableField> fieldList;

    private Boolean isDisplayAnnotations = true;

    private String basePackage;

    //扩展信息 ,生成文件所在文件夹
    private String baseFolder;
}
