package questions

import kotlin.math.min

class Question_2576_Find_the_Maximum_Number_of_Marked_Indices {

    companion object {

        fun runQuestion() {
//            Input: nums = [3,5,2,4]
//            Output: 2
            val nums = intArrayOf(3, 5, 2, 4)
            val result = maxNumOfMarkedIndices(nums)
            println("Question 2576: $result")
        }

        fun maxNumOfMarkedIndices(nums: IntArray): Int {
            nums.sort()
            var ans = 0
            var index = -1
            for (i in 0..nums.size - 1) {
                if (nums[i] <= nums[nums.size - 1] / 2) {
                    index = i
                } else {
                    break
                }
            }
            index = min(index, (nums.size - 1) / 2)
            var i = nums.size - 1
            var j = index
            while (i >= index + 1 && j >= 0) {
                if (nums[i] >= nums[j] * 2) {
                    ans = ans + 2
                    i--
                    j--
                } else {
                    j--
                }
            }
            return ans
        }

        fun maxNumOfMarkedIndicesFromHalfDirectly(nums: IntArray): Int {
            nums.sort()
            var ans = 0
            var i = nums.size - 1
            var j = (nums.size - 1) / 2
            while (i >= (nums.size - 1) / 2 + 1 && j >= 0) {
                if (nums[i] >= nums[j] * 2) {
                    ans = ans + 2
                    i--
                    j--
                } else {
                    j--
                }
            }
            return ans
        }
    }
}