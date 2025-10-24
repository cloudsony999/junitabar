package com.example;

public class AddNum {
    public int sum(int a, int b) {
        return a + b;
    }
    public int factorial(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result = result * i;
        }
        return result;
    }

}
