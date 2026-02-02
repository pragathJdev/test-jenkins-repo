package com.cdkglobal.automobile.controller;

import com.cdkglobal.automobile.beans.VAGTDIHighendModels;
import jakarta.websocket.server.PathParam;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class LuxeryCarOEMController {

    @GetMapping
    public String helloAutomobileSociety(){
        return "Hello and welcome to Automobile world. Lets explore into Auto techs";
    }
    @GetMapping("/ev")
    public String helloAutoEVSociety(){
        return "Hello and welcome to EV world. Lets explore into Auto techs";
    }


    @GetMapping(value = "/VAG/VW", produces = MediaType.APPLICATION_JSON_VALUE)
    public VAGTDIHighendModels getMyVAG(){
        return new VAGTDIHighendModels(111,"VW Jetta MK6", 1968, 140);
    }

    @GetMapping(value = "/VAG/allcars", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<VAGTDIHighendModels> getAllVAGModels(@PathVariable("a") int is){
        return List.of(new VAGTDIHighendModels(111,"VW Jetta MK6", 1968, 140),
                new VAGTDIHighendModels(112,"VW Jetta MK7", 1968, 140),
                new VAGTDIHighendModels(113,"VW Passat B7", 1968, 170)
                );
    }
}
