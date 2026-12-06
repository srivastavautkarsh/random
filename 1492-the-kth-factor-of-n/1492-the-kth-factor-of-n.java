class Solution {
    public int kthFactor(int n, int k) {
        if(k==1) return 1;
        int ul = (int)Math.sqrt(n);//upperLimit
        int[] factors=new int[2*ul];
        int lfi=0,hfi=2*ul-1,ktmp=k;
        for(int i=1;i<ul;i++){
            if(n%i==0){
               // System.out.println("before n%i"+Arrays.toString(factors));
                factors[lfi++]=i;
                factors[hfi--]=n/i;
                if(--ktmp==0) return i;

               // System.out.println("ftr n%i"+Arrays.toString(factors));
                
            }
        }
        //System.out.println(lfi+","+hfi+","+Arrays.toString(factors));
        if(ul*ul==n){
            factors[lfi++]=ul;
          //  System.out.println("ul*ul, "+Arrays.toString(factors));
        }
        else if (n%ul==0){
            factors[lfi++]=ul;
            factors[hfi--]=n/ul;
            //System.out.println("n%ul, "+Arrays.toString(factors));
        }
        if(k<=lfi){
            return factors[k-1];
        }
        else if (k<=lfi+(2*ul-hfi-1)){
            k-=lfi;
            return factors[hfi+k];
        }
        else return -1;
    }
}