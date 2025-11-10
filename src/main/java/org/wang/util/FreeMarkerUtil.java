package org.wang.util;

import freemarker.template.Configuration;
import freemarker.template.Template;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.wang.constant.ProjectConfigEnum;
import org.wang.entity.generate.DataTable;
import org.wang.util.adapter.GeneratorAdapter;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Component
public class FreeMarkerUtil {

    @Autowired
    private Configuration configuration;

    @Autowired
    private GeneratorAdapter generatorAdapter;

    private String lastUpdateTime;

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

    /**
     * 获取所有的一级目录
     * @return
     */
    public List<String> getFirstLevelFolders() {
        List<String> folderList = new ArrayList<>();
        String codeBasePath = getCodeBasePath();
        File folderFile = new File(codeBasePath);
        if(!folderFile.exists()){
            return folderList;
        }
        for(File subFile : folderFile.listFiles()){
            if(subFile.isDirectory()){
                folderList.add(subFile.getName());
            }
        }
        return folderList;
    }

    /**
     * 获取代码文件存放的顶级目录
     * @return
     */
    public String getCodeBasePath(){
        return generatorAdapter.getOutFileBasePath();
    }

    /**
     * 文件夹及对应文件的压缩
     * @param srcDir 文件夹位置
     * @param zipFilePath 压缩包路径
     * @return
     * @throws IOException
     */
    public File zipDirectory(String srcDir, String zipFilePath) {
        File zipFile = new File(zipFilePath);
        //如果压缩文件已存在，先删除
        if(zipFile.exists()){
            zipFile.delete();
        }
        Path srcPath = Path.of(srcDir);
        if(!new File(srcPath.toString()).exists()){
            return null;
        }
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFilePath))) {
            Files.walk(srcPath)
                    .filter(path -> !Files.isDirectory(path)) // 只处理文件，不处理目录
                    .forEach(path -> {
                        File fileToZip = path.toFile();
                        FileInputStream fis;
                        try {
                            fis = new FileInputStream(fileToZip);
                            String zipEntryName = srcPath.relativize(path).toString(); // 获取相对于源目录的路径
                            ZipEntry zipEntry = new ZipEntry(zipEntryName);
                            zos.putNextEntry(zipEntry);

                            byte[] bytes = new byte[1024];
                            int length;
                            while ((length = fis.read(bytes)) >= 0) {
                                zos.write(bytes, 0, length);
                            }
                            zos.closeEntry();
                            fis.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    });
            return new File(zipFilePath);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getLastUpdateTime() {
        return lastUpdateTime;
    }
}
