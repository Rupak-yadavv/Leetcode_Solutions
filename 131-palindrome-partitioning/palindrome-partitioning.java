class Solution {
    public List<List<String>> partition(String s) {
       List<List<String>> ans = new ArrayList<>();
       List<String> list = new ArrayList<>();
       partition(s , list , ans , 0);
       return ans ;
    }
    static void partition(String s , List<String> list , List<List<String >> ans ,int index ){
       if(index == s.length()){
         ans.add(new ArrayList<>(list));
         return ;
       }
       for (int i =index;i<s.length() ;i++){
        if(isPalindrome(s , index , i )){
            list.add(s.substring(index , i+1));
            partition(s , list , ans , i+1);
            list.remove(list.size()-1);
        }
       }
    }
   static  boolean isPalindrome(String s , int start , int end){
        while (start<=end){
            if(s.charAt(start++)!=s.charAt(end--))return false ;
        }
        return true ;
    }
}