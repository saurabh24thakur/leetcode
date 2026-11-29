class Solution {
     public static int compute_tab(String s1,String s2,int[][] dp){
        for(int i=0;i<=s1.length();i++){
            for(int j=0;j<=s2.length();j++){
                if(i==0 || j==0){
                    dp[i][j]=0;
                    continue;

                }

                if (s1.charAt(i - 1) == s2.charAt(j - 1)){
                    dp[i][j]=1+dp[i-1][j-1];

                }else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }

        return dp[s1.length()][s2.length()];


    }
    
    
    public int longestCommonSubsequence(String s1, String s2) {
        int[][] dp=new int[s1.length()+1][s2.length()+1];
        for(int i=0;i<s1.length();i++){
            Arrays.fill(dp[i],-1);
        }

        // int ans_memo=compute_memo(s1, s2, s1.length()-1,s2.length()-1 1, dp);
        int ans_tab=compute_tab(s1, s2,  dp);
        return ans_tab;
    }
}