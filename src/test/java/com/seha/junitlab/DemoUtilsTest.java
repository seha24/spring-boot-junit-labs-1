package com.seha.junitlab;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


@DisplayNameGeneration(DisplayNameGenerator.IndicativeSentences.class)
class DemoUtilsTest {

    DemoUtils demoUtils;


    @BeforeEach
    void setupBeforeEach(){

        //System.out.println("---- @BeforeEach is executed, before each test execution");
        demoUtils = new DemoUtils();
    }

    @Test
    //@DisplayName("test: equals and not equals")
    void testEqualsAndNotEquals(){
        //System.out.println("running test:   testEqualsAndNotEquals");

        assertEquals(6, demoUtils.add(2,4), "2 + 4 must be equal 6");
        assertNotEquals(8, demoUtils.add(2,4), "2 + 4 must not be equal 8");
    }


    @Test
    //@DisplayName("test: null and not null")
    void testNullAndNotNull(){

        //System.out.println("running test:   testNullAndNotNull");

        String str1 = null;
        String str2 = "str2";

        assertNull(demoUtils.checkNull(str1), "Object must be null");
        assertNotNull(demoUtils.checkNull(str2), "Object must be not null");

    }


/*


    @AfterEach
    void tearDownAfterEach(){
        System.out.println("---- @AfterEach is executed, after each test execution");
    }


    @BeforeAll
    static void setupBeforeAll(){
        System.out.println("-------- @BeforeAll is executed, before all tests execution");
    }


    @AfterAll
    static void tearDownAfterAll(){
        System.out.println("-------- @AfterAll is executed, after all tests execution");
    }

 */


}
