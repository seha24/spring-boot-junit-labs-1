package com.seha.junitlab;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.*;

public class ConditionalTest {

    @Test
    @Disabled("don't run test JIRA #123 is fixed")
    @Order(0)
    void basicTest(){}

    @Test
    @EnabledOnOs(OS.WINDOWS)
    @Order(1)
    void testForWindowsOnly(){}

    @Test
    @EnabledOnOs(OS.MAC)
    @Order(2)
    void testForMacOnly(){}

    @Test
    @EnabledOnOs(OS.LINUX)
    @Order(3)
    void testForLinuxOnly(){}

    @Test
    @EnabledOnOs({OS.LINUX, OS.MAC})
    @Order(4)
    void testForLinuxOrMac(){}

    @Test
    @EnabledOnOs({OS.LINUX, OS.WINDOWS})
    @Order(5)
    void testForLinuxOrWindows(){}


    //---------------------------------
    @Test
    @EnabledOnJre(JRE.JAVA_17)
    @Order(6)
    void testForOnlyJava17(){}


    @Test
    @EnabledOnJre(JRE.JAVA_21)
    @Order(7)
    void testForOnlyJava21(){}


    @Test
    @EnabledForJreRange(min = JRE.JAVA_8,max = JRE.JAVA_20)
    @Order(8)
    void testForOnlyJava8ToJava20(){}

    @Test
    @EnabledForJreRange(min = JRE.JAVA_21,max = JRE.JAVA_25)
    @Order(9)
    void testForOnlyJava21ToJava25(){}


    @Test
    @EnabledForJreRange(min = JRE.JAVA_20)
    @Order(10)
    void testForMinJava20(){}

    @Test
    @EnabledForJreRange(max = JRE.JAVA_20)
    @Order(11)
    void testForMaxJava20(){}


    //-------------------------------------------
    @Test
    @EnabledIfEnvironmentVariable(named = "env-dev", matches = "dev")
    void testOnlyForDevEnvironment(){}

    @Test
    @EnabledIfSystemProperty(named = "sys-prop-1", matches = "ci-cd-deploy")
    void testOnlyForSystemProperty(){}



}
