package org.wang.service.generate.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.wang.constant.ProjectConfigEnum;
import org.wang.constant.TemplateTypeEnum;
import org.wang.entity.ResultsVo;
import org.wang.entity.generate.dto.GenerateParamDto;
import org.wang.entity.generate.DataTable;
import org.wang.entity.generate.TableField;
import org.wang.service.generate.CodeGenerateService;
import org.wang.service.generate.DataTableHandler;
import org.wang.util.FreeMarkerUtil;

import java.io.File;
import java.util.List;

@Service
public class CodeGenerateServiceImpl implements CodeGenerateService {

    @Autowired
    private DataTableHandler dataTableHandler;

    @Autowired
    private FreeMarkerUtil freeMarkerUtil;

    public ResultsVo<?> generateCodeFile(GenerateParamDto dto){
        DataTable table = dataTableHandler.parseTableInfo(dto.getTableName(),dto.getEntityNameNotNull());
        if(table == null){
            return ResultsVo.fail("未查询到数据表");
        }
        mappingEntityByTable(table,dto);
        Boolean isSuccess = true;
        //查询项目配置
        ProjectConfigEnum projectConfig = ProjectConfigEnum.getByProjectCode(dto.getProjectCode());
        for(TemplateTypeEnum templateType : TemplateTypeEnum.values()) {
            Boolean res = freeMarkerUtil.generateCodeByType(table, templateType.name(),projectConfig);
            if(!res){
                isSuccess = false;
            }
        }
        return isSuccess? ResultsVo.success() : ResultsVo.fail("执行失败");
    }

    @Override
    public List<String> getFolderList() {
        return freeMarkerUtil.getFirstLevelFolders();
    }


    @Override
    public String getLastUpdateTime() {
        String lastUpdateTime = freeMarkerUtil.getLastUpdateTime();
        return StringUtils.hasText(lastUpdateTime) ? lastUpdateTime : "数天前";
    }

    @Override
    public File getDownLoadFileZip(String folder) {
        //校验文件夹是否存在
        List<String> folders = getFolderList();
        if(!folders.contains(folder)){
            return null;
        }
        String toZipFolder = freeMarkerUtil.getCodeBasePath() + "/" + folder;
        String zipFilePath = freeMarkerUtil.getCodeBasePath() + "/" + folder + ".zip";
        File file = freeMarkerUtil.zipDirectory(toZipFolder,zipFilePath);
        return file;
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
