class Solution {
    public boolean canAliceWin(int n) {
        int i = 10;
        if(n<10) return false;
        while(n<=55){
            n = n-i;
            if(n==0) return (i%2==0) ? true : false;
            if(n<0) return (i%2==0) ? false : true;
            i--;
        }
    }
}