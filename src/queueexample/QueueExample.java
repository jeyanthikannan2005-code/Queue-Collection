
package queueexample;

import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        System.out.println("Queue after adding elements: " + queue);
        System.out.println("Front element (Peek): " + queue.peek());
        int removed = queue.remove();
        System.out.println("Removed element: " + removed);
        System.out.println("Queue after removal: " + queue);
        if (queue.isEmpty()) {
            System.out.println("Queue is empty");
        } else {
            System.out.println("Queue is not empty");
        }
    }
    
}
