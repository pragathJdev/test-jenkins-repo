package com.cdkglobal.automobile.beans;

import lombok.*;

@NoArgsConstructor
@Getter
@Setter
public class VAGTDIHighendModels {

    private int id;
    private String name;
    private int cc;
    private int BHP;

    public VAGTDIHighendModels(int id, String name, int cc, int BHP) {
        this.id = id;
        this.name = name;
        this.cc = cc;
        this.BHP = BHP;
    }




}
