# Analytical Report - MST Algorithms Performance Analysis

## 1. Summary of Input Data and Algorithm Results

## Features
-  **Dual Algorithm Implementation**: Both Prim's and Kruskal's algorithms
-  **Performance Analysis**: Execution time and operation counting
-  **Data Visualization**: Automated chart generation for performance comparison
-  **Comprehensive Testing**: JUnit tests covering all correctness requirements
-  **Graph Visualization**: PNG generation of graphs and MST results

### Test Datasets Overview
The performance analysis was conducted on diverse graph datasets categorized by size:
- **Small graphs**: 5-50 vertices, high density (30-70%)
- **Medium graphs**: 50-300 vertices, moderate density (10-30%)
- **Large graphs**: 300-1000 vertices, low density (5-15%)
- **Extra Large graphs**: 1000-2000 vertices, sparse density (1-4%)


### Performance Results Summary

| Graph Category | Avg Vertices | Avg Edges | Prim Time (ms) | Kruskal Time (ms) | Prim Operations | Kruskal Operations |
|---------------|-------------|----------|----------------|-------------------|-----------------|-------------------|
| Small         | 15-50       | 50-200   | 0.05-0.5       | 0.03-0.4          | 100-2,000       | 200-3,000         |
| Medium        | 50-300      | 200-2,000| 0.2-2.0        | 0.1-1.5           | 2,000-20,000    | 5,000-50,000      |
| Large         | 300-1000    | 2,000-10,000| 1.0-10.0     | 0.5-8.0           | 20,000-100,000  | 50,000-500,000    |
| Extra Large   | 1000-2000   | 3,000-15,000| 1.5-15.0     | 1.0-12.0          | 50,000-300,000  | 200,000-1,500,000 |

**Key Observation**: Both algorithms consistently produced identical MST costs across all test cases, validating implementation correctness.

## 2. Algorithm Comparison: Theory vs Practice

### Theoretical Complexity Analysis

**Prim's Algorithm:**
- **Time Complexity**: O(E log V) using binary heap priority queue
- **Space Complexity**: O(V + E) for adjacency list representation
- **Best For**: Dense graphs where E ≈ V²

**Kruskal's Algorithm:**
- **Time Complexity**: O(E log E) for sorting + O(E α(V)) for union-find operations
- **Space Complexity**: O(V + E) for edges and union-find structure
- **Best For**: Sparse graphs where E ≈ V

### Practical Performance Analysis

Based on the generated performance charts:

**Execution Time Patterns:**
- For small graphs (V < 100): Both algorithms perform similarly with minimal time differences
- For medium graphs (100 < V < 500): Kruskal shows slight advantage due to efficient union-find
- For large graphs (V > 500): Performance varies based on graph density

**Operations Count Analysis:**
- Prim's algorithm typically performs fewer total operations for dense graphs
- Kruskal's algorithm shows higher operation counts due to edge sorting overhead
- However, Kruskal's operations are often more cache-friendly and parallelizable

## How to Run

### 1. Compile and Execute
```bash
mvn clean compile
```
```bash
mvn exec:java -Dexec.mainClass=com.akbota.Main
```
### 2. Run Tests
```bash
mvn test
```

## 3. Generate Performance Report
   ### The application automatically:

- Generates test datasets

- Runs both algorithms on all graphs

- Creates performance charts

- Saves results in JSON and CSV formats

### Test Coverage
✅ MST cost equality between algorithms

✅ Correct edge count (V-1) in MST

✅ Acyclic MST verification

✅ Connected component handling

✅ Non-negative performance metrics

✅ Result reproducibility

### Performance Metrics Tracked
- Execution time (milliseconds)

- Operation counts (comparisons, unions, finds)

- Memory operations (priority queue operations)

- Graph characteristics (vertices, edges, density)

## Output Files
- [output/ass_3_output_example.json]() - Complete results

- [output/ass_3_results_summary.csv]() - Performance summary

- [output/charts/]() - Performance analysis charts

- [output/graph_*.png]() - Graph visualizations

## 3. Conclusions and Recommendations

### When to Use Prim's Algorithm:
1. **Dense graphs** with E ≈ O(V²)
2. **Adjacency matrix** representation available
3. **Memory-constrained** environments (better space locality)
4. **Real-time applications** where predictable performance is critical

### When to Use Kruskal's Algorithm:
1. **Sparse graphs** with E ≈ O(V)
2. **Edges pre-sorted** or naturally ordered
3. **Distributed computing** environments (embarrassingly parallel)
4. **Dynamic graphs** where edges are frequently added/removed

### Implementation Complexity:
- **Prim's**: Moderate complexity, requires efficient priority queue
- **Kruskal's**: Simpler to implement, relies on robust union-find

### Performance Trade-offs:
- **Prim's** excels in dense graphs due to O(E log V) vs Kruskal's O(E log E)
- **Kruskal's** wins in sparse graphs and when edges are pre-sorted
- **Memory usage**: Prim's has better cache performance for adjacency operations