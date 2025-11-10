package org.wang;

import org.junit.jupiter.api.Test;
import org.wang.util.FreeMarkerUtil;
import org.wang.util.adapter.GeneratorAdapter;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class FileTest {

    @Test
    public void fileFolder(){
        List<String> files = getFirstLevelFolders();
        System.err.println(files);
    }

    public List<String> getFirstLevelFolders() {
        List<String> folderList = new ArrayList<>();
        //项目所在根路径
        String currentRelativePath = System.getProperty("user.dir");
        //存放代码文件的顶级目录
        Path codePath = Paths.get(currentRelativePath, GeneratorAdapter.fileSaveBaseFolder);
        File folderFile = new File(codePath.toString());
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


    @Test
    public void zipTest() {
        FreeMarkerUtil freeMarkerUtil = new FreeMarkerUtil();
        String srcDir = "E:\\wh\\study\\self\\code-generate\\outFile\\user"; // 源文件夹路径
        String zipFilePath = "E:\\wh\\study\\self\\code-generate\\outFile\\userOut.zip"; // 输出ZIP文件路径
        try {
            File file = freeMarkerUtil.zipDirectory(srcDir, zipFilePath);
            System.out.println(file.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
