package com.cdkglobal.automobile;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



public class AutomobileTest {

    private static final Logger logger =
            LoggerFactory.getLogger(AutomobileTest.class);

    @PostConstruct
    public void calTest(){
        logger.info("cal test executing");
    }
}
