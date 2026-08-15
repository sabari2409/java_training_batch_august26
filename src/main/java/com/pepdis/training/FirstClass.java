package com.pepdis.training;

public class FirstClass {

    int a; // global scope/variable - Variable declaration
    int b = 20; // variable initialization

    // empty constructor with no arguments
    FirstClass() {
        this.a = 94;
        System.out.println("Constructor called with value a = " + this.a);
    }

    // Parameterized constructor
    FirstClass(int arg1, int arg2) {
        this.a = arg1;
        this.b = arg2;
        System.out.println("Constructor called with value a = " + this.a + " & b = " + this.b);
    }

    public static void main(String[] args) {
        System.out.println("My first class");
//        int demo; --> local scope
        FirstClass class1 = new FirstClass(); // class1 - object - empty constructor
        System.out.println("After object creation Main function with value a = " + class1.a);

        // Parameterized constructor
        FirstClass class2 = new FirstClass(10, 11);
        System.out.println("After object creation using parameterized constructor Main function with value a = " + class2.a + " & b = " + class2.b);
    }
}

//class Demo {
//
//}
//
//class Demo1 {}
