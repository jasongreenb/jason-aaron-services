package com.example.Phase2.Streaming;


import java.util.ArrayList;
import java.util.List;

public class StreamingExample {


    public static void main(String[] args) {
        List<String> names = List.of("alice", "bob", "andy");
        List<String> filtered = new ArrayList<>();
        for(int i = 0; i < names.size(); i++) {
            if(names.get(i).charAt(0) == 'a') {
                filtered.add(names.get(i));
            }
        }

        for(String variable: filtered) {
            System.out.println(variable);
        }

        filtered.forEach(variable -> System.out.println(variable));
    }

}
