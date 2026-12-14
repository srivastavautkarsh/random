class Solution {
    public int[] findArray(int[] pref) {
        int l=pref.length;
        //int[] ans=new int[l];
        //ans[0]=pref[0];
        int tmp=0,prefPrev=pref[0];
        for(int i=0;i<l-1;i++){
            //prefPrev=pref[i+2];
            tmp=pref[i+1];
            pref[i+1]=pref[i+1]^prefPrev;
            prefPrev=tmp;
            //prefNext=pref[i+1];
           // System.out.println(ans[i+1]);
        }
        return pref;
    }
}