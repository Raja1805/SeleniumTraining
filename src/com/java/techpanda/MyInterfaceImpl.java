package com.java.techpanda;

public class MyInterfaceImpl implements MyInterface {
    @Override
    public int additionTwoNumber(int num1, int num2) {
        return num1 + num2;
    }

    @Override
    public int addition(int num1, int num2, int num3) {
        return num1 + num2 + num3;
    }
}
