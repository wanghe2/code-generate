package org.wang.util.adapter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import org.wang.constant.TemplateTypeEnum;
import org.wang.entity.generate.DataTable;
import org.wang.util.StringUtil;

import java.io.File;
import java.util.Map;

@Component
public class GeneratorAdapter {

    private static String templateFileBasePath = "/sample/";

    @Autowired
    private ApplicationContext applicationContext;

    private Map<String,IGenerator> generatorMap;

    /**
     * 根据模板类型，获取对应的代码生成器
     * @param templateType
     * @return
     */
    public IGenerator getGeneratorByType(String templateType){
        Map<String,IGenerator> map = getGeneratorMap();
        for(IGenerator generator : map.values()){
            if(templateType.equals(generator.getType())){
                return generator;
            }
        }
        return null;
    }

    public Map<String,IGenerator> getGeneratorMap(){
        if(generatorMap != null){
            return generatorMap;
        }
        generatorMap = applicationContext.getBeansOfType(IGenerator.class);
        return generatorMap;
    }

    public String getTemplateFilePath(String templateType) {
        IGenerator generator = getGeneratorByType(templateType);
        return templateFileBasePath + generator.getTemplateFileName();
    }

    public String getOutFilePath(DataTable table, String templateType) {
       String path = getOutFilePath(table.getBaseFolder()) + "/" + table.getEntityName() + getFileSuffix(templateType);
       return path;
    }

    /**
     * 生成文件的存放路径
     * @return
     */
    private String getOutFilePath(String folderName){
        String currentRelativePath = System.getProperty("user.dir");
        File baseFolder = new File(currentRelativePath + "/outFile");
        if(!baseFolder.exists()){
            baseFolder.mkdir();
        }
        File folder= new File(baseFolder.getAbsolutePath() + "/" + folderName);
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
        if(templateType.equals(TemplateTypeEnum.entity.name())){
            return ".java";
        }
        String suffix = StringUtil.capitalizeInitial(templateType) + ".java";
        return suffix;
    }
}
