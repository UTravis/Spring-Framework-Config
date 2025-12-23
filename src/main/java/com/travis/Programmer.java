package com.travis;

public class Programmer {
    private Technology tech;

    public Programmer(){
        System.out.println("Programmer object created");
    }

    public Technology getTech() {
        return tech;
    }

    public void setTech(Technology tech) {
        this.tech = tech;
    }

    public void code() {
        tech.compile();
        System.out.println("Programmer is coding");
    }

}
