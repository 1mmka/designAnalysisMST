# Assignment 3: Optimization of a City Transportation Network (MST)

## Objective
The goal of this project is to optimize a city's transportation network by finding the **Minimum Spanning Tree (MST)** using **Prim’s** and **Kruskal’s** algorithms.  
The MST ensures that:
- All city districts (vertices) are connected.
- The total cost of construction (sum of edge weights) is minimal.

---

## Project Structure
![img.png](img.png)

---

## Implementation Overview

### **Graph Representation**
- **Vertices** represent city districts.
- **Edges** represent possible roads with weights equal to the construction cost.  

### **Algorithms Implemented**
1. **Prim’s Algorithm**
    - Builds MST by expanding from an arbitrary vertex using a priority queue.
2. **Kruskal’s Algorithm**
    - Sorts edges by weight and adds them one by one using a Disjoint Set (Union-Find).

### **Output Metrics**
For each algorithm:
- Total cost of MST
- Execution time (ms)
- Number of algorithmic operations (comparisons, unions, etc.)
- Number of vertices and edges in the original graph

---

## Datasets

### Input JSON files
| Dataset Type | File | Description |
|---------------|------|--------------|
| Small | `small_graphs.json` | 4–6 vertices – correctness testing |
| Medium | `medium_graphs.json` | 10–15 vertices – performance observation |
| Large | `large_graphs.json` | 20–30+ vertices – scalability testing |

Each file contains multiple graphs described as:
```json
{
  "graphs": [
    {
      "id": 1,
      "nodes": ["A", "B", "C", "D", "E"],
      "edges": [
        {"from": "A", "to": "B", "weight": 4},
        {"from": "A", "to": "C", "weight": 2},
        {"from": "B", "to": "C", "weight": 5},
        {"from": "B", "to": "D", "weight": 10},
        {"from": "C", "to": "D", "weight": 3},
        {"from": "C", "to": "E", "weight": 7},
        {"from": "D", "to": "E", "weight": 8}
      ]
    },
    {
      "id": 2,
      "nodes": ["X", "Y", "Z"],
      "edges": [
        {"from": "X", "to": "Y", "weight": 1},
        {"from": "Y", "to": "Z", "weight": 2},
        {"from": "X", "to": "Z", "weight": 3}
      ]
    }
  ]
}
```

## Execution and Results

### Running the Program
It will automatically:
* Load all input files (input.json, small_graphs.json, medium_graphs.json, large_graphs.json)
* Run both Prim and Kruskal algorithms for each graph
* Save results to output.json
* Generate a summary file summary.csv

| File          | Description                                                   |
| ------------- | ------------------------------------------------------------- |
| `output.json` | Detailed results for every graph (MST cost, time, operations) |
| `summary.csv` | Concise table comparing Prim and Kruskal for all datasets     |

![img_1.png](img_1.png)

Both algorithms produce identical MST costs, confirming correctness.
However, Prim’s Algorithm tends to outperform Kruskal’s on larger datasets due to its efficient use of a priority queue.

## Visualization (Plots)

Below are the visual comparisons between Prim’s and Kruskal’s algorithms:

### 1. Execution Time Comparison
![Execution Time Comparison](plots/execution_time_comparison.png)

### 2. Operation Count Comparison
![Operation Count Comparison](plots/operation_count_comparison.png)

### 3. MST Total Cost Comparison
![MST Cost Comparison](plots/mst_cost_comparison.png)


### Conclusion

Both Prim’s and Kruskal’s algorithms successfully produced identical minimum spanning tree costs, confirming their correctness.
However, the performance comparison shows that Prim’s algorithm generally performs faster and requires fewer operations as the graph size increases, while Kruskal’s algorithm becomes less efficient on larger or denser graphs.
Overall, Prim’s algorithm is more suitable for dense graphs, whereas Kruskal’s can be advantageous for sparse ones.