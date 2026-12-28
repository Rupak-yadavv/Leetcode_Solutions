class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        boolean [] freq = new boolean[nums.length];
        permute(0 , nums ,list , freq , ans );
        return ans ;
    }
    static void permute(int index , int [] nums ,List<Integer> list , boolean [] freq , List<List<Integer>> ans ){
        if (index==nums.length ){
            ans.add(new ArrayList<>(list));
            return ;
        }
        for (int i =0;i<nums.length ;i++){
            if(!freq[i]){
               list.add(nums[i]);
               freq[i]= true;
               permute(index +1, nums, list , freq , ans );
               list.remove(list.size()-1);
               freq[i]= false ;
            }
        }
    }
}