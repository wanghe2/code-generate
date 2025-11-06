package org.wang.controller.dataInit;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.wang.entity.ResultsVo;
import org.wang.entity.dataInit.DataInitBody;

import java.lang.reflect.Method;
import java.util.List;

@RestController
@RequestMapping("/dataInit")
@Slf4j
public class DataInitController {

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private ApplicationContext applicationContext;

    @PostMapping("executeMethod")
    public ResultsVo<?> executeMethod( @RequestBody DataInitBody initBody)  {
        String username = (String) request.getAttribute("username");
        //不对外放开
        Assert.isTrue("wanghe29".equals(username),"非法用户请求");
        try {
            //获取bean对象
            Object beanObject = applicationContext.getBean(initBody.getBeanName());
            Assert.notNull(beanObject,"bean有误");
            //利用反射去获取到方法
            Class targetClass = Class.forName(initBody.getClassName());
            Method targetMethod = getTargetMethod(targetClass,initBody);
            Assert.notNull(targetMethod,"未找到对应方法");
            //执行方法
            doExecute(beanObject,targetMethod,initBody);
            return ResultsVo.success("执行成功");
        }catch (Exception e){
            log.error("执行初始化方法失败",e);
            return ResultsVo.fail("执行失败:" + e.getMessage());
        }
    }

    /**
     * 执行方法
     * @param beanObject
     * @param targetMethod
     * @param initBody
     */
    private void doExecute(Object beanObject,Method targetMethod,DataInitBody initBody) throws Exception {
        List<Object> params = initBody.getParamValueList();
        Assert.isTrue(params.size() <= 6,"方法参数超长，不支持");
        //由于反射方法的参数是可变长度 ，所以这里需要针对参数个数做处理（挨个判断）
        if(params.size() == 0){
            targetMethod.invoke(beanObject);
        }
        if(params.size() == 1) {
            targetMethod.invoke(beanObject,params.get(0));
        }
        if(params.size() == 2) {
            targetMethod.invoke(beanObject,params.get(0),params.get(1));
        }
        if(params.size() == 3) {
            targetMethod.invoke(beanObject,params.get(0),params.get(1),params.get(2));
        }
        if(params.size() == 4) {
            targetMethod.invoke(beanObject,params.get(0),params.get(1),params.get(2),params.get(3));
        }
        if(params.size() == 5) {
            targetMethod.invoke(beanObject,params.get(0),params.get(1),params.get(2),params.get(3),params.get(4));
        }
        if(params.size() == 6) {
            targetMethod.invoke(beanObject,params.get(0),params.get(1),params.get(2),params.get(3),params.get(4),params.get(5));
        }
    }

    /**
     * 查询目标方法 ：根据方法名称和参数的个数
     * @param targetClass
     * @param initBody
     * @return
     */
    private Method getTargetMethod(Class targetClass,DataInitBody initBody){
        Method[] methods = targetClass.getDeclaredMethods();
        for(Method method : methods){
            if(initBody.getMethodName().equals(method.getName())
                    && initBody.getMethodParams().size() == method.getParameterCount()){
                return method;
            }
        }
        return null;
    }



}
