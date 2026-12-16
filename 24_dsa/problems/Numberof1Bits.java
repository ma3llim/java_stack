package problems;

public class Numberof1Bits {
    public static int hammingWeight(int n) {
        int count = 0;

        while (n != 0) {
            if ((n & 1) == 1) {
                count++;
            }
            n = n >>> 1;
        }

        return count;
    }

    public static int hammingWeightBetter(int n) {
        int count = 0;

        while (n != 0) {
            n = n & (n - 1);
            count++;
        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println(hammingWeightBetter(11));
        System.out.println(hammingWeightBetter(128));
        System.out.println(hammingWeightBetter(2147483645));
    }
}
