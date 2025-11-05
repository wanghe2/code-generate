package org.wang.service;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.wang.dao.TableMapper;
import org.wang.entity.generate.DataTable;
import org.wang.entity.generate.TableField;
import org.wang.util.StringUtil;

import javax.sql.DataSource;
import java.util.List;

@Component
public class TableParseHandler {

    private String basePackage = "org.wang.";

    @Autowired
    private DataSource dataSource;

    @Resource
    private TableMapper tableMapper;

    /**
     * 将数据表解析成实体 ,指定实体名
     * @param tableName
     * @param entityName
     * @return
     */
    public DataTable getTableInfo(String tableName,String entityName,String folderName){

        HikariDataSource dataSource1 = null;
        dataSource1.getSchema();


        //组装信息
        DataTable table = new DataTable();
        table.setTableName(tableName);
        table.setEntityName(entityName);
        table.setEntityFullName(basePackage + folderName + "." + entityName);


        return table;
    }


    /**
     * 根据表名查询具体的字段详情
     * @param tableName
     * @return
     */
    private List<TableField> getFeildList(String tableName){
        String schema = "";
        if(dataSource instanceof HikariDataSource hikariDataSource){
            schema = hikariDataSource.getSchema();
        }
        List<TableField> fieldList = tableMapper.selectFiledList(schema,tableName);
        fieldList.forEach(a-> a.mappingProperty());
        return fieldList;
    }


}
