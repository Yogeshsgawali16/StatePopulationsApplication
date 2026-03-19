package com.java;



import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

 public static void main(String[] args) {

 ApplicationContext ctx=new ClassPathXmlApplicationContext("bean.xml");

 Employee emp=(Employee)	ctx.getBean("e");

 emp.show();

 }

}