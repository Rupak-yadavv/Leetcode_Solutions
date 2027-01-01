class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String [] str1= s1.split(" ");
        String [] str2= s2.split(" ");
        int m = str1.length;
        int n = str2.length;
        HashMap<String , Integer> map1 = new HashMap<>();
        HashMap<String , Integer> map2 = new HashMap<>();
        for(int i =0;i<m;i++){
          map1.put(str1[i], map1.getOrDefault(str1[i], 0)+1);
        }
         for(int i =0;i<n;i++){
          map2.put(str2[i], map2.getOrDefault(str2[i], 0)+1);
        }
        List<String> list = new ArrayList<>();
         for(int i =0;i<m;i++){
            if(!map2.containsKey(str1[i]) && map1.get(str1[i])==1) list.add(str1[i]);
        }
         for(int i =0;i<n;i++){
            if(!map1.containsKey(str2[i])&& map2.get(str2[i])==1) list.add(str2[i]);
        }
         String [] ans = new String [list.size()];
         for(int i =0;i<list.size();i++){
             ans[i]=list.get(i);
         }
        return ans ;
    }
}