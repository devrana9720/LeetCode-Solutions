class Solution {
    public int[] singleNumber(int[] nums) {
        int xorMask = 0;
        for (int num : nums) {
            xorMask ^= num;
        }
        int diffBit = (int) (((long) xorMask) & -((long) xorMask));
        int a = 0;
        int b = 0;
        for (int num : nums) {
            if ((num & diffBit) == 0) {
                a ^= num;
            } else {
                b ^= num;
            }
        }

        return new int[]{a, b};
    }
}