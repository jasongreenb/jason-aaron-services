package com.example;

import java.util.HashMap;

public class LRUCache2 {

    private final int capacity;
    private final HashMap<Integer, Node> Map;
    private final DoublyLinkedList DLL;



    public LRUCache2(int capacity){
        this.Map = new HashMap<>();
        this.capacity = capacity;
        this.DLL = new DoublyLinkedList();

    }

    public void printALlNodes(){
        DLL.printNodes();
    }

    public void remove(int key){
        Node existing = Map.get(key);
        if(existing != null){
            Map.remove(key);
            DLL.remove(existing);
        }

    }




    public void put(int key, int value){
        if(capacity <= 0){
            return;
        }
        Node existing = Map.get(key);
        if(existing != null){
            existing.value = value;
            DLL.moveToFront(existing);
            return;
        }

        Node newNode = new Node(key, value, null, null);
        if(Map.size() >= capacity) {
            Node evicted = DLL.removeLast();
            if (evicted != null) {
                Map.remove(evicted.key);
            }
        }
        DLL.addFirst(newNode);
        Map.put(key, newNode);

    }

    public int get(int key){
        Node existing = Map.get(key);
        if(existing != null){
            DLL.moveToFront(existing);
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
        LRUCache2 cache = new LRUCache2(1);
        cache.put(3,30);
        cache.printALlNodes();
        cache.put(2,20);
        cache.get(3);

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
