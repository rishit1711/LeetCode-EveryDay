class Solution {
    public int solve(int idx,int[] arr,int[] dp){


        if(idx>=arr.length) return 0;
        if(dp[idx]!=-1) return dp[idx];
        // two option
        int take=Integer.MIN_VALUE;
        if(idx<arr.length){
            take = arr[idx] + solve(idx+2,arr,dp);

        }
        
        int skip = solve(idx+1,arr,dp);

        return dp[idx]=Math.max(take,skip);

    }
    public int rob(int[] arr) {
        int[] dp = new int[arr.length];  // i idx se maximum kitna paise chori kr skta hu
        Arrays.fill(dp,-1);
        return solve(0,arr,dp);
        
    }
}