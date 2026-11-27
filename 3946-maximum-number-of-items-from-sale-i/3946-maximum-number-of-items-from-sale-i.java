class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] value = new int[n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(items[j][0] % items[i][0] == 0){
                    value[i]++;
                }
            }
        }
        List<Integer>[] groups = new ArrayList[budget + 1];
        for(int i = 0; i <= budget; i++){
            groups[i] = new ArrayList<>();
        }
        for(int i = 0; i < n; i++){
            int price = items[i][1];

            if(price <= budget){
                groups[price].add(value[i]);
            }
        }
        int NEG = -1_000_000;
        int[] dp = new int[budget + 1];

        Arrays.fill(dp, NEG);
        dp[0] = 0;

        int ans = 0;

        for(int p = budget; p >= 1; p--){
            if(groups[p].isEmpty()){
                continue;
            }

            int[] cur = new int[budget + 1];
            Arrays.fill(cur, NEG);

            for(int v : groups[p]){
                for(int c = budget; c >= p; c--){
                    
                    if(dp[c - p] != NEG){
                        cur[c] = Math.max(cur[c],
                                            dp[c - p] + v);
                    }

                    if(cur[c - p] != NEG){
                        cur[c] = Math.max(cur[c],
                                            cur[c - p] + v);
                    }
                }
            }
            for(int c = 0; c <= budget; c++){
                if(cur[c] != NEG){
                    int total = cur[c] + (budget - c) / p;
                    ans = Math.max(ans, total);
                }
            }
            for(int c = 0; c <= budget; c++){
                dp[c] = Math.max(dp[c], cur[c]);
            }
        }
        return ans;
    }
}