package com.seha.junitlab;

import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


//@DisplayNameGeneration(DisplayNameGenerator.IndicativeSentences.class)
class DemoUtilsTest {

    DemoUtils demoUtils;


    @BeforeEach
    void setupBeforeEach(){

        //System.out.println("---- @BeforeEach is executed, before each test execution");
        demoUtils = new DemoUtils();
    }

    @Test
    @DisplayName("test: equals and not equals")
    void testEqualsAndNotEquals(){
        //System.out.println("running test:   testEqualsAndNotEquals");

        assertEquals(6, demoUtils.add(2,4), "2 + 4 must be equal 6");
        assertNotEquals(8, demoUtils.add(2,4), "2 + 4 must not be equal 8");
    }

    @Test
    @DisplayName("test: null and not null")
    void testNullAndNotNull(){

        //System.out.println("running test:   testNullAndNotNull");

        String str1 = null;
        String str2 = "str2";

        assertNull(demoUtils.checkNull(str1), "Object must be null");
        assertNotNull(demoUtils.checkNull(str2), "Object must be not null");
    }

    @Test
    @DisplayName("test: same and not same")
    void testSameAndNotSame(){

        String str1 = "academy";

        assertSame(demoUtils.getAcademy(), demoUtils.getAcademyDuplicate(), "references should refer to same object");
        assertNotSame(str1, demoUtils.getAcademy(), "references should not refer to same object");

    }

    @Test
    @DisplayName("test: true and false")
    void testTrueFalse(){

        int value1 = 10;
        int value2 = 9;

        assertTrue(demoUtils.isGreater(value1,value2), "should return true");

        //assertFalse(demoUtils.isGreater(value1,value2), "should return false");
        assertFalse(demoUtils.isGreater(value2,value1), "should return false");
    }

    @Test
    @DisplayName("test: array equals")
    void testArrayEquals(){

        String[] array1 = {"A","B","C"};

        assertArrayEquals(array1,
                demoUtils.getFirstThreeLettersOfAlphabet(),
                "arrays should be same");
    }

    @Test
    @DisplayName("test: iterable equals")
    void testIterableEquals(){

        List<String> collection1 = List.of("aca", "de", "my");

        assertIterableEquals(collection1,
                demoUtils.getAcademyInList(),
                "iterables should be same");
    }

    @Test
    @DisplayName("test: lines match")
    void testLinesMatch(){

        List<String> collection1 = List.of("aca", "de", "my");

        assertLinesMatch(collection1,
                demoUtils.getAcademyInList(),
                "lines should match");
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
