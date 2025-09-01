package com.mycompany.queueadt;

// Use (Ctrl + Shift + B) to inspect the source code documentation
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.LinkedList;

public class QueueADT {

    public static void main(String[] args) {
        
        // ------------------------------------------------------------
        // Queue:   A linear data structure that processes things in order.
        //          Follows FIFO (First-In, First-Out) rule.
        //          An interface (Can't be instantiated).
        //
        // Two Common Implementations of Queue
        // 1.) LinkedList:      stores data linearly.
        // 2.) PriorityQueue:   stores data based on priority (ASC or DESC)
        // 
        //          Methods:
        //              .offer() =  add/enque.
        //              .poll()  =  remove/deque.
        //              .peek()  =  view the front.
        //              
        //          Additional methods:
        //              .size()     =  returns the total length.
        //              .isEmpty()  =  returns a boolean (true/false).
        //              .contains() =  returns a boolean (true/false).
        //
        //          Note:
        //              .add() & .remove() & .element()  method throws an exception (unrecommended).
        // ------------------------------------------------------------
        
        Queue<String> queue = new LinkedList<>();
        
        queue.offer("David");
        queue.offer("Sam");
        queue.offer("Eric");
        queue.offer("Allen");
        queue.offer("Hans");
        
        System.out.println("Queue peek: " + queue.peek());
        System.out.println("Queue: " + queue);
        
        /*
        queue.poll();
        
        System.out.println("\nUpdated queue: " + queue);
        */
        
        /*
        System.out.println("\nQueue size: " + queue.size());
        System.out.println("Queue isEmpty: " + queue.isEmpty());
        System.out.println("Queue contains: " + queue.contains("David"));
        */
        
        // What are the uses of Queue (Recap):
        // 1.) Print Queue (Print documents in order).
        // 2.) Keyboard Buffer (Characters appear in the order they're pressed).
        // 3.) Used in LinkedList, PriorityQueues, & Breadth-first search algorithm.
    }
}


/*
Queue<String> queue = new PriorityQueue<>();
Queue<String> queue = new PriorityQueue<>(Collections.reverseOrder());
*/