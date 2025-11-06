package org.wang.util.adapter;

import org.springframework.stereotype.Component;
import org.wang.constant.TemplateTypeEnum;
import org.wang.entity.generate.DataTable;
import org.wang.entity.generate.TableField;
import org.wang.util.StringUtil;

import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Component
public class GeneratorAdapter {

    private static String templateFileBasePath = "/sample/";

    private String rootPackage = "org.wang.";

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
        String currentRelativePath = System.getProperty("user.dir");
        //存放文件的根目录
        File rootFolder = new File(currentRelativePath + "/outFile");
        if(!rootFolder.exists()){
            rootFolder.mkdir();
        }
        //根目录下的指定目录 ，按业务划分
        File baseFolder= new File(rootFolder.getAbsolutePath() + "/" + table.getBaseFolder());
        if(!baseFolder.exists()){
            baseFolder.mkdir();
        }
        //具体文件的目录 ，根据文件的类型划分
        File detailFolder = new File(baseFolder.getAbsolutePath() + "/" + templateType);
        if(!detailFolder.exists()){
            detailFolder.mkdir();
        }
        String path = detailFolder.getAbsolutePath() + "/"
               + table.getEntityName() + getFileSuffix(templateType);
       return path;
    }

    /**
     * 根据类型生成对应的文件后缀
     * @param templateType
     * @return
     */
    private String getFileSuffix(String templateType){
        TemplateTypeEnum typeEnum = TemplateTypeEnum.getByType(templateType);
        String suffix = typeEnum.getFileSuffix() + ".java";
        return suffix;
    }

    /**
     * 填充数据模型
     * @param dataTable
     * @return
     */
    public Map<String,Object> getDataModel(DataTable dataTable,String templateType){
        Map<String,Object> dataModel = new HashMap<>();
        TemplateTypeEnum typeEnum = TemplateTypeEnum.getByType(templateType);
        //包路径
        String packagePath = rootPackage + dataTable.getBaseFolder() + typeEnum.getPackageFolder();
        dataModel.put("packagePath",packagePath);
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
}
