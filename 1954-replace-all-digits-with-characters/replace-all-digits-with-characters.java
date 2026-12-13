class Solution {
    public String replaceDigits(String s) {
       char [] ch = s.toCharArray();
       for (int i =1;i<ch.length;i+=2){
       int value = (int)ch[i]-'0';
       ch[i]=(char)(value + ch[i-1]);
    }
    return new String(ch);
    }
}