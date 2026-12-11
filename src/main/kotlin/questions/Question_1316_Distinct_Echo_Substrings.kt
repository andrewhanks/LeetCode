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
    }
}