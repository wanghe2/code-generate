package org.wang.util;

import freemarker.template.Configuration;
import freemarker.template.Template;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileWriter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class FreeMarkerUtil {

    private List<String> templateTypes = Arrays.asList("controller","service","serviceImpl","dao","entity","mapper");

    @Autowired
    private Configuration configuration;

    public Template getTemplate(String templateType){
        if(!templateTypes.contains(templateType)){
            return null;
        }
        try {
            Template template = configuration.getTemplate("/sample/" + templateType + ".ftl");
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
    public Boolean generateCodeByType(String instanceName, String templateType){
        Template template = getTemplate(templateType);
        if(template == null){
            return false;
        }
        String outFile = getOutFilePath() + "/" + instanceName + getFileSuffix(templateType);
        try(FileWriter fileWriter = new FileWriter(outFile)){
            Map<String,Object> dataModel = getDataModel(instanceName,templateType);
            template.process(dataModel,fileWriter);
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 生成文件的存放路径
     * @return
     */
    private String getOutFilePath(){
        String currentRelativePath = System.getProperty("user.dir");
        File folder = new File(currentRelativePath + "/outFile");
        if(!folder.exists()){
            folder.mkdir();
        }
        return folder.getAbsolutePath();
    }

    /**
     * 根据类型生成对应的文件后缀
     * @param templateType
     * @return
     */
    private String getFileSuffix(String templateType){
        String suffix = StringUtil.capitalizeInitial(templateType) + ".java";
        return suffix;
    }

    /**
     * 根据类型去填充对应的数据模型
     * @param instanceName
     * @param templateType
     * @return
     */
    private Map<String,Object> getDataModel(String instanceName,String templateType){
        Map<String,Object> model = new HashMap<>();
        model.put("name",instanceName);
        return model;
    }
}
