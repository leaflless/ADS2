package Stack;

import java.util.*;

import java.util.*;

public class task2 {
    public static void main(String[] args) {
        Stack<Double> stack = new Stack<>();
        stack.push(10.0);
        stack.push(20.0);
        stack.push(5.0);
        stack.push(15.0);

        double sum = 0;

        for (double num : stack) {
            sum += num;
        }

        double avg = sum / stack.size();

        Stack<Double> result = new Stack<>();

        for (double num : stack) {
            if (num >= avg) {
                result.push(num);
            }
        }

        System.out.println("Average: " + avg);
        System.out.println("Filtered stack: " + result);
    }
}