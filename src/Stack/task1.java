package Stack;

import java.util.Stack;

import java.util.Stack;

public class task1 {
    public static void main(String[] args) {
        Stack<Double> stack = new Stack<>();

        stack.push(10.5);
        stack.push(5.2);
        stack.push(7.8);

        System.out.println("Stack: " + stack);

        stack.pop();

        System.out.println("Is empty: " + stack.isEmpty());

        stack.clear();
        System.out.println("After clear: " + stack);
    }
}