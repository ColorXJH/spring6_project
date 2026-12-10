package com.color.xjh;

/**
 * @ClassName User
 * @Description TODO
 * @Author ColorXJH
 * @Date 2026/12/9 15:19
 * @Version 1.0
 */
public class User {

    private String name;

    private Person person;

    public User(){
        System.out.println("User--first");
    }

    public void add(){
        System.out.println("--add--");
    }

    public static void main(String[] args) {
        //User user = new User();
        //user.add();
    }
}

