package questions

import kotlin.math.pow

class Question_2311_Longest_Binary_Subsequence_Less_Than_or_Equal_to_K {

    companion object {

        fun runQuestion() {
//            Input: s = "1001010", k = 5
//            Output: 5
            val s = "1001010"
            val k = 5
            val result = longestSubsequence(s, k)
            println("Question 2311: $result")
        }

        fun longestSubsequence(s: String, k: Int): Int {
            var ans = 0
            var value = 0.0
            for (i in 0..s.length - 1) {
                val pos = s.length - 1 - i
                if (s[pos] == '1') {
                    if (value + (2.0).pow(i) > k.toDouble()) {
                        continue
                    } else {
                        value = value + (2.0).pow(i)
                    }
                }
                ans++
            }
            return ans
        }
    }
}