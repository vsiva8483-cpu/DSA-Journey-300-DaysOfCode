
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long low = 1, high = 2000000000L;

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        while (low < high) {

            long mid = (low + high) / 2;

            long count = mid/a + mid/b + mid/c
                       - mid/ab - mid/bc - mid/ac
                       + mid/abc;

            if (count < n)
                low = mid + 1;
            else
                high = mid;
        }

        return (int)low;
    }

    long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a= temp;
        }
        return a;
    }

    long lcm(long a, long b) {
        return (a / gcd(a, b)) *b;
    }
}
