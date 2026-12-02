package com.example;

import java.util.HashMap;

public class LRUCache {

    private final int capacity;
    private final HashMap<Integer, Node> Map;
    private final DoublyLinkedList LL;

    public void printALlNodes(){
        LL.printNodes();
    }


    public LRUCache(int capacity){
        this.Map = new HashMap<>();
        this.capacity = capacity;
        this.LL = new DoublyLinkedList();


    }

    testing pushing on my new mac


    public void remove(int key){
        Node existing = Map.get(key);
        if(existing != null){
            LL.remove(existing);
            Map.remove(key);
        }
    }

    public void put(int key, int value){
        if (capacity <= 0){
            return;
        }


        Node existing = Map.get(key);
        if(existing != null){
            existing.value = value;
            LL.moveToFront(existing);
            return;
        }

        Node newNode = new Node(key, value, null, null);

        if(Map.size() >= capacity) {
            Node evicted = LL.removeLast();
            if (evicted != null) {
                Map.remove(evicted.key);
            }
        }
        LL.addFirst(newNode);
        Map.put(key, newNode);


    }

    public int get(int key){
        Node existing = Map.get(key);
        if(existing != null){
            LL.moveToFront(existing);
            return existing.value;
        }
        return -1;

    }


    public int size(){
        return Map.size();
    }

    public boolean containsKey(int key) {
        return Map.containsKey(key);
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(16);
        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(3, 30);
        cache.put(4, 40);
        cache.put(5, 50);
        cache.put(6, 60);
        cache.put(7, 70);
        cache.put(8, 80);
        cache.put(9, 90);
        cache.put(10, 100);
        cache.put(11, 110);
        cache.put(12, 120);
        cache.put(13, 130);
        cache.put(14, 140);
        cache.put(15, 150);
        cache.put(16, 160);
        cache.put(17, 170);
        cache.printALlNodes();



    }


    private static class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value, Node prev, Node next) {
            this.key = key;
            this.value = value;
            this.prev = prev;
            this.next = next;
        }

    }

    private static class DoublyLinkedList {
        Node head;
        Node tail;


        DoublyLinkedList() {

        }

        public void printNodes(){
            Node current = head;
            while (current != null){
                System.out.printf("Key: %d, Value: %d%n", current.key, current.value);
                current = current.next;
            }
            System.out.println();
        }

        public void printNodesReversed(){
            Node current = tail;
            while(current!= null){
                System.out.printf("Key: %d, Value: %d%n", current.key, current.value);
                current = current.prev;
            }
            System.out.println();
        }


        public void moveToFront(Node node){
            if(node == null || node == head){
                return;
            }
            remove(node);
            addFirst(node);

        }

        public void addFirst(Node node) {
            if (head == null) {
                head = node;
                tail = node;

                return;
            }
            node.next = head;
            head.prev = node;
            head = node;
        }

        public void addLast(Node node){
            node.prev = tail;
            node.next = null;
            if(tail != null){
                tail.next = node;
            }else{

                head = node;
            }
            tail = node;

        }

        public void remove(Node node) {
            if (head == null || node == null) {
                return;
            }
            if (node != head && node.prev == null && node.next == null){
                return;
            }


            if (node.prev == null) {
                head = node.next;
            } else {
                node.prev.next = node.next;

            }
            if (node.next == null) {
                tail = node.prev;
            } else {
                node.next.prev = node.prev;
            }
            node.prev = null;
            node.next = null;

        }

        public Node removeFirst(){
            if(head == null){
                return null;
            }
            Node oldHead = head;
            if(head == tail){
                head = null;
                tail = null;
            }
            else{

                head = head.next;
                head.prev = null;
                oldHead.next = null;
            }
            return oldHead;

        }


        public Node removeLast() {
            if(tail == null){
                return null;
            }
            Node last = tail;
            remove(last);
            return last;


        }


    }


}
