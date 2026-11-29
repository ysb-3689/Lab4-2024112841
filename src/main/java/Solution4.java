/**
 * 给定一个无序数组 nums，返回数组排序后相邻元素之间的最大差值。
 * 如果数组元素个数小于 2，则返回 0。
 *
 * <p>实现方式：LSD（最低位优先）基数排序后扫描相邻差值。</p>
 *
 * <p>复杂度：设 d 为最大值的十进制位数，时间复杂度为 O(d * n)；
 * d 为常数时即 O(n)，额外空间复杂度为 O(n)。</p>
 *
 * <p>注意：本方法会就地对 nums 排序，调用方如果后续还要使用原数组，
 * 需要自行传入副本。</p>
 */
public class Solution4 {

    /**
     * 计算排序后相邻元素的最大差值。
     *
     * @param nums 非负整数数组，调用后会被升序排序
     * @return 相邻元素的最大差值；元素个数小于 2 时返回 0
     * @throws IllegalArgumentException nums 为 null，或包含负数元素时抛出
     */
    public int maximumGap(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("nums 不能为 null");
        }

        int n = nums.length;
        if (n < 2) {
            return 0;
        }

        int maxVal = nums[0];
        for (int value : nums) {
            if (value < 0) {
                throw new IllegalArgumentException("nums 不能包含负数：" + value);
            }
            if (value > maxVal) {
                maxVal = value;
            }
        }

        int[] buf = new int[n];
        long exp = 1L;

        while (maxVal >= exp) {
            int[] count = new int[10];

            for (int value : nums) {
                int digit = (int) ((value / exp) % 10);
                count[digit]++;
            }

            for (int i = 1; i < 10; i++) {
                count[i] += count[i - 1];
            }

            for (int i = n - 1; i >= 0; i--) {
                int digit = (int) ((nums[i] / exp) % 10);
                buf[--count[digit]] = nums[i];
            }

            System.arraycopy(buf, 0, nums, 0, n);
            exp *= 10;
        }

        int maxGap = 0;
        for (int i = 1; i < n; i++) {
            maxGap = Math.max(maxGap, nums[i] - nums[i - 1]);
        }

        return maxGap;
    }
}
