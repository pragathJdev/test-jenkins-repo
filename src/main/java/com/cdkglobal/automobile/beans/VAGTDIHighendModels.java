package com.cdkglobal.automobile.beans;

import lombok.*;


public class VAGTDIHighendModels {
    private int id;
    private String name;
    private int cc;
    private int BHP;


    public int getId() {
        return id;
    }

    public java.lang.String getName() {
        return name;
    }

    public int getCc() {
        return cc;
    }

    public int getBHP() {
        return BHP;
    }

    public VAGTDIHighendModels(int id, String name, int cc, int BHP) {
        this.id = id;
        this.name=name;
        this.cc = cc;
        this.BHP = BHP;
    }
}
