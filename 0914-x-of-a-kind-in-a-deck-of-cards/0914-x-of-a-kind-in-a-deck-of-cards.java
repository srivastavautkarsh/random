class Solution {
    public boolean hasGroupsSizeX(int[] deck) {
        if(deck.length==1) return false;
        Map<Integer,Integer> freq = new HashMap();
        int l=deck.length;
        for(int card:deck){
            freq.put(card, freq.getOrDefault(card,0)+1);
        }
        boolean isFirst=true;
        int prev=1;
        for(int v: freq.values()){
            if(v==1) return false;
            //System.out.println(v+","+prev+","+gcd(v,prev));
            if(isFirst)prev=v;
            else if( gcd(v,prev)==1) return false;
            isFirst=false;
            prev=gcd(v,prev);
            //System.out.println(prev);
        }
        return true;
    }
    int gcd(int a,int b){
        if(a==0 || b==0) return 0;
        if(a==b) return a;
        return (a>b?gcd(a-b,b):gcd(a,b-a));
    }
}