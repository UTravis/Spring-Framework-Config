package com.travis;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        
        
        /* Dev dev = context.getBean(Dev.class);
        dev.build(); */

        /* Laptop laptop = context.getBean(Laptop.class);
        laptop.compile(); */ 

        /* Computer computer = context.getBean(Computer.class);
        computer.compile(); */

        Programmer programmer = context.getBean(Programmer.class);
        programmer.code();
    }
}
