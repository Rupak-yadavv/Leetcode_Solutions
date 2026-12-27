class Solution {

    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        HashSet<Character> set = new HashSet<>();
        for (int i =0;i<s.length();i++){
         set.add(s.charAt(i));
         map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)+1);
        }
        int min =0;
        int [] arr = new int [set.size()];
        int i =0;
        for (char ch : map.keySet()){
            arr[i]= map.get(ch);
            i++;
        }
        Arrays.sort(arr);
        if(set.size()<k) return 0;
        else{
        int x =set.size()-k;
        int j=0;
        while(x-->0){
            min+=arr[j];
            j++;
        }
        }

        return min;
    }
}