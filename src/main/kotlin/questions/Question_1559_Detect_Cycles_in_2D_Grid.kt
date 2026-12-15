package questions

import java.util.*


class Question_1559_Detect_Cycles_in_2D_Grid {

    companion object {

        fun runQuestion() {
//            Input: grid = [["a","a","a","a"],["a","b","b","a"],["a","b","b","a"],["a","a","a","a"]]
//            Output: true
            val grid = arrayOf(
                charArrayOf('a', 'a', 'a', 'a'),
                charArrayOf('a', 'b', 'b', 'a'),
                charArrayOf('a', 'b', 'b', 'a'),
                charArrayOf('a', 'a', 'a', 'a')
            )
            val result = containsCycle(grid)
            println("Question 1559: $result")
        }

        fun containsCycle(grid: Array<CharArray>): Boolean {
            val m = grid.size
            val n = grid[0].size
            val path = Array(m) { BooleanArray(n) { false } }
            val queue: Queue<IntArray> = LinkedList()
            val dirs = arrayOf(intArrayOf(1, 0), intArrayOf(0, 1), intArrayOf(-1, 0), intArrayOf(0, -1))
            for (i in 0..m - 1) {
                for (j in 0..n - 1) {
                    if (path[i][j]) {
                        continue
                    }
                    var letter = grid[i][j]
                    // println("letter = $letter")
                    queue.add(intArrayOf(i, j))
                    var count = 0
                    while (!queue.isEmpty()) {
                        val size = queue.size
                        // println("size = $size")
                        for (k in 0..size - 1) {
                            val node = queue.remove()
                            // println("node = ${node.contentToString()}")
                            path[node[0]][node[1]] = true
                            count++
                            if (count >= 4) {
                                var passed = 0
                                for (dir in dirs) {
                                    val checkX = node[0] + dir[0]
                                    val checkY = node[1] + dir[1]
                                    // println("checkX = $checkX, checkY = $checkY")
                                    if (checkX < 0 || checkY < 0 || checkX > m - 1 || checkY > n - 1 ||
                                        !path[checkX][checkY] || grid[checkX][checkY] != letter
                                    ) {
                                        continue
                                    }
                                    // println("letter = $letter, !path[$checkX][$checkY] = ${!path[checkX][checkY]}, grid[$checkX][$checkY] = ${grid[checkX][checkY]}")
                                    passed++
                                    // println("letter = $letter, count = $count, passed = $passed, node[0] = ${node[0]}, node[1] = ${node[1]}")
                                    if (passed >= 2) {
                                        return true
                                    }
                                }
                            }
                            for (dir in dirs) {
                                val x = node[0] + dir[0]
                                val y = node[1] + dir[1]
                                if (x < 0 || y < 0 || x > m - 1 || y > n - 1 || path[x][y]) {
                                    continue
                                }
                                if (letter == grid[x][y] && !path[x][y]) {
                                    // println("grid[$x][$y] = ${grid[x][y]}")
                                    queue.add(intArrayOf(x, y))
                                }
                            }
                        }
                    }
                }
            }
            return false
        }

        fun containsCycleAnotherSolution(grid: Array<CharArray>): Boolean {
            val m = grid.size
            val n = grid[0].size
            val visited = Array(m) { BooleanArray(n) { false } }
            val dirs = arrayOf(intArrayOf(0, 1), intArrayOf(0, -1), intArrayOf(1, 0), intArrayOf(-1, 0))
            for (i in 0..m - 1) {
                for (j in 0..n - 1) {
                    if (visited[i][j]) {
                        continue
                    }
                    val queue: Queue<IntArray> = LinkedList() // x, y, dir to (x,y)
                    queue.add(intArrayOf(i, j, -1))
                    visited[i][j] = true
                    while (!queue.isEmpty()) {
                        val item = queue.remove()
                        for (k in 0..3) {
                            if ((item[2] == 0 && k == 1) || (item[2] == 1 && k == 0) || (item[2] == 2 && k == 3) || (item[2] == 3 && k == 2)) {
                                continue
                            }
                            val x = item[0] + dirs[k][0]
                            val y = item[1] + dirs[k][1]
                            if (x < 0 || y < 0 || x >= m || y >= n || grid[item[0]][item[1]] != grid[x][y]) {
                                continue
                            }
                            if (visited[x][y]) {
                                return true
                            }
                            queue.add(intArrayOf(x, y, k))
                            visited[x][y] = true
                        }
                    }
                }
            }
            return false
        }
    }
}