package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class DatasetGenerator {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void main(String[] args) throws IOException {
        generateSmall("src/main/resources/small_graphs.json");
        generateMedium("src/main/resources/medium_graphs.json");
        generateLarge("src/main/resources/large_graphs.json");
        System.out.println("Datasets generated.");
    }

    private static void write(String path, Map<String, Object> wrapper) throws IOException {
        try (FileWriter w = new FileWriter(path)) {
            gson.toJson(wrapper, w);
        }
    }

    public static void generateSmall(String filePath) throws IOException {
        Map<String, Object> out = new LinkedHashMap<>();
        List<Map<String, Object>> graphs = new ArrayList<>();

        graphs.add(exampleGraph(1, List.of("A","B","C","D"), List.of(
                new Edge("A","B",4),
                new Edge("A","C",3),
                new Edge("B","C",2),
                new Edge("C","D",5)
        )));

        graphs.add(exampleGraph(2, List.of("W","X","Y","Z"), List.of(
                new Edge("W","X",1),
                new Edge("X","Y",2),
                new Edge("Y","Z",3),
                new Edge("Z","W",4),
                new Edge("W","Y",2.5)
        )));

        out.put("graphs", graphs);
        write(filePath, out);
    }

    public static void generateMedium(String filePath) throws IOException {
        Map<String, Object> out = new LinkedHashMap<>();
        List<Map<String, Object>> graphs = new ArrayList<>();
        graphs.add(generateRandomGraph(3, 12, 0.3));
        graphs.add(generateRandomGraph(4, 10, 0.5));
        out.put("graphs", graphs);
        write(filePath, out);
    }

    public static void generateLarge(String filePath) throws IOException {
        Map<String, Object> out = new LinkedHashMap<>();
        List<Map<String, Object>> graphs = new ArrayList<>();
        graphs.add(generateRandomGraph(5, 25, 0.15));
        graphs.add(generateRandomGraph(6, 30, 0.25));
        out.put("graphs", graphs);
        write(filePath, out);
    }

    private static Map<String, Object> exampleGraph(int id, List<String> nodes, List<Edge> edges) {
        Map<String, Object> g = new LinkedHashMap<>();
        g.put("id", id);
        g.put("nodes", nodes);
        List<Map<String,Object>> es = new ArrayList<>();
        for (Edge e : edges) {
            Map<String,Object> eo = new LinkedHashMap<>();
            eo.put("from", e.from);
            eo.put("to", e.to);
            eo.put("weight", e.weight);
            es.add(eo);
        }
        g.put("edges", es);
        return g;
    }

    private static Map<String, Object> generateRandomGraph(int id, int n, double density) {
        Random rnd = new Random(id * 31L + System.currentTimeMillis());
        List<String> nodes = new ArrayList<>();
        for (int i = 0; i < n; i++) nodes.add("N" + i);

        List<Map<String,Object>> edges = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                if (rnd.nextDouble() <= density) {
                    double w = Math.round((1 + rnd.nextDouble() * 20) * 100.0) / 100.0;
                    Map<String,Object> eo = new LinkedHashMap<>();
                    eo.put("from", "N" + i);
                    eo.put("to", "N" + j);
                    eo.put("weight", w);
                    edges.add(eo);
                }
            }
        }
        Map<String, Object> g = new LinkedHashMap<>();
        g.put("id", id);
        g.put("nodes", nodes);
        g.put("edges", edges);
        return g;
    }
}
