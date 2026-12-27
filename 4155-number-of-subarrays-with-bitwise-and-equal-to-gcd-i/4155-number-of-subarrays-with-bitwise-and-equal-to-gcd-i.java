class Solution {
    public long countSubarrays(int[] nums) {
        int[] ands = new int[65];
        int[] gcds = new int[65];
        int[] cnts = new int[65];
        int size = 0;
        long ans = 0;

        for (int x : nums) {
            int newSize = 0;

            for (int i = 0; i < size; i++) {
                int na = ands[i] & x;
                int ng = gcd(gcds[i], x);
                int c = cnts[i];

                if (newSize > 0 && ands[newSize - 1] == na && gcds[newSize - 1] == ng) {
                    cnts[newSize - 1] += c;
                } else {
                    ands[newSize] = na;
                    gcds[newSize] = ng;
                    cnts[newSize] = c;
                    newSize++;
                }
            }

            if (newSize > 0 && ands[newSize - 1] == x && gcds[newSize - 1] == x) {
                cnts[newSize - 1]++;
            } else {
                ands[newSize] = x;
                gcds[newSize] = x;
                cnts[newSize] = 1;
                newSize++;
            }

            size = newSize;

            for (int i = 0; i < size; i++) {
                if (ands[i] == gcds[i]) {
                    ans += cnts[i];
                }
            }
        }

        return ans;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
