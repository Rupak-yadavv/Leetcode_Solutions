class Solution {
    public int firstMatchingIndex(String s) {
        for (int i =0;i<s.length();i++){
            if(s.charAt(i)==s.charAt(s.length()-1-i)) return Math.min(i,s.length()-1-i);
        }
        return -1;
    }
}