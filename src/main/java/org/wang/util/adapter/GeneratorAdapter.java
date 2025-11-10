package org.wang.util.adapter;

import org.springframework.stereotype.Component;
import org.wang.constant.ProjectConfigEnum;
import org.wang.constant.TemplateTypeEnum;
import org.wang.entity.generate.DataTable;
import org.wang.entity.generate.TableField;
import org.wang.util.StringUtil;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Component
public class GeneratorAdapter {

    private static String templateFileBasePath = "/sample/";

    public static String fileSaveBaseFolder = "outFile";

    /**
     * 获取模版文件的路径 ，在resources/templates/sample下
     * @param templateType
     * @return
     */
    public String getTemplateFilePath(String templateType) {
        return templateFileBasePath + templateType + ".ftl";
    }

    /**
     * 指定代码文件的生成路径 ，在指定路径下 ，根据类型不同，存放在不同的文件夹下
     * @param table
     * @param templateType
     * @return
     */
    public String getOutFilePath(DataTable table, String templateType) {
        TemplateTypeEnum typeEnum = TemplateTypeEnum.getByType(templateType);
        //具体文件夹路径
        String detailFolder = Paths.get(getOutFileBasePath(),table.getBaseFolder(),templateType).toString();
        File folderFile = new File(detailFolder);
        if(!folderFile.exists()){
            //逐层创建
            folderFile.mkdirs();
        }
        //具体文件
        String path = detailFolder + "/" + table.getEntityName() +
                typeEnum.getFileSuffix() + typeEnum.getFileType();
        return path;
    }

    /**
     * 获取代码文件存放的顶级目录
     */
    public String getOutFileBasePath() {
        //项目所在根路径
        String currentRelativePath = System.getProperty("user.dir");
        //指定路径 ，根据业务划分
        Path baseFolder = Paths.get(currentRelativePath,fileSaveBaseFolder);
        return baseFolder.toString();
    }

    /**
     * 填充数据模型
     * @param dataTable
     * @return
     */
    public Map<String,Object> getDataModel(DataTable dataTable,ProjectConfigEnum projectConfigEnum){
        Map<String,Object> dataModel = new HashMap<>();
        //项目配置
        dataModel.put("projectConfig",projectConfigEnum);
        //业务路径
        dataModel.put("baseFolder",dataTable.getBaseFolder());
        //表名
        dataModel.put("tableName",dataTable.getTableName());
        //实体名
        dataModel.put("entityName",dataTable.getEntityName());
        //实例名 (实体名首字母小写)
        dataModel.put("instanceName",StringUtil.lowerCaseInitial(dataTable.getEntityName()));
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


}
