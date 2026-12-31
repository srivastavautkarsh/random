class Solution {
    public int countPrimes(int n) {
        int div=3,ans=0;
        if (n<=2) return 0;
        if (n<=3) return 1;
        if (n<=5) return 2;
        if (n<=7) return 3;
        if (n<=9) return 4;
        ans=4;
        for(int num=9;num<n;num+=2){
            int sqrt=(int)Math.sqrt(num);
            for(div=3;div<=sqrt;div+=2){
                if(num%div==0) break;
            }
            if(div==sqrt+2 || div==sqrt+1) ans++;
           // System.out.println(div+","+ans);
        }
        return ans;
    }
}