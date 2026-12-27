class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
       Arrays.sort(candidates);
       List<List<Integer>> ans = new ArrayList<>() ;
       combination(candidates ,target , 0 ,  ans  ,new ArrayList<>());
       return ans ;
    }
    static void combination(int[] arr, int target , int index , List<List<Integer>> ans , List<Integer> list ){
      if(target==0 ){
        ans.add(new ArrayList<>(list));
        return ;
      } 
      for (int i =index ; i<arr.length ;i++){
        if(i>index && arr[i]==arr[i-1])continue ;
        if(target<arr[i])break ;
        list.add(arr[i]);
        combination(arr , target-arr[i], i+1, ans , list );
        list.remove(list.size()-1);
      }
    }
}