# Optimal Patrol Path Around Machines

This repository contains a Java solution for the "Optimal Patrol Path Around Machines" problem.

## Mathematical explanation


1. Transformation to points

- Each axis-aligned rectangle is represented by its four corner points. If the patrol path encloses all rectangles, it must enclose all corners. Therefore we can reduce the problem to finding the shortest simple closed polygon enclosing all rectangle corners.

1. Why convex hull is optimal

- The shortest simple closed polygon enclosing a set of points in the plane is the convex hull boundary of those points. Any non-convex indentation can be shortcut by a convex edge, reducing the perimeter while still enclosing all points. Since rectangles do not overlap in interior, and corners belong to rectangles, the convex hull of all rectangle corners is a valid patrol path and is optimal.

1. Algorithm: Andrew's Monotone Chain

- Collect all corner points (4 per rectangle). Sort points lexicographically (x then y). Sorting is required to process points from left to right and build lower and upper hulls incrementally.
- Use cross product (orientation) tests to determine whether the last turn is clockwise or counter-clockwise; while the last two edges and the candidate point make a non-left turn (i.e., cross <= 0), pop the last point from the hull. This ensures we keep only convex vertices.
- Time complexity: sorting O(M log M) where M = 4N, plus linear pass O(M) to build hull. Overall O(N log N).

1. Formulas

- Cross product / orientation of vectors OA and OB: (A.x - O.x)*(B.y - O.y) - (A.y - O.y)*(B.x - O.x).
- Euclidean distance between points A and B: sqrt((A.x - B.x)^2 + (A.y - B.y)^2).
- Perimeter: sum of distances between consecutive vertices along the convex hull, including closing edge from last to first.

## Running

Compile:

```pwsh
javac -d out src/Main.java
```

Run with input from a file:

```pwsh
java -cp out Main < sample_input.txt
```

To push to GitHub:

1. Create a new repository on GitHub.
2. Add the remote and push:

```pwsh
git remote add origin https://github.com/<youruser>/<repo>.git
git branch -M main
git push -u origin main
```

I can run the push for you if you provide a repository URL and a personal access token (or configure your local git credentials).
