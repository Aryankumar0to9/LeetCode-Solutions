
import java.util.*;

class Solution {

    int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    void union(int[] parent, int a, int b) {
        int pa = find(parent, a);
        int pb = find(parent, b);

        if (pa != pb) {
            parent[pa] = pb;
        }
    }

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs) {

        int n = s.length();

        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Step 1: Connect indices
        for (List<Integer> pair : pairs) {
            union(parent, pair.get(0), pair.get(1));
        }

        // Step 2: Group characters by component
        Map<Integer, PriorityQueue<Character>> map =
            new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);

            map.putIfAbsent(root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        // Step 3: Build smallest string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);

            result.append(map.get(root).poll());
        }

        return result.toString();
    }
}
