package com.example.project1_iness_goldes.logic

import kotlin.random.Random

class GameManager {

    val rows = 7
    val lanes = 3

    var playerLane = 1
        private set

    var lives = 3
        private set

    var gameOverSteps = 0
        private set

    private var steps = 0

    private val obstacles = Array(rows) { BooleanArray(lanes) }

    fun movePlayer(direction: Int): Boolean {
        if (gameOverSteps > 0) {
            return false
        }

        val newLane = playerLane + direction

        if (newLane in 0 until lanes) {
            playerLane = newLane
            return true
        }

        return false
    }

    fun moveObstacles() {
        for (row in rows - 1 downTo 1) {
            for (lane in 0 until lanes) {
                obstacles[row][lane] = obstacles[row - 1][lane]
            }
        }

        for (lane in 0 until lanes) {
            obstacles[0][lane] = false
        }

        steps++

        if (steps % 3 == 0) {
            val randomLane = Random.nextInt(lanes)
            obstacles[0][randomLane] = true
        }
    }

    fun isObstacleAt(row: Int, lane: Int): Boolean {
        return obstacles[row][lane]
    }

    fun checkCollision(): Boolean {
        if (obstacles[rows - 1][playerLane]) {
            obstacles[rows - 1][playerLane] = false
            lives--

            if (lives == 0) {
                gameOverSteps = 3
            }

            return true
        }

        return false
    }

    fun nextGameOverStep() {
        if (gameOverSteps > 0) {
            gameOverSteps--

            if (gameOverSteps == 0) {
                restartGame()
            }
        }
    }

    fun restartGame() {
        lives = 3
        playerLane = 1
        steps = 0
        gameOverSteps = 0

        for (row in 0 until rows) {
            for (lane in 0 until lanes) {
                obstacles[row][lane] = false
            }
        }
    }
}
