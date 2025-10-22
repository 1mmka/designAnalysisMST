package org.example;

import java.util.*;

public class PrimAlgorithm {

    public MSTResult findMST(Graph graph) {
        long startTime = System.nanoTime();

        long pqAdds = 0;
        long pqPolls = 0;
        long comparisons = 0;
        long visits = 0;

        if (graph.nodes.isEmpty()) {
            Map<String, Long> opMapEmpty = new LinkedHashMap<>();
            opMapEmpty.put("pq_adds", pqAdds);
            opMapEmpty.put("pq_polls", pqPolls);
            opMapEmpty.put("comparisons", comparisons);
            opMapEmpty.put("visits", visits);
            return new MSTResult(Collections.emptyList(), 0, 0, 0, opMapEmpty, false);
        }

        Set<String> visited = new HashSet<>();
        List<Edge> mstEdges = new ArrayList<>();
        double totalCost = 0.0;

        PriorityQueue<Edge> pq = new PriorityQueue<>();

        String startNode = graph.nodes.iterator().next();
        visited.add(startNode);
        visits++;

        for (Edge e : graph.edges) {
            if (e.from.equals(startNode) || e.to.equals(startNode)) {
                pq.add(e);
                pqAdds++;
            }
        }

        while (!pq.isEmpty() && mstEdges.size() < graph.nodes.size() - 1) {
            Edge edge = pq.poll();
            pqPolls++;

            String nextNode = visited.contains(edge.from) ? edge.to : edge.from;
            comparisons++;

            if (visited.contains(nextNode)) continue;

            visited.add(nextNode);
            visits++;
            mstEdges.add(edge);
            totalCost += edge.weight;

            for (Edge e : graph.edges) {
                if ((e.from.equals(nextNode) && !visited.contains(e.to)) ||
                        (e.to.equals(nextNode) && !visited.contains(e.from))) {
                    pq.add(e);
                    pqAdds++;
                }
            }
        }

        long endTime = System.nanoTime();
        double executionTimeMs = (endTime - startTime) / 1_000_000.0;

        long operationsCount = pqAdds + pqPolls + comparisons + visits;

        Map<String, Long> opMap = new LinkedHashMap<>();
        opMap.put("pq_adds", pqAdds);
        opMap.put("pq_polls", pqPolls);
        opMap.put("comparisons", comparisons);
        opMap.put("visits", visits);

        boolean valid = (mstEdges.size() == Math.max(0, graph.nodes.size() - 1));

        return new MSTResult(mstEdges, totalCost, operationsCount, executionTimeMs, opMap, valid);
    }
}
