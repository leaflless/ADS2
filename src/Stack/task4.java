package Stack;

import java.util.*;

public class task4 {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        queue.add(1);
        queue.add(2);
        queue.add(3);
        queue.add(4);
        queue.add(5);

        Queue<Integer> result = new LinkedList<>();

        while (!queue.isEmpty()) {
            int num = queue.poll();

            if (num % 2 != 0) {
                result.add(num);
            }
        }

        System.out.println("Filtered queue: " + result);
    }
}