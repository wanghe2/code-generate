package ${projectConfig.rootPackagePath}.service.${baseFolder};

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import ${projectConfig.rootPackagePath}.${projectConfig.entityPath}.${projectConfig.resultVoPath};
import ${projectConfig.rootPackagePath}.${projectConfig.entityPath}.${baseFolder}.${entityName};
import ${projectConfig.rootPackagePath}.${projectConfig.entityPath}.${baseFolder}.dto.${entityName}Dto;
import ${projectConfig.rootPackagePath}.service.${baseFolder}.${entityName}Service;
import ${projectConfig.rootPackagePath}.dao.${baseFolder}.${entityName}Mapper;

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

    public PageInfo<${entityName}> getList(${entityName}Dto dto){
        PageHelper.startPage(dto.getPageNum(),dto.getPageSize());
        Wrapper<${entityName}> params = Wrappers.<${entityName}>lambdaQuery()
                //wh-todo
                .orderByDesc(${entityName}::getId);
        List<${entityName}> list = ${instanceName}Mapper.selectList(params);
        return new PageInfo<>(list);
    }

    @Override
    public ${projectConfig.resultVoName}<?> save(${entityName} ${instanceName}){
        if(${instanceName}.getId() != null){
            return update(${instanceName});
        }
        //wh-todo
        ${instanceName}Mapper.insert(${instanceName});
        return ${projectConfig.resultVoName}.success();
    }

    private ${projectConfig.resultVoName}<?> update(${entityName} ${instanceName}) {
        ${entityName} ${instanceName}Db = queryById(${instanceName}.getId());
        Assert.notNull(${instanceName}Db,"数据不存在");
        //wh-todo
        ${instanceName}Mapper.updateById(${instanceName});
        return ${projectConfig.resultVoName}.success();
    }

    @Override
    public ${projectConfig.resultVoName}<?> updateStatus(${entityName} ${instanceName}){
        ${entityName} ${instanceName}Db = queryById(${instanceName}.getId());
        Assert.notNull(${instanceName}Db,"数据不存在");
        //wh-todo
        ${instanceName}Mapper.updateById(${instanceName});
        return ${projectConfig.resultVoName}.success();
    }

    @Override
    public ${projectConfig.resultVoName}<?> deleteById(Integer id){
        ${entityName} ${instanceName}Db = queryById(id);
        Assert.notNull(${instanceName}Db,"数据不存在");
        //wh-todo 逻辑删除或物理删除
        ${instanceName}Mapper.deleteById(id);
        return ${projectConfig.resultVoName}.success();
    }

    @Override
    public ${entityName} queryById(Integer id){
        ${entityName} ${instanceName} = ${instanceName}Mapper.selectById(id);
        return ${instanceName};
    }

}