package org.wang.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.wang.constant.TemplateTypeEnum;
import org.wang.entity.dto.GenerateParamDto;
import org.wang.entity.generate.DataTable;
import org.wang.entity.generate.TableField;
import org.wang.service.CodeGenerateService;
import org.wang.service.DataTableHandler;
import org.wang.util.FreeMarkerUtil;

import java.util.Arrays;
import java.util.List;

@Service
public class CodeGenerateServiceImpl implements CodeGenerateService {

    @Autowired
    private DataTableHandler dataTableHandler;

    @Autowired
    private FreeMarkerUtil freeMarkerUtil;

    public String generateCodeFile(GenerateParamDto dto){
        DataTable table = dataTableHandler.parseTableInfo(dto.getTableName(),dto.getEntityNameNotNull());
        if(table == null){
            return "执行失败：未查询到数据表";
        }
        mappingEntityByTable(table,dto);
        Boolean isSuccess = true;
        List<String> templateTypes = Arrays.asList("controller","entity","dto");
        for(String templateType : templateTypes) {
            Boolean res = freeMarkerUtil.generateCodeByType(table, templateType);
            if(!res){
                isSuccess = false;
            }
        }
        return isSuccess? "执行成功" : "执行失败";
    }

    /**
     * 对表信息做加工 - 映射实体
     * @param table
     * @param dto
     */
    private void mappingEntityByTable(DataTable table,GenerateParamDto dto) {
        //加工实体名称
        table.setEntityName(dto.getEntityNameNotNull());
        //设置存放文件夹
        table.setBaseFolder(dto.getFolderNameNotNull());
        //将对应的字段映射成实体属性
        List<TableField> fieldList = table.getFieldList();
        fieldList.forEach(a-> a.mappingProperty());
    }
}
