package org.wang.service.generate;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.wang.dao.TableMapper;
import org.wang.entity.generate.DataTable;
import org.wang.entity.generate.TableField;

import javax.sql.DataSource;
import java.util.List;

@Component
public class DataTableHandler {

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
    public DataTable parseTableInfo(String tableName,String entityName){
        List<TableField> fieldList = getFeildList(tableName);
        if(CollectionUtils.isEmpty(fieldList)){
            return null;
        }
        //组装信息
        DataTable table = new DataTable();
        table.setTableName(tableName);
        //实体信息
        table.setEntityName(entityName);
        //字段信息
        table.setFieldList(fieldList);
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
            schema = getDatabaseName(hikariDataSource.getJdbcUrl());
        }
        List<TableField> fieldList = tableMapper.selectFiledList(schema,tableName);
        return fieldList;
    }

    private String getDatabaseName(String jdbcUrl){
        jdbcUrl = jdbcUrl.split("\\?")[0];
        String databaseName = jdbcUrl.substring(jdbcUrl.lastIndexOf('/') + 1);
        return databaseName;
    }


}
