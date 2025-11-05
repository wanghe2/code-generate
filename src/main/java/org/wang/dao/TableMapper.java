package org.wang.dao;

import org.apache.ibatis.annotations.Param;
import org.wang.entity.generate.TableField;

import java.util.List;

public interface TableMapper {

    /**
     * 根据数据表查看字段详情
     * @param schema
     * @param tableName
     * @return
     */
    List<TableField> selectFiledList(@Param("schema") String schema ,@Param("tableName") String tableName);
}
