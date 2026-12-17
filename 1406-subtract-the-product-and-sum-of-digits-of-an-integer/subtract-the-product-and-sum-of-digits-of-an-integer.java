class Solution {
    public int subtractProductAndSum(int n) {
        int sum = 0;
        int p = 1;
        int temp = n;

        while(temp > 0){
            int k = temp % 10;
            p *= k;
            sum += k;
            temp /= 10;
        }

        return (p - sum);

    }
}