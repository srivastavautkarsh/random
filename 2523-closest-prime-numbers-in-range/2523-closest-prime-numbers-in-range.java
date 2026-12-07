class Solution {
    public int[] closestPrimes(int left, int right) {
        int[] noAns={-1,-1};
        int[] ans=null;
        if(left>=right) return noAns;
        if(left<=2 && right>2) return new int[]{2,3};
        int min=Integer.MAX_VALUE,p1=-1,p2=-1;
        for(int i=((left&1)==1?left:left+1);i<right;i+=2){
            if(i%5==0) continue;
            if(isPrime(i)){
                p1=i;
                i+=2;
                while(i<=right){
                    if(i%5==0 || !isPrime(i)){
                        i+=2;
                    }
                    else{
                       // System.out.println(p2+"p2");
                        p2=i;
                        break;
                    }
                }
                if(i>right) return noAns;
                if(p2-p1==2) return new int[]{p1,p2};
                else{
                    if(min>p2-p1){
                        ans=new int[]{p1,p2};
                        min=p2-p1;
                    }
                }
                i=p1+2;
                p2=-1;
                p1=-1;
            }
        }
    return ans==null?noAns:ans;
    }
    private boolean isPrime(int n){
        int f=2;
        while(f*f<=n){
            if(n%f==0) return false;
            f++;
        }
        return true;
    }
}