package questions

import kotlin.math.max
import kotlin.math.min

class Question_2370_Longest_Ideal_Subsequence {

    companion object {

        fun runQuestion() {
//            Input: s = "acfgbd", k = 2
//            Output: 4
            val s = "acfgbd"
            val k = 2
            val result = longestIdealString(s, k)
            println("Question 2370: $result")
        }

        fun longestIdealString(s: String, k: Int): Int {
            val len = s.length
            val dp = IntArray(len) { 0 }
            val prev = IntArray(26) { -1 }
            dp[0] = 1
            prev[s[0] - 'a'] = 0
            var ans = 1
            for (i in 1..len - 1) {
                val min = max((s[i] - 'a') - k, 0)
                val max = min((s[i] - 'a') + k, 25)
                var maxLen = 0
                for (j in min..max) {
                    if (prev[j] == -1) {
                        continue
                    }
                    maxLen = max(maxLen, dp[prev[j]] + 1)
                }
                dp[i] = max(maxLen, 1)
                ans = max(ans, dp[i])
                // println("dp = ${dp.contentToString()}")
                prev[s[i] - 'a'] = i
            }
            return ans
        }

        fun longestIdealStringAnotherSolution(s: String, k: Int): Int {
            val len = s.length
            val dp = IntArray(len) { 1 }
            val prev = IntArray(26) { -1 }
            var ans = 0
            for (i in 0..len - 1) {
                val min = max((s[i] - 'a') - k, 0)
                val max = min((s[i] - 'a') + k, 25)
                var maxLen = 0
                for (j in min..max) {
                    if (prev[j] == -1) {
                        continue
                    }
                    maxLen = max(maxLen, dp[prev[j]] + 1)
                }
                dp[i] = max(maxLen, 1)
                ans = max(ans, dp[i])
                // println("dp = ${dp.contentToString()}")
                prev[s[i] - 'a'] = i
            }
            return ans
        }
    }
}