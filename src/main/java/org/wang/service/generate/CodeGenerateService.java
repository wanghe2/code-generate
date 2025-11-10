package org.wang.service.generate;

import org.wang.entity.ResultsVo;
import org.wang.entity.generate.dto.GenerateParamDto;

import java.io.File;
import java.util.List;

public interface CodeGenerateService {

    /**
     * 生成代码文件
     * @param dto
     * @return
     */
    ResultsVo<?> generateCodeFile(GenerateParamDto dto);

    /**
     * 获取存放生成代码的文件夹列表
     * @return
     */
    List<String> getFolderList();

    String getLastUpdateTime();

    /**
     * 获取要下载的文件夹压缩包
     * @param folder
     * @return
     */
    File getDownLoadFileZip(String folder);
}
