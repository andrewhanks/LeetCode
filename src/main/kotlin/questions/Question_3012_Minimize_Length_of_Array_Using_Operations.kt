package questions

class Question_3012_Minimize_Length_of_Array_Using_Operations {

    companion object {

        fun runQuestion() {
//            Input: nums = [1,4,3,1]
//            Output: 1
            val nums = intArrayOf(1, 4, 3, 1)
            val result = minimumArrayLength(nums)
            println("Question 3012: $result")
        }

        fun minimumArrayLength(nums: IntArray): Int {
            var minLen = Int.MAX_VALUE
            var min = Int.MAX_VALUE
            for (i in 0..nums.size - 1) {
                val current = nums[i]
                if (current < min) {
                    min = current
                    minLen = 1
                } else if (current == min) {
                    minLen++
                }
            }
            for (i in 0..nums.size - 1) {
                val current = nums[i]
                if (current % min != 0) {
                    return 1
                }
            }
            return (minLen + 1) / 2
        }
    }
}