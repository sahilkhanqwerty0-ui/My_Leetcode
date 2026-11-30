class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length, max = n;
        int[] freq = new int[max + 1], gain = new int[max + 1];

        for (int[] x : items) freq[x[0]]++;

        for (int i = 1; i <= max; i++)
            for (int j = i; j <= max; j += i)
                gain[i] += freq[j];

        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        int min = items[0][1], ans = 0;

        for (int[] x : items) {
            int f = x[0], p = x[1];
            if (p >= 2 * min) break;

            int take = Math.min(gain[f] - 1, budget / p);
            budget -= take * p;
            ans += 2 * take;
        }

        return ans + budget / min;
    }
}