package questions

class Question_1316_Distinct_Echo_Substrings {

    companion object {

        fun runQuestion() {
//            Input: text = "abcabcabc"
//            Output: 3
            val text = "abcabcabc"
            val result = distinctEchoSubstrings(text)
            println("Question 1316: $result")
        }

        fun distinctEchoSubstrings(text: String): Int {
            val set: MutableSet<String> = mutableSetOf()
            for (len in 2..text.length step 2) {
                for (i in 0..text.length - len) {
                    val left = text.substring(i..i + len / 2 - 1)
                    val right = text.substring(i + len / 2..i + len - 1)
                    if (left == right) {
                        set.add(left)
                    }
                }
            }
            return set.size
        }

        // X[XXi][XXj]
        fun distinctEchoSubstringsWithDp(text: String): Int {
            val temp = "#" + text
            val len = temp.length
            val dp = Array(len) { IntArray(len) { 0 } }
            val set = mutableSetOf<String>()

            dp[0][0] = 0

            for (i in 0..temp.length - 1) {
                for (j in i + 1..temp.length - 1) {
                    if (temp[i] == temp[j]) {
                        dp[i][j] = dp[i - 1][j - 1] + 1
                    }
                    if (dp[i][j] >= j - i) {
                        set.add(temp.substring(i + 1..j))
                    }
                }
            }
            return set.size
        }
    }
}