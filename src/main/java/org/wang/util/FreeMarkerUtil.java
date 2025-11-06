package org.wang.util;

import freemarker.template.Configuration;
import freemarker.template.Template;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.wang.constant.ProjectConfigEnum;
import org.wang.entity.generate.DataTable;
import org.wang.util.adapter.GeneratorAdapter;

import java.io.FileWriter;
import java.util.Map;

@Component
public class FreeMarkerUtil {

    @Autowired
    private Configuration configuration;

    @Autowired
    private GeneratorAdapter generatorAdapter;

    public Template getTemplate(String templateType){
        String templatePath = generatorAdapter.getTemplateFilePath(templateType);
        if(templatePath == null){
            return null;
        }
        try {
            Template template = configuration.getTemplate(templatePath);
            return template;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 根据类型去生成代码文件
     * @param templateType
     * @param projectConfig
     * @return
     */
    public Boolean generateCodeByType(DataTable table, String templateType, ProjectConfigEnum projectConfig){
        Template template = getTemplate(templateType);
        if(template == null){
            return false;
        }
        String outFile = generatorAdapter.getOutFilePath(table,templateType);
        try(FileWriter fileWriter = new FileWriter(outFile)){
            Map<String,Object> dataModel = getDataModel(table,projectConfig);
            template.process(dataModel,fileWriter);
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }


    /**
     * 根据类型去填充对应的数据模型
     * @param table
     * @param projectConfig
     * @return
     */
    private Map<String,Object> getDataModel(DataTable table,ProjectConfigEnum projectConfig){
        Map<String,Object> model = generatorAdapter.getDataModel(table,projectConfig);
        return model;
    }
}
