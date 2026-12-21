class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans= new ArrayList<>();
        combination(candidates,0 , target , ans, new ArrayList<>());
        return ans ;
    }
    static void combination(int [] nums ,int index , int target ,List<List<Integer>> ans , List<Integer> list){
       if(index==nums.length){
        if(target==0){
            ans.add(new ArrayList(list));
        }
        return ;
       }
       if(nums[index]<=target){
        list.add(nums[index]);
        combination(nums , index , target-nums[index], ans, list);
        list.remove(list.size()-1);
       }
       combination(nums , index+1, target, ans, list);
    }
}