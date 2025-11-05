package org.wang.util.adapter;

import org.wang.entity.generate.DataTable;
import org.wang.entity.generate.TableField;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public interface IGenerator {

    /**
     * 支持的模板类型
     * @return
     */
    String getType();


    /**
     * 获取数据模型
     * @return
     */
    default Map<String,Object> getDataModel(DataTable dataTable){
        Map<String,Object> dataModel = new HashMap<>();
        //包路径
        dataModel.put("packagePath",dataTable.getBasePackage());
        //表名
        dataModel.put("tableName",dataTable.getTableName());
        //实体名
        dataModel.put("entityName",dataTable.getEntityName());
        //字段列表
        dataModel.put("fieldList",dataTable.getFieldList());
        //字段对应的类全路径
        Set<String> classPathSet = new HashSet<>();
        for(TableField field : dataTable.getFieldList()){
            String className = field.getPropertyClass().getName();
            if(className.contains("java.lang")){//不需要显示引入
                continue;
            }
            classPathSet.add(className);
        }
        dataModel.put("impClassList",classPathSet);
        return dataModel;
    }




    /**
     * 模版文件的
     * @return
     */
    String getTemplateFileName();
}
