package ${projectConfig.rootPackagePath}.controller.${baseFolder};

import com.github.pagehelper.PageInfo;
import ${projectConfig.rootPackagePath}.${projectConfig.entityPath}.${projectConfig.resultVoPath};

import ${projectConfig.rootPackagePath}.${projectConfig.entityPath}.${baseFolder}.${entityName};
import ${projectConfig.rootPackagePath}.${projectConfig.entityPath}.${baseFolder}.dto.${entityName}Dto;
import ${projectConfig.rootPackagePath}.service.${baseFolder}.${entityName}Service;

import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

@RestController
@RequestMapping("/${baseFolder}/${instanceName}")
public class ${entityName}Controller {

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private ${entityName}Service ${instanceName}Service;

    @ApiOperation("列表")
    @GetMapping("list")
    public ${projectConfig.resultVoName}<PageInfo<${entityName}>> getList(${entityName}Dto dto){
        PageInfo<${entityName}> pageData = ${instanceName}Service.getList(dto);
        return ${projectConfig.resultVoName}.ok(pageData);
    }

    @ApiOperation("保存")
    @PostMapping("save")
    public ${projectConfig.resultVoName}<?> save(${entityName} ${instanceName}){
        //wh-todo
        ${projectConfig.resultVoName}<?> res = ${instanceName}Service.save(${instanceName});
        return res;
    }

    @ApiOperation("更新状态")
    @PostMapping("updateStatus")
    public ${projectConfig.resultVoName}<?> updateStatus(${entityName} ${instanceName}){
        Assert.notNull(${instanceName}.getId(),"id为空");
        ${projectConfig.resultVoName}<?> res = ${instanceName}Service.updateStatus(${instanceName});
        return res;
    }

    @ApiOperation("删除")
    @PostMapping("deleteById")
    public ${projectConfig.resultVoName}<?> deleteById(Integer id){
        ${projectConfig.resultVoName}<?> res = ${instanceName}Service.deleteById(id);
        return res;
    }

    @ApiOperation("根据id获取信息")
    @GetMapping("info")
    public ${projectConfig.resultVoName}<${entityName}> queryById(Integer id){
        ${entityName} ${instanceName} = ${instanceName}Service.queryById(id);
        return ${projectConfig.resultVoName}.ok(${instanceName});
    }

}
