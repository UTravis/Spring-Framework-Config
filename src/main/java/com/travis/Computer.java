package com.travis;

public class Computer implements Technology {
    private Technology laptop;

    public void setLaptop(Technology laptop){
        this.laptop = laptop;
    }

    public void compile() {
        System.out.println("Computer delegating compile to laptop");
        laptop.compile();
    }
}
