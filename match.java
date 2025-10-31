class Solution {
    public boolean isMatch(String s, String p) {
        int a=s.length();
        int b=p.length();

        boolean[][] dp = new boolean[a+1][b+1];
        dp[0][0]=true;
        for(int j=2;j<=b;j++){
            if(p.charAt(j-1)=='*'){
                dp[0][j]=dp[0][j-2];
            }
        }

        for(int i=1;i<=a;i++){
            for(int j=1;j<=b;j++){
                char sc=s.charAt(i-1);
                char pc=p.charAt(j-1);
                if(pc==sc||pc=='.'){
                    dp[i][j]=dp[i-1][j-1];
                }else if(pc=='*'){
                    dp[i][j]=dp[i][j-2];
                    char prev=p.charAt(j-2);
                    if(prev==sc||prev=='.'){
                        dp[i][j]=dp[i][j]||dp[i-1][j];
                    }
                }
            }
        }
        return dp[a][b];
    }
}
