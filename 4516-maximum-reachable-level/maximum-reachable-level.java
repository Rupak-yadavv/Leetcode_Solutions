class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(x<70&& t>=fastRate){
            t-=fastRate;
            x++;
        }
        while(t>=slowRate ){
            t-=slowRate;
            x++;
        }
        return (x>100)?100:x;
    }
}