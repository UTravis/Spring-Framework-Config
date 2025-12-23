package com.travis;

public class Laptop implements Technology {
    private String ram;
    private String storage;

    public Laptop(){
        System.out.println("Laptop object created");
    }

    public Laptop(String ram, String storage) {
        this.ram = ram;
        this.storage = storage;
    }

    @Override
    public void compile(){
        System.out.println("This laptop is compiling on " + ram + " RAM and " + storage + " storage.");
    }
}
