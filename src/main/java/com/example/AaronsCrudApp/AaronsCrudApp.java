package com.example.AaronsCrudApp;
import java.io.BufferedReader;
import java.io.File;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.io.IOError;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.DriverManager;
import java.sql.Connection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//jdbc:postgresql://[host]:[port]/[database]

public class AaronsCrudApp {
    private final String url = "jdbc:postgresql://localhost:5432/myapp_db";
    // url : host , port

    // password

    // user

    // Connection dbConnection = DriverManager.getConnection();


    public static void main(String[] args) throws IOException {
;

        Map<String,String> dotenv = new HashMap<>();

        for(String line: Files.readAllLines(Path.of("src/main/java/com/example/AaronsCrudApp/.env"))) {
            if (line.isEmpty() || line.startsWith("#")) continue;

            String trimmed = line.trim();

            String[] parts = trimmed.split("=",2);

            if(parts.length != 2) {
                continue;
            }

            dotenv.put(parts[0].trim(), parts[1].trim());



        }
        String username = dotenv.get("POSTGRES_USER");
        String password = dotenv.get("POSTGRES_PASSWORD");

        System.out.println(username + " " + password);

    }



}







 // READING FILES




    //      way #1, read the whole file into a string
    //        try {
//
//            Map<String,String> env = System.getenv();
//            // env is a set of key,value pairs passed to the program by the computer and if we run it with any args
//       //     env.values().stream().forEach(e -> System.out.println("e -> " + e + env.get(e)));
//            Path path = Path.of("src/main/java/com/example/AaronsCrudApp/aaron.txt");
//            String content = Files.readString(path);
//            System.out.println(content);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }



//
//way 2, buffered reader can read line by line
//public static void main(String[] args) {
//    //
//    try  {
//        BufferedReader reader = Files.newBufferedReader(Path.of("src/main/java/com/example/AaronsCrudApp/aaron.txt"));
////            String line1 = reader.readLine();
////            String line2 = reader.readLine();
////
////            System.out.println(line1 + "\n" + line2);
//        String line;
//        while((line = reader.readLine()) != null) {
//            System.out.println(line);
//        }
//        // now you see why we need a while loop to read the whole document
//    } catch (IOException e) {
//        throw new RuntimeException(e);
//    }
//
//}



// way # 3, readAllLines
//List<String> contents  = Files.readAllLines(Path.of("src/main/java/com/example/AaronsCrudApp/aaron.txt"));
//
//        for(String line: contents) {
//        System.out.println(line);
//        }
//
//


