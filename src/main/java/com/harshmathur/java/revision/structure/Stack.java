package com.harshmathur.java.revision.structure;

import java.util.Arrays;

public class Stack {

    public static int []stack = new int[5];
    public static int top = -1;

    public static void display() {
        IO.println("Stack current state - " + Arrays.toString(stack) + " top: " + top);
    }

    public static void push(int value) throws Exception {
        if(stack.length-1 == top)
            throw new Exception("Stack Overflow for value: " + value);
        top += 1;
        stack[top] = value;
        IO.println("successfully pushed " + value);
    }

    public static int pop() throws Exception {
        if(-1 == top)
            throw new Exception("Stack Underflow Exception!!");
        int value = stack[top];
        stack[top] = 0;
        IO.println("successfully poped " + value);
        top -= 1;
        return value;
    }


    static void main() {
        display();

        try {
            push(1);
            push(2);
            push(3);
            display();
            push(4);
            push(5);

            display();

//            push(6); //Stack Overflow

            int value = pop();
            display();
            int val2 = pop();
            display();
            pop();
            pop();
            pop();
            display();

            pop();

        } catch (Exception e) {
            IO.println(e.getMessage());
        }


    }




}
