import java.util.*;
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total=0,maxdiff=Long.MAX_VALUE,diff=0,n=nums.length;
        for(int num:nums){
            total+=num;
        }
        long leftsum=0;
        long  leftavg=0;
        long rigth=0;
        int ans=0;
        for(int i=0;i<n;i++){
            leftsum+=nums[i];
            leftavg=leftsum/(i+1);
            rigth=total-leftsum;
           long rigthavg=0;
            if(i!=n-1){
                rigthavg=rigth/(n-i-1);
            }
            diff=Math.abs(leftavg-rigthavg);
            if(diff<maxdiff)
            {
                maxdiff=diff;
                ans=i;
            }
        }
        return ans;
    }
}