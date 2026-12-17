package com.color.xjh.spring_ioc_xml;/**
 * @ClassName: Employee
 * @Package: com.color.xjh.spring_ioc_xml
 * @Description:
 * @Datetime: 2026/12/14 21:28
 * @author: ColorXJH
 */

/**
 * @description:
 * @author ColorXJH
 * @date 2026/12/14 21:28
 * @version 1.0
 */
public class Employee {
    private Department department;
    private String name;
    private Integer age;
    public void work(){
        System.out.println("---Employee work---- "+name+" "+age);
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Department getDepartment() {
        return department;
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "department=" + department +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public Employee() {
    }

    public Employee(Department department, String name, Integer age) {
        this.department = department;
        this.name = name;
        this.age = age;
    }
}
