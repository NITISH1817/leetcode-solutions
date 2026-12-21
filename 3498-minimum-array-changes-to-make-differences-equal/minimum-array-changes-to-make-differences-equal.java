class Solution {
    public int minChanges(int[] nums, int k) {
        int n=nums.length;
        int diff[]=new int[k+2];
        for(int i=0;i<n/2;i++){
            int a=nums[i];
            int b=nums[n-1-i];
            int x=Math.min(a,b);
            int y=Math.max(a,b);
            int d=y-x;
            int limit=Math.max(y,k-x);
            diff[0]+=2;
            diff[k+1]-=2;
            diff[0]-=1;
            diff[limit+1]+=1;
            diff[d]-=1;
            diff[d+1]+=1;
        }
        int ans=n;int changes=0;
        for(int i=0;i<=k;i++){
            changes+=diff[i];
           ans= Math.min(changes,ans);
        }
        return ans;
    }
}