class Solution {
    public int climbStairs(int n) {
        int num1 = 0;
        int num2 = 1;
        for (int i = 0; i <= n;i++){
            int temp = num1 + num2;
            num1 = num2;
            num2 = temp;
        }
        return num1;
    }
}
