class Solution {
    public int[] findArray(int[] pref) {
        int l=pref.length;
        int tmp=0,prefPrev=pref[0];
        for(int i=0;i<l-1;i++){
            tmp=pref[i+1];
            pref[i+1]=pref[i+1]^prefPrev;
            prefPrev=tmp;
        }
        return pref;
    }
}