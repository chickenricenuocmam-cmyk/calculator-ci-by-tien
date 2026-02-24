
package com.mycompany.unittestwawa;

import java.util.Arrays;


public class Calculator {
        
    public int add(int... number) {
        int sum = Arrays.stream(number).sum();
        return sum;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }
}
