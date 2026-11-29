1class Solution {
2    public boolean canAliceWin(int n) {
3        if (n < 10) return false;
4        if (n < 19) return true;
5        if (n < 27) return false;
6        if (n < 34) return true;
7        if (n < 40) return false;
8        if (n < 45) return true;
9        if (n < 49) return false;
10        return true;
11    }
12}