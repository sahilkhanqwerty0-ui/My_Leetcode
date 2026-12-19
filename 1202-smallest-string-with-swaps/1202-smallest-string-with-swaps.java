class Solution {
    int[] parent;

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];

        for (int i = 0; i < n; i++) parent[i] = i;

        for (List<Integer> p : pairs)
            parent[find(p.get(0))] = find(p.get(1));

        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++)
            map.computeIfAbsent(find(i), x -> new PriorityQueue<>()).offer(s.charAt(i));

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++)
            ans.append(map.get(find(i)).poll());

        return ans.toString();
    }
}