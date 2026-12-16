package questions


class Question_2332_The_Latest_Time_to_Catch_a_Bus {

    companion object {

        fun runQuestion() {
//            Input: buses = [10,20], passengers = [2,17,18,19], capacity = 2
//            Output: 16
            val buses = intArrayOf(10, 20)
            val passengers = intArrayOf(2, 17, 18, 19)
            val capacity = 2
            val result = latestTimeCatchTheBus(buses, passengers, capacity)
            println("Question 2332: $result")
        }

        fun latestTimeCatchTheBus(buses: IntArray, passengers: IntArray, capacity: Int): Int {
            buses.sort()
            passengers.sort()
            var j = 0
            var cap = 0
            var ans = 0
            for (i in 0..buses.size - 1) {
                cap = 0
                while (j <= passengers.size - 1 && passengers[j] <= buses[i] && cap < capacity) {
                    cap++
                    j++
                }
            }
            if (cap < capacity) {
                ans = buses[buses.size - 1]
            } else {
                ans = passengers[j - 1] - 1
            }
            for (index in j - 1 downTo 0) {
                if (ans == passengers[index]) {
                    ans--
                }
            }
            return ans
        }
    }
}