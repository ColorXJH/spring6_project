package com.color.xjh.spring_ioc_xml;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @ClassName TestUser
 * @Description TODO
 * @Author ColorXJH
 * @Date 2026/12/10 15:18
 * @Version 1.0
 */
public class TestUser {
    private Logger logger = LoggerFactory.getLogger(TestUser.class);
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");
        User user=(User) context.getBean("user");
        user.run();
        User user2=(User) context.getBean(User.class);
        user2.run();
        User user3=(User) context.getBean("user",User.class);
        user3.run();
        UserDao userDao=(UserDao) context.getBean("userDaoImpl1",UserDao.class);
        userDao.run();

        //Student student=(Student) context.getBean("student",Student.class);
        //System.out.println(student);

        Student student2=(Student) context.getBean("student2",Student.class);
        System.out.println(student2);
    }
}
