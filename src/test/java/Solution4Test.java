import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Solution4 的单元测试。
 *
 * <p>覆盖题目示例、边界值、重复元素、十位整数上界以及非法输入。</p>
 */
public class Solution4Test {

    private final Solution4 solution = new Solution4();

    /** 验证题目给出的典型示例。 */
    @Test
    public void testExample() {
        int[] nums = {3, 6, 9, 1};

        assertEquals(3, solution.maximumGap(nums));
        assertArrayEquals(new int[]{1, 3, 6, 9}, nums);
    }

    /** 长度小于 2 时应返回 0。 */
    @Test
    public void testLessThanTwoElements() {
        assertEquals(0, solution.maximumGap(new int[]{}));
        assertEquals(0, solution.maximumGap(new int[]{10}));
    }

    /** 验证重复元素和 0。 */
    @Test
    public void testDuplicateValuesAndZero() {
        int[] nums = {10, 0, 10, 5, 5};

        assertEquals(5, solution.maximumGap(nums));
        assertArrayEquals(new int[]{0, 5, 5, 10, 10}, nums);
    }

    /** 所有元素相同时最大间隔应为 0。 */
    @Test
    public void testAllValuesEqual() {
        assertEquals(0, solution.maximumGap(new int[]{7, 7, 7, 7}));
    }

    /** 验证两个元素的最小有效输入规模。 */
    @Test
    public void testTwoElements() {
        assertEquals(99, solution.maximumGap(new int[]{100, 1}));
    }

    /**
     * 验证 Integer.MAX_VALUE。该用例可发现位权使用 int 时产生的溢出问题。
     */
    @Test
    public void testIntegerMaxValue() {
        int[] nums = {Integer.MAX_VALUE, 0, 10};

        assertEquals(Integer.MAX_VALUE - 10, solution.maximumGap(nums));
        assertArrayEquals(new int[]{0, 10, Integer.MAX_VALUE}, nums);
    }

    /** null 输入应给出明确的非法参数异常。 */
    @Test(expected = IllegalArgumentException.class)
    public void testNullInput() {
        solution.maximumGap(null);
    }

    /** 包含负数时应给出明确的非法参数异常。 */
    @Test
    public void testNegativeValue() {
        try {
            solution.maximumGap(new int[]{3, -1, 8});
        } catch (IllegalArgumentException exception) {
            assertTrue(exception.getMessage().contains("-1"));
            return;
        }

        throw new AssertionError("包含负数时应抛出 IllegalArgumentException");
    }
}
