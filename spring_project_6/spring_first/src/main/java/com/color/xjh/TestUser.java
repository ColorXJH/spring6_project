package com.color.xjh;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @ClassName TestUser
 * @Description TODO
 * @Author ColorXJH
 * @Date 2026/12/9 15:27
 * @Version 1.0
 */
public class TestUser {
    private Logger logger= LoggerFactory.getLogger(TestUser.class);
    @Test
    public void testUser(){
        //加载配置文件
            // 解析xml文件 dom4j技术
            // 获取bean标签中的属性值
            // 使用反射根据类的全路径创建对象：
                // 反射方法参见下方方法testUserReflect
            // 创建的bean放哪里 查看源码 DefaultListableBeanFactory中beanDefinitionMap属性
                //放到一个map中 key是id表示 value是BeanDefinition（bean的描述信息）
        //获取创建对象
        //调用方法
        ApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");
        User user = (User)context.getBean("user");
        System.out.println(user);
        user.add();

        logger.info("---logger--info---");

    }

    @Test
    public void testUserReflect(){
        try {
            Class<?> clazz= Class.forName("com.color.xjh.User");
            //Object object = clazz.newInstance();
            User object =(User) clazz.getDeclaredConstructor().newInstance();
            System.out.println(object);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
