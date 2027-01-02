class Solution {
    public String addStrings(String num1, String num2) {
       StringBuilder sb = new StringBuilder();
       int x = num1.length()-1;
       int y = num2.length()-1;
       int carry =0;
       while (x>=0 || y>=0 || carry!=0){
       int a = (x>=0)?num1.charAt(x)-'0':0;
       int b = (y>=0)?num2.charAt(y)-'0':0;
       int sum = a+b+carry;
       carry=sum/10;
       sb.append(sum%10);
       x--;
       y--;
       }
    return sb.reverse().toString();
    }
}