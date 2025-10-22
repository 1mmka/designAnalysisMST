package org.example;

import java.util.List;

public class MSTExecutor {

    public static void main(String[] args) {
        String[] inputFiles = {
                "src/main/resources/input.json",
                "src/main/resources/small_graphs.json",
                "src/main/resources/medium_graphs.json",
                "src/main/resources/large_graphs.json"
        };

        String outputPath = "src/main/resources/output.json";

        System.out.println("Loading all graph datasets...");

        for (String inputPath : inputFiles) {
            System.out.println("\nProcessing dataset: " + inputPath);
            List<Graph> graphs = GraphLoader.loadGraphs(inputPath);

            if (graphs.isEmpty()) {
                System.out.println("No graphs found in " + inputPath);
                continue;
            }

            for (Graph graph : graphs) {
                System.out.println("\nProcessing graph ID: " + graph.id);

                KruskalAlgorithm kruskal = new KruskalAlgorithm();
                MSTResult kruskalResult = kruskal.findMST(graph);

                PrimAlgorithm prim = new PrimAlgorithm();
                MSTResult primResult = prim.findMST(graph);

                ResultSaver.saveResults(graph, kruskalResult, primResult, outputPath);

                System.out.println("Done for graph " + graph.id);
                System.out.println("Kruskal -> cost: " + kruskalResult.totalCost +
                        ", time: " + kruskalResult.executionTimeMs + " ms, ops: " + kruskalResult.operationsCount);
                System.out.println("Prim -> cost: " + primResult.totalCost +
                        ", time: " + primResult.executionTimeMs + " ms, ops: " + primResult.operationsCount);
            }
        }
        System.out.println("\nAll graphs from all datasets processed!");
        CsvSummaryWriter.generateSummary(outputPath, "src/main/resources/summary.csv");
    }
}
