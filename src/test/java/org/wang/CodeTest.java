package org.wang;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import org.junit.jupiter.api.Test;
import org.wang.util.adapter.GeneratorAdapter;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CodeTest {

    @Test
    public void config() throws IOException, TemplateException {
        // new 出 Configuration 对象，参数为 FreeMarker 版本号
        Configuration configuration = new Configuration(Configuration.VERSION_2_3_32);

        // 指定模板文件所在的路径
        configuration.setDirectoryForTemplateLoading(new File("src/main/resources/sample"));

        // 设置模板文件使用的字符集
        configuration.setDefaultEncoding("utf-8");

        Template template = configuration.getTemplate("controller.ftl");

        Map<String, Object> dataModel = new HashMap<>();
        dataModel.put("name","Test");

        Writer out = new FileWriter("src/main/resources/out/TestController.java");
        template.process(dataModel, out);
        out.close();
    }
}
