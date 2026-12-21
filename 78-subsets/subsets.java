class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        sub(0,nums,ans,new ArrayList());
        return ans;
    }
    public static void sub(int current,int[] nums,List<List<Integer>> ans,List<Integer> res){
        if(nums.length==current) {
            ans.add(new ArrayList(res));
            return;
        }
        res.add(nums[current]);
        sub(current+1,nums,ans,res);
        res.remove(res.size()-1);
        sub(current+1,nums,ans,res);
    }
}