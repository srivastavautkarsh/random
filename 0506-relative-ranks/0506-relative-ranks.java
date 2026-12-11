class Solution {
    public String[] findRelativeRanks(int[] score) {
        Map<Integer,Integer> ranks = new TreeMap<Integer,Integer>((a,b)->Integer.compare(b,a));
        int i=0;
        for(int sc:score){
            ranks.put(sc,i++);
        }
        int count=0;
        String[] ans= new String[score.length];
        for(Map.Entry<Integer,Integer>rank2i:ranks.entrySet()){
            i=rank2i.getValue();
            switch(count){ //++?
                case 0:
                ans[i]="Gold Medal";
                break;
                case 1:
                ans[i]="Silver Medal";
                break;
                case 2:
                ans[i]="Bronze Medal";
                break;
                default:
                ans[i]=String.valueOf(count+1);
            }
            count++;
        }
        return ans;
    }
}