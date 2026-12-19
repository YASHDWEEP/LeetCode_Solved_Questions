class Solution {
    public int minGroups(int[][] intervals) {
        int n=intervals.length;
        int[] start=new int[n];
        int[] end=new int[n];
        for(int i=0;i<n;i++){
            start[i]=intervals[i][0];
            end[i]=intervals[i][1];
        }
        Thread t1 = new Thread (()->{
            Arrays.sort(start);
        });
        Thread t2 = new Thread(()->{
            Arrays.sort(end);
        });
        t1.start();
        t2.start();
        try{
            t1.join();
            t2.join();
        }
        catch(Exception e){}
        int grps=0, end_p=0;
        for(int i=0;i<n;i++){
            if(start[i]<=end[end_p]){
                grps++;
            }else{
                end_p++;
            }
        }
        return grps;
    }
}