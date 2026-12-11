class Solution {
    public String[] findRelativeRanks(int[] score) {
       int max=-1,min=Integer.MAX_VALUE;
       for(int sc:score){
        max=(max<sc?sc:max);
        min=(min>sc?sc:min);
       } 
       int[] bucket=new int[max-min+1];
       int i=0,count=0;
       for(int sc:score) bucket[sc-min]=++i;
       String[] ans=new String[score.length];
       for(i=bucket.length-1;i>=0;i--){
        if(bucket[i]==0) continue;
        if(count==0) ans[bucket[i]-1]="Gold Medal";
        else if(count==1) ans[bucket[i]-1]="Silver Medal";
        else if(count==2) ans[bucket[i]-1]="Bronze Medal";
        else ans[bucket[i]-1]=String.valueOf(1+count);
        count++;
       }
       return ans;
    }
}