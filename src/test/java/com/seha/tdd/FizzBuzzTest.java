package com.seha.tdd;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.fail;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class FizzBuzzTest {

/*
    If number is divisible by 3, print Fizz
    If number is divisible by 5, print Buzz
    If number is divisible by 3 and 5, print FizzBuzz
    If number is NOT divisible by 3 or 5, then print the number
*/

    @Test
    @DisplayName("Divisible by three")
    @Order(1)
    void testForDivisibleByThree(){
        //fail("fail");

        String expected = "Fizz";

        assertEquals(expected, FizzBuzz.compute(3), "should return Fizz");
    }


    @Test
    @DisplayName("Divisible by five")
    @Order(2)
    void testForDivisibleByFive(){

        String expected = "Buzz";

        assertEquals(expected, FizzBuzz.compute(5), "should return Buzz");
    }


    @Test
    @DisplayName("Divisible by three and five")
    @Order(3)
    void testForDivisibleByThreeAndFive(){

        String expected = "FizzBuzz";

        assertEquals(expected, FizzBuzz.compute(15), "should return FizzBuzz");
    }

    @Test
    @DisplayName("Not Divisible by three or five")
    @Order(4)
    void testForNotDivisibleByThreeOrFive(){

        String expected = "1";

        assertEquals(expected, FizzBuzz.compute(1), "should return 1");
    }


    @ParameterizedTest(name = "value={0}, expected={1}")
    @CsvFileSource(resources = "/fizzbuzz-data-test.csv")
    @DisplayName("Testing with csv file")
    @Order(5)
    void testWithCSVFile(int value, String expected){

        assertEquals(expected, FizzBuzz.compute(value), "should return" + expected);
    }



}
