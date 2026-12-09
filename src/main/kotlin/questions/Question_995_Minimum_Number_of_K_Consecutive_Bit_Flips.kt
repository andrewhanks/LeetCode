package questions


class Question_995_Minimum_Number_of_K_Consecutive_Bit_Flips {

    companion object {

        fun runQuestion() {
//            Input: nums = [0,1,0], k = 1
//            Output: 2
            val nums = intArrayOf(0, 1, 0)
            val k = 1
            val result = minKBitFlips(nums, k)
            println("Question 995: $result")
        }

        fun minKBitFlips(nums: IntArray, k: Int): Int {
            var ans = 0
            val diff = IntArray(nums.size) { 0 }
            var flip = 0
            for (i in 0..nums.size - 1) {
                flip += diff[i]
                // println("nums[i]+flip%2 = ${nums[i]+flip%2}")
                if (nums[i] + flip % 2 == 1) {
                    continue
                }
                // println("i+k = ${i+k}, nums.size = ${nums.size}")
                if (i + k - 1 >= nums.size) {
                    return -1
                }
                flip++
                if (i + k <= nums.size - 1) {
                    diff[i + k]--
                }
                ans++
            }
            return ans
        }
    }
}