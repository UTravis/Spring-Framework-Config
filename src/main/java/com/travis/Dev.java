package com.travis;

public class Dev {
    private int age;
    private Technology laptop;

    public void setAge(int age) {
        this.age = age;
    }    

    public int getAge() {
        return age;
    }

    public Dev(){
        System.out.println("Dev object created");
    }

    
    public Dev(Technology laptop) {
        this.laptop = laptop;
    }

    public void build() {
        laptop.compile();
        System.out.println("Dev build");
    }
}
