package ${rootPath}.service.${baseFolder};

import com.github.pagehelper.PageInfo;

import ${rootPath}.entity.ResultsVo;
import ${rootPath}.entity.${baseFolder}.${entityName};
import ${rootPath}.entity.${baseFolder}.dto.${entityName}Dto;

public interface ${entityName}Service {

    PageInfo<${entityName}> getList(${entityName}Dto dto);

    ResultsVo<?> save(${entityName} ${instanceName});

    ResultsVo<?> updateStatus(${entityName} ${instanceName});

    ResultsVo<?> deleteById(Integer id);

    ResultsVo<${entityName}> queryById(Integer id);

}