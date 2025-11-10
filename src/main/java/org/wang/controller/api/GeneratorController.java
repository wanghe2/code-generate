package org.wang.controller.api;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.wang.entity.ResultsVo;
import org.wang.entity.generate.dto.GenerateParamDto;
import org.wang.service.generate.CodeGenerateService;

import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.URLEncoder;

@RestController
@RequestMapping("/generate")
public class GeneratorController {

    @Autowired
    private CodeGenerateService codeGenerateService;

    @Autowired
    private HttpServletResponse response;

    @PostMapping("generateCode")
    public ResultsVo<?> generateCode(@RequestBody GenerateParamDto params){
        if(!StringUtils.hasText(params.getTableName())){
            return ResultsVo.fail("表名为空");
        }
        ResultsVo<?> res = codeGenerateService.generateCodeFile(params);
        return res;
    }

    @GetMapping("download/{folder}")
    public void downloadFiles(@PathVariable String folder) throws Exception {
        File file = codeGenerateService.getDownLoadFileZip(folder);
        if(file == null || !file.exists()){
            response.getWriter().println("download error , not found file");
            return;
        }
        //下载文件
        response.setContentType("application/zip");
        response.setHeader("Access-Control-Expose-Headers","Content-Disposition");
        response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(file.getName(), "utf-8"));
        try( FileInputStream in=new FileInputStream(file);
             OutputStream out=response.getOutputStream();) {
            //服务器读取图片,通过输出流输出到客户端
            byte[] by = new byte[1024];
            int length = 0;
            while ((length = in.read(by)) != -1) {
                out.write(by, 0, length);
            }
            out.flush();
        }catch (Exception e){
            e.printStackTrace();
        }
        //删除临时文件
        file.delete();
    }
}
