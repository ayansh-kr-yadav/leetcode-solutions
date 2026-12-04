// 1 ms | 19.1 MB
class Solution:
    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:

        import math

        ab = math.lcm(a, b)
        bc = math.lcm(b, c)
        ac = math.lcm(a, c)

        abc = math.lcm(ab, c)

        low = 1
        high = 2 * 10**9

        while low < high:

            mid = low + (high - low) // 2

            count = (mid // a + mid // b + mid // c
                     - mid // ab - mid // bc - mid // ac
                     + mid // abc)

            if count >= n:
                high = mid
            else:
                low = mid + 1

        return low