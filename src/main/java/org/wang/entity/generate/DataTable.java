package org.wang.entity.generate;

import lombok.Data;

import java.util.List;

@Data
public class DataTable {

    private String tableName;

    private String entityName;

    private String entityFullName;

    List<TableField> fieldList;

    private Boolean isDisplayAnnotations;
}
