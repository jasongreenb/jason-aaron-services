package com.example.JSON;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



//writerWithDefaultPrettyPrinter()	ObjectWriter	Produce indented JSON using its writeValueAsString method.
//readTree(InputStream / File)	JsonNode	Parse JSON from a stream or file.

public class JSONExample {

    public static void main(String[] args) throws JsonProcessingException {

        ObjectMapper mapper = new ObjectMapper();

        String json =
        """
                {
                    "name": "Aaron",
                    "occupation": {
                        "title": "coder",
                        "fullTime": "true"
                    },
                    "friends": ["andrew", "ethan"],
                    "bitches": 0
                }
                
        """;



        // ObjectNode -> JsonNode
        JsonNode root = mapper.readTree(json);
        String name = root.get("name").asText();
        String bitches = root.get("bitches").asText();
        String occupationTitle = root.path("occupation").get("title").asText();
        String firstFriend = root.path("friends").get(0).asText();

        Map<String,String> occupation = mapper.convertValue(
                root.path("occupation"),
                mapper.getTypeFactory().constructMapType(HashMap.class, String.class, String.class)
        );

        root.required("boobs").requireNonNull();


        List<String> friends = mapper.convertValue(
                root.path("friends"),
                mapper.getTypeFactory().constructCollectionType(List.class, String.class)
        );

        JsonNode a = mapper.readTree("{\"x\":1,\"y\":[2,3]}");
        JsonNode b = mapper.readTree("{\"y\":[2,3],\"x\":1}");
        a.equals(b); // true — key order is irrelevant



        mapper.readTree("[1,2]").equals(mapper.readTree("[2,1]")); // false
        mapper.readTree("1").equals(mapper.readTree("1.0"));      // false
        mapper.readTree("{}").equals(mapper.readTree("{\"x\":null}")); // false


        ObjectNode original = mapper.createObjectNode();
        original.putObject("settings").put("enabled", true);
        ObjectNode copy = original.deepCopy();




        System.out.println(occupationTitle);
    }
}

























// give your best attempt to learn what this does


// ask chatgpt
// make me a mini excersize teaching how to implement this
// i only know to read json from string and access values and just learned how to convert it to a specific type
// i dont know aboiut http
// i dont know about servers
// you need to really dumb down the whole process and abstract away anythign that is too hard with detailed guides on how to complete that step
// we should learn how to hit an endpoint with postman, how to get a response from it, how to change the response running a local server in intellij
// then i should learn how to take the bodies and turn it into json then use it in memory




//import org.springframework.web.bind.annotation.*;
//        import org.springframework.http.MediaType;
//
//@RestController
//class JsonController {
//    @PostMapping(value = "/compare",
//            consumes = MediaType.APPLICATION_JSON_VALUE,
//            produces = MediaType.APPLICATION_JSON_VALUE)
//    public Map<String, Boolean> compare(@RequestBody JsonNode body) {
//        JsonNode before = body.required("before");
//        JsonNode after = body.required("after");
//        return Map.of("equal", before.equals(after));
//    }
//}