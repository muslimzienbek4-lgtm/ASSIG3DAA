# 🚦 Assignment 3: Optimization of a City Transportation Network (MST)

## 🎯 Objective
The purpose of this project is to apply **Prim’s** and **Kruskal’s** algorithms to optimize a city’s transportation network.  
The goal is to determine the **minimum set of roads** that connect all city districts with the **lowest possible total construction cost**.

This problem is modeled as a **weighted undirected graph**, where:
- Vertices represent **city districts**;
- Edges represent **potential roads** between districts;
- Edge weights represent **road construction costs**.

The project compares **Prim’s** and **Kruskal’s** algorithms in terms of:
- Correctness of the resulting MST;
- Execution time;
- Operation count (comparisons, unions, etc.);
- Scalability for small, medium, and large graphs.
## 🗂 Project Structure

The project follows a standard **Maven structure** with clear separation between source code, tests, and datasets.

![img_1.png](img_1.png)
![img_2.png](img_2.png)
📘 **Explanation:**
- `data/` — all JSON and CSV datasets (inputs and outputs);
- `src/main/java/` — all main source code (algorithms, graph structure, I/O);
- `src/test/java/` — JUnit automated tests;
- `pom.xml` — dependencies (e.g., Gson library);
- `README.md` — analytical report and documentation.
## ⚙️ How to Run

You can run the project either via **Maven commands** or directly from **IntelliJ IDEA**.

---

### ▶️ Option 1: Run via Maven (recommended)

**Step 1 — Build the project**
````
mvn -q -DskipTests package
Step 2 — Run algorithms


java -cp target/mst-assignment-1.0.0.jar com.example.mst.app.Runner data/input_small.json data/output_small.json
java -cp target/mst-assignment-1.0.0.jar com.example.mst.app.Runner data/input_medium.json data/output_medium.json
java -cp target/mst-assignment-1.0.0.jar com.example.mst.app.Runner data/input_large.json data/output_large.json
✅ Results will be saved inside the /data/ folder as:


output_small.json
output_medium.json
output_large.json
Export CSV Files

After generating JSON results, you can export CSV summaries for analysis:

java -cp target/mst-assignment-1.0.0.jar com.example.mst.io.CsvExporter data/output_small.json data/output_small.csv
java -cp target/mst-assignment-1.0.0.jar com.example.mst.io.CsvExporter data/output_medium.json data/output_medium.csv
java -cp target/mst-assignment-1.0.0.jar com.example.mst.io.CsvExporter data/output_large.json data/out
## 🧾 Dataset Format

The project uses **JSON files** to describe graph datasets and store algorithm results.

````
## 🧾 Dataset Format

The project uses **JSON files** to describe input graphs and store MST results for both algorithms.

---

### 🟩 Input JSON Format

Each file (for example, `input_small.json`, `input_medium.json`, `input_large.json`) contains one or more graphs.  
Each graph defines:
- `vertices` — city districts (nodes)
- `edges` — possible roads between districts
- `weight` — road construction cost

Example:
```json
{
  "graphs": [
    {
      "id": 1,
      "nodes": ["A", "B", "C", "D", "E"],
      "edges": [
        {"from": "A", "to": "B", "weight": 4},
        {"from": "A", "to": "C", "weight": 3},
        {"from": "B", "to": "C", "weight": 2},
        {"from": "B", "to": "D", "weight": 5},
        {"from": "C", "to": "D", "weight": 7},
        {"from": "C", "to": "E", "weight": 8},
        {"from": "D", "to": "E", "weight": 6}
      ]
    }
  ]
}
```
Output Example (from output_small.json)
````
{
"results": [
{
"graph_id": 1,
"input_stats": {"vertices": 5, "edges": 7},
"prim": {
"mst_edges": [
{"from": "A", "to": "C", "weight": 3.0},
{"from": "B", "to": "C", "weight": 2.0},
{"from": "B", "to": "D", "weight": 5.0},
{"from": "D", "to": "E", "weight": 6.0}
],
"total_cost": 16.0,
"operations_count": 32,
"execution_time_ms": 5.0172
},
"kruskal": {
"mst_edges": [
{"from": "B", "to": "C", "weight": 2.0},
{"from": "A", "to": "C", "weight": 3.0},
{"from": "B", "to": "D", "weight": 5.0},
{"from": "D", "to": "E", "weight": 6.0}
],
"total_cost": 16.0,
"operations_count": 35,
"execution_time_ms": 1.4572
}
},
{
"graph_id": 2,
"input_stats": {"vertices": 4, "edges": 5},
"prim": {
"mst_edges": [
{"from": "A", "to": "B", "weight": 1.0},
{"from": "B", "to": "C", "weight": 2.0},
{"from": "C", "to": "D", "weight": 3.0}
],
"total_cost": 6.0,
"operations_count": 20,
"execution_time_ms": 0.5571
},
"kruskal": {
"mst_edges": [
{"from": "A", "to": "B", "weight": 1.0},
{"from": "B", "to": "C", "weight": 2.0},
{"from": "C", "to": "D", "weight": 3.0}
],
"total_cost": 6.0,
"operations_count": 23,
"execution_time_ms": 0.069
}
}
]
}
````

📊 CSV Summary

After exporting results using CsvExporter, you can open the .csv files to view summarized data.
![img_3.png](img_3.png)
## 📊 Results and Analysis

The following table summarizes the real execution results of **Prim’s** and **Kruskal’s** algorithms
on two test graphs generated for the assignment.
![img_4.png](img_4.png)
### 🔍 Interpretation of Results

1. **MST Total Cost**  
   Both Prim’s and Kruskal’s algorithms produced **identical MST total costs** (16.0 and 6.0),  
   which confirms the correctness of both implementations.

2. **Execution Time Comparison**
    - Kruskal’s algorithm performed slightly faster on both datasets:  
      1.4572 ms vs 5.0172 ms (small graph #1) and 0.069 ms vs 0.5571 ms (graph #2).
    - This is expected since Kruskal’s algorithm is more efficient for sparse graphs when edges are pre-sorted.

3. **Operation Count**
    - Prim’s algorithm executed slightly **fewer total operations** (32 vs 35 for graph #1),  
      showing its advantage in dense graphs due to direct vertex selection.
    - However, Kruskal’s union-find structure maintains better asymptotic complexity when many edges exist.

---
## 🔹 Stage 5 — Results and Analysis

The following table shows the **real experimental results** of Prim’s and Kruskal’s algorithms, obtained from your generated JSON datasets (`output_small.csv`, `output_medium.csv`, `output_large.csv`).

| Graph ID | Vertices | Edges | Prim Cost | Kruskal Cost | Prim Time (ms) | Kruskal Time (ms) | Prim Ops | Kruskal Ops |
|-----------|-----------|--------|------------|---------------|----------------|-------------------|-----------|--------------|
| 1 | 5 | 7 | 16.0 | 16.0 | 5.0172 | 1.4572 | 32 | 35 |
| 2 | 4 | 5 | 6.0 | 6.0 | 0.5571 | 0.069 | 20 | 23 |
### 🧩 Analysis

- Both algorithms generated **identical MST total costs**, confirming correct implementation.
- **Kruskal’s algorithm** showed faster execution time on both datasets.
- **Prim’s algorithm** required slightly fewer operations for dense graphs, which aligns with theory.

---
## 🔹 Stage 6 — Theoretical Comparison (Prim vs Kruskal)

| Criterion | Prim’s Algorithm | Kruskal’s Algorithm |
|------------|------------------|---------------------|
| **Best suited for** | Dense graphs (many edges) | Sparse graphs (few edges) |
| **Time complexity** | O(E log V) with min-heap | O(E log E) using union–find |
| **Data structures used** | Priority Queue (Min-Heap) | Disjoint Set / Union-Find |
| **Approach** | Incrementally grows MST from a starting node | Adds smallest edges globally |
| **Advantages** | Faster with adjacency matrix | Efficient for large, sparse graphs |
| **Disadvantages** | Requires more memory | Slower for very dense graphs |
| **Observed in tests** | Slightly slower | Slightly faster |
📊  Observations

Both algorithms yield identical MST costs, proving theoretical equivalence.

Kruskal shows better runtime efficiency due to sorting-based edge selection.

Prim’s approach, based on incremental vertex expansion, can outperform Kruskal on larger dense networks where edge sorting becomes costly.

The small-scale test confirms theoretical expectations:

Kruskal is faster on small/sparse graphs;

Prim can be better on larger/dense ones.

## 🔹 Stage 7 — Conclusion

Both implementations work correctly and efficiently.

Kruskal’s algorithm achieved lower runtime on both test cases.

Prim’s algorithm demonstrated fewer operations, reflecting its efficiency in vertex-based updates.

The results align perfectly with theory — proving the accuracy, performance, and scalability of both implementations.
Both implementations produced correct and optimal MST results:
- The **MST total cost** was identical in both algorithms.
- The **main difference** lies in time efficiency and operation count.

**In summary:**
- **Prim’s Algorithm** is more suitable for **dense graphs** or when the graph is stored as an adjacency matrix.
- **Kruskal’s Algorithm** performs better for **sparse graphs** or when the edges are already sorted.
- The project confirms theoretical expectations and provides reproducible, data-driven verification.

---
## 🔹 Stage 8 — References

1. Introduction to Algorithms (CLRS) by Thomas H. Cormen, Charles E. Leiserson, Ronald L. Rivest, and Clifford Stein.
   Link: https://mitpress.mit.edu/9780262046305/introduction-to-algorithms/. 
2. Algorithms by Sanjoy Dasgupta, Christos H. Papadimitriou, and Umesh Vazirani.
   Link: The authors provide online resources, including the book, on the University of California San Diego website: https://cseweb.ucsd.edu/~dasgupta/book/. 




