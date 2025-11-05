package org.wang.util;

import freemarker.template.Configuration;
import freemarker.template.Template;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.wang.constant.TemplateTypeEnum;
import org.wang.entity.generate.DataTable;
import org.wang.util.adapter.GeneratorAdapter;
import org.wang.util.adapter.IGenerator;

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
     * @return
     */
    public Boolean generateCodeByType(DataTable table, String templateType){
        Template template = getTemplate(templateType);
        if(template == null){
            return false;
        }
        String outFile = generatorAdapter.getOutFilePath(table,templateType);
        try(FileWriter fileWriter = new FileWriter(outFile)){
            Map<String,Object> dataModel = getDataModel(table,templateType);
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
     * @param templateType
     * @return
     */
    private Map<String,Object> getDataModel(DataTable table,String templateType){
        IGenerator generator = generatorAdapter.getGeneratorByType(templateType);
        Map<String,Object> model = generator.getDataModel(table);
        return model;
    }
}
