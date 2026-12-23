# Percolation

Fill the cells of a square grid at random, one at a time. At what density does a connected path first link the top to the bottom? This program estimates that critical density by simulation.

<img src="images/percolating-grid.png" width="380" alt="A 30 by 30 grid at the moment it percolates">

*A 30 × 30 grid at the moment it percolates. Blue cells are connected to the top or bottom edge, grey cells are filled but isolated, white cells are empty.*

## Result

| Grid | Simulations | Estimated critical density |
|---|---|---|
| 30 × 30 | 10,000 | 0.592 |

## How it works

The program contains three ways of detecting a path, from the simplest to the most refined:

1. **`isNaivePercolation`** explores the grid recursively from the last cell filled.
2. **`isFastPercolation`** keeps connected cells in groups with a union-find structure, then compares the last cell's group with those of the top and bottom rows.
3. **`isLogPercolation`** adds two virtual cells, one joined to the whole top row and one to the whole bottom row. Checking for a path becomes a single comparison:

```java
static boolean isLogPercolation () {
	return (UnionFind.find(length)==UnionFind.find(length+1));
}
```

`UnionFind.java` follows the same progression: a naive version, a version based on trees, and a version with union by height and path compression.

## Run it

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Percolation 1000
```

The argument is the number of simulations. The grid size is the `size` field in `Percolation.java`.
