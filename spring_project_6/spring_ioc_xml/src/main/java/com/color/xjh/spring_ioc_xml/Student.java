package com.color.xjh.spring_ioc_xml;

/**
 * @ClassName Student
 * @Description TODO
 * @Author ColorXJH
 * @Date 2026/12/10 15:45
 * @Version 1.0
 */
public class Student {
    private String name;
    private Integer age;

    public Student(String name, Integer age) {
        System.out.println("有参构造函数执行");
        this.name = name;
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    public Student() {
        System.out.println("无参构造函数执行");
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public static void main(String[] args) {
        Student student=new Student();
        student.setAge(18);
        student.setName("COLOR");
        System.out.println(student);

        Student student1=new Student("XJH",19);
        System.out.println(student1);

    }
}
