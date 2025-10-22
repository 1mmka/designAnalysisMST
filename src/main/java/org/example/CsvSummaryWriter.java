package org.example;

import com.google.gson.*;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class CsvSummaryWriter {

    public static void generateSummary(String jsonPath, String csvPath) {
        try {
            String json = Files.readString(Path.of(jsonPath));
            JsonObject obj = JsonParser.parseString(json).getAsJsonObject();
            JsonArray results = obj.getAsJsonArray("results");

            try (FileWriter writer = new FileWriter(csvPath)) {
                writer.write("Graph ID,Vertices,Edges,Prim Cost,Kruskal Cost,Prim Time (ms),Kruskal Time (ms),Prim Ops,Kruskal Ops\n");

                for (JsonElement e : results) {
                    JsonObject g = e.getAsJsonObject();
                    int id = g.get("graph_id").getAsInt();
                    int vertices = g.getAsJsonObject("input_stats").get("vertices").getAsInt();
                    int edges = g.getAsJsonObject("input_stats").get("edges").getAsInt();

                    JsonObject prim = g.getAsJsonObject("prim");
                    JsonObject kruskal = g.getAsJsonObject("kruskal");

                    double primCost = prim.get("total_cost").getAsDouble();
                    double kruskalCost = kruskal.get("total_cost").getAsDouble();

                    double primTime = prim.get("execution_time_ms").getAsDouble();
                    double kruskalTime = kruskal.get("execution_time_ms").getAsDouble();

                    long primOps = prim.get("operations_count").getAsLong();
                    long kruskalOps = kruskal.get("operations_count").getAsLong();

                    writer.write(String.format(Locale.US,
                            "%d,%d,%d,%.2f,%.2f,%.4f,%.4f,%d,%d\n",
                            id, vertices, edges,
                            primCost, kruskalCost,
                            primTime, kruskalTime,
                            primOps, kruskalOps));
                }
            }

            System.out.println("Summary table saved to " + csvPath);
        } catch (IOException ex) {
            System.out.println("Error generating CSV summary: " + ex.getMessage());
        }
    }
}
