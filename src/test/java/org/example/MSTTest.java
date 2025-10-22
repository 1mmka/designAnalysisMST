package org.example;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class MSTTest {

    @Test
    public void testSmallGraphCostEqualityAndBasics() {
        Graph g = new Graph(1, List.of("A","B","C","D"),
                List.of(
                        new Edge("A","B",4),
                        new Edge("A","C",3),
                        new Edge("B","C",2),
                        new Edge("C","D",5)
                ));

        KruskalAlgorithm kr = new KruskalAlgorithm();
        PrimAlgorithm pr = new PrimAlgorithm();

        MSTResult rK = kr.findMST(g);
        MSTResult rP = pr.findMST(g);

        assertEquals(rK.totalCost, rP.totalCost, 1e-6);

        assertEquals(g.nodes.size() - 1, rK.mstEdges.size());
        assertEquals(g.nodes.size() - 1, rP.mstEdges.size());

        assertTrue(isAcyclicAndConnected(g.nodes, rK.mstEdges));
        assertTrue(isAcyclicAndConnected(g.nodes, rP.mstEdges));

        assertTrue(rK.executionTimeMs >= 0);
        assertTrue(rP.executionTimeMs >= 0);

        if (rK.operationCounts != null) {
            rK.operationCounts.values().forEach(v -> assertTrue(v >= 0));
        }
        if (rP.operationCounts != null) {
            rP.operationCounts.values().forEach(v -> assertTrue(v >= 0));
        }
    }

    @Test
    public void testDisconnectedGraphHandledGracefully() {
        Graph g = new Graph(2, List.of("A","B","C","D"),
                List.of(
                        new Edge("A","B",1),
                        new Edge("C","D",2)
                ));

        KruskalAlgorithm kr = new KruskalAlgorithm();
        PrimAlgorithm pr = new PrimAlgorithm();

        MSTResult rK = kr.findMST(g);
        MSTResult rP = pr.findMST(g);

        assertTrue(rK.mstEdges.size() < g.nodes.size() - 1 || !rK.valid);
        assertTrue(rP.mstEdges.size() < g.nodes.size() - 1 || !rP.valid);
    }

    @Test
    public void testReproducibility() {
        Graph g = new Graph(3, List.of("X","Y","Z","W"),
                List.of(
                        new Edge("X","Y",1),
                        new Edge("Y","Z",2),
                        new Edge("Z","W",3),
                        new Edge("W","X",4),
                        new Edge("X","Z",2.5)
                ));

        KruskalAlgorithm kr = new KruskalAlgorithm();
        MSTResult a = kr.findMST(g);
        MSTResult b = kr.findMST(g);

        assertEquals(a.totalCost, b.totalCost, 1e-9);
        assertEquals(a.mstEdges.size(), b.mstEdges.size());
    }

    private boolean isAcyclicAndConnected(List<String> nodes, List<Edge> edges) {
        Map<String, String> parent = new HashMap<>();
        for (String n : nodes) parent.put(n, n);

        for (Edge e : edges) {
            String a = find(parent, e.from);
            String b = find(parent, e.to);
            if (a.equals(b)) return false; // cycle
            parent.put(a, b);
        }

        String root = null;
        for (String n : nodes) {
            String r = find(parent, n);
            if (root == null) root = r;
            else if (!root.equals(r)) return false;
        }
        return true;
    }

    private String find(Map<String,String> parent, String x) {
        String p = parent.get(x);
        if (p == null) return x;
        if (!p.equals(x)) {
            String root = find(parent, p);
            parent.put(x, root);
            return root;
        }
        return p;
    }
}
