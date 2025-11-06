package ${rootPath}.controller.${baseFolder};

import com.github.pagehelper.PageInfo;
import ${rootPath}.entity.ResultsVo;

import ${rootPath}.entity.${baseFolder}.${entityName};
import ${rootPath}.entity.${baseFolder}.dto.${entityName}Dto;
import ${rootPath}.service.${baseFolder}.${entityName}Service;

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
    public ResultsVo<PageInfo<${entityName}>> getList(${entityName}Dto dto){
        PageInfo<${entityName}> pageData = ${instanceName}Service.getList(dto);
        return ResultsVo.ok(pageData);
    }

    @ApiOperation("保存")
    @PostMapping("save")
    public ResultsVo<?> save(${entityName} ${instanceName}){
        if(${instanceName}.getId() == null){
            ${instanceName}.setCreateUser((String) request.getAttribute("username"));
        }
        ResultsVo<?> res = articleService.save(article);
        return res;
    }

    @ApiOperation("更新状态")
    @PostMapping("updateStatus")
    public ResultsVo<?> updateStatus(${entityName} ${instanceName}){
        Assert.notNull(${instanceName}.getId(),"id为空");
        ResultsVo<?> res = ${instanceName}Service.updateStatus(${instanceName});
        return res;
    }

    @ApiOperation("删除")
    @PostMapping("deleteById")
    public ResultsVo<?> deleteById(Integer id){
        ResultsVo<?> res = ${instanceName}Service.deleteById(id);
        return res;
    }

    @ApiOperation("根据id获取信息")
    @GetMapping("info")
    public ResultsVo<${entityName}> queryById(Integer id){
        ${entityName} ${instanceName} = ${instanceName}Service.queryById(id);
        return ResultsVo.ok(${instanceName});
    }

}
