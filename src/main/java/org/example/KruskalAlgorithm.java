package org.example;

import java.util.*;

public class KruskalAlgorithm {

    public MSTResult findMST(Graph graph) {
        long startTime = System.nanoTime();

        long comparisons = 0;
        long finds = 0;
        long unions = 0;
        long pqAddsOrSortOps = 0;

        List<Edge> sortedEdges = new ArrayList<>(graph.edges);
        Collections.sort(sortedEdges);
        pqAddsOrSortOps += sortedEdges.size();

        UnionFind uf = new UnionFind();
        uf.makeSet(graph.nodes);
        finds += graph.nodes.size();

        List<Edge> mstEdges = new ArrayList<>();
        double totalCost = 0.0;

        for (Edge edge : sortedEdges) {
            String root1 = uf.find(edge.from);
            finds++;
            String root2 = uf.find(edge.to);
            finds++;
            comparisons++;

            if (!root1.equals(root2)) {
                uf.union(root1, root2);
                unions++;
                mstEdges.add(edge);
                totalCost += edge.weight;
            }

            if (mstEdges.size() == graph.nodes.size() - 1) break;
        }

        long endTime = System.nanoTime();
        double executionTimeMs = (endTime - startTime) / 1_000_000.0;

        long operationsCount = comparisons + finds + unions + pqAddsOrSortOps;

        Map<String, Long> opMap = new LinkedHashMap<>();
        opMap.put("comparisons", comparisons);
        opMap.put("finds", finds);
        opMap.put("unions", unions);
        opMap.put("sort_ops", pqAddsOrSortOps);

        boolean valid = (mstEdges.size() == Math.max(0, graph.nodes.size() - 1));

        return new MSTResult(mstEdges, totalCost, operationsCount, executionTimeMs, opMap, valid);
    }

    private static class UnionFind {
        private Map<String, String> parent = new HashMap<>();

        void makeSet(Collection<String> nodes) {
            for (String node : nodes) {
                parent.put(node, node);
            }
        }

        String find(String node) {
            String p = parent.get(node);
            if (p == null) return null;
            if (!p.equals(node)) {
                String root = find(p);
                parent.put(node, root);
                return root;
            }
            return node;
        }

        void union(String node1, String node2) {
            String root1 = find(node1);
            String root2 = find(node2);
            if (root1 == null || root2 == null) return;
            if (!root1.equals(root2)) {
                parent.put(root1, root2);
            }
        }
    }
}
