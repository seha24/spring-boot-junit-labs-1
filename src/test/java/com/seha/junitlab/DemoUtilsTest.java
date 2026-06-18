package com.seha.junitlab;

import org.junit.jupiter.api.Test;

//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotEquals;


import static org.junit.jupiter.api.Assertions.*;


class DemoUtilsTest {

    @Test
    void testEqualsAndNotEquals(){

        DemoUtils demoUtils = new DemoUtils();

        assertEquals(6, demoUtils.add(2,4), "2 + 4 must be equal 6");
        assertNotEquals(8, demoUtils.add(2,4), "2 + 4 must not be equal 8");
    }


    @Test
    void testNullAndNotNull(){

        DemoUtils demoUtils = new DemoUtils();

        String str1 = null;
        String str2 = "str2";

        assertNull(demoUtils.checkNull(str1), "Object must be null");
        assertNotNull(demoUtils.checkNull(str2), "Object must be not null");

    }


}
