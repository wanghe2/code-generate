package ${rootPath}.service.${baseFolder};

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import ${rootPath}.entity.ResultsVo;
import ${rootPath}.entity.${baseFolder}.${entityName};
import ${rootPath}.entity.${baseFolder}.dto.${entityName}Dto;
import ${rootPath}.service.${baseFolder}.${entityName}Service;
import ${rootPath}.dao.${baseFolder}.${entityName}Mapper;

import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ${entityName}ServiceImpl implements ${entityName}Service  {

    @Resource
    private ${entityName}Mapper ${instanceName}Mapper;

    PageInfo<${entityName}> getList(${entityName}Dto dto){
        PageHelper.startPage(dto.getPageNum(),dto.getPageSize());
        Wrapper<${entityName}> params = Wrappers.<${entityName}>lambdaQuery()
                //wh-todo
                .orderByDesc(${entityName}::getId);
        List<${entityName}> list = ${instanceName}Mapper.selectList(params);
        return new PageInfo<>(list);
    }

    ResultsVo<?> save(${entityName} ${instanceName}){
        if(${instanceName}.getId() != null){
            return update(${instanceName});
        }
        ${instanceName}.setStatus(0);
        ${instanceName}.setIsDel(0);
        ${instanceName}.setCreateTime(new Date());
        ${instanceName}Mapper.insert(${instanceName});
        return ResultsVo.success();
    }

    private ResultsVo<?> update(${entityName} ${instanceName}) {
        ${entityName} ${instanceName}Db = queryById(${instanceName}.getId());
        Assert.notNull(${instanceName}Db,"数据不存在");
        //wh-todo
        ${instanceName}Mapper.updateById(${instanceName});
        return ResultsVo.success();
    }

    ResultsVo<?> updateStatus(${entityName} ${instanceName}){
        ${entityName} ${instanceName}Db = queryById(${instanceName}.getId());
        Assert.notNull(${instanceName}Db,"数据不存在");
        //wh-todo
        ${instanceName}Mapper.updateById(${instanceName});
        return ResultsVo.success();
    }

    ResultsVo<?> deleteById(Integer id){
        ${entityName} ${instanceName}Db = queryById(${instanceName}.getId());
        Assert.notNull(${instanceName}Db,"数据不存在");
        //wh-todo 逻辑删除或物理删除
        ${instanceName}Mapper.deleteById(id);
        return ResultsVo.success();
    }

    ${entityName} queryById(Integer id){
        ${entityName} ${instanceName} = ${instanceName}Mapper.selectById(id);
        return ${instanceName};
    }

}