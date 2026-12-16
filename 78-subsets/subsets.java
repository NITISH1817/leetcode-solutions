class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        backtracking(nums,0,new ArrayList(),result);
        return result;
    }
    public static void backtracking(int [] nums,int index,List<Integer> current,List<List<Integer>> result){
        if(index==nums.length) {
            result.add(new ArrayList<>(current));
           // result.add(current);
            return;
        }
        current.add(nums[index]);
        backtracking(nums,index+1,current,result);
        current.remove(current.size()-1);
         backtracking(nums,index+1,current,result);

    }
}