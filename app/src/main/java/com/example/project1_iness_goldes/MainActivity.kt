package com.example.project1_iness_goldes

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.app.AppCompatActivity
import com.example.project1_iness_goldes.logic.GameManager
import com.example.project1_iness_goldes.utilities.SignalManager

class MainActivity : AppCompatActivity() {

    private lateinit var main_BTN_left: ImageButton
    private lateinit var main_BTN_right: ImageButton
    private lateinit var main_IMG_players: Array<ImageView>
    private lateinit var main_IMG_hearts: Array<ImageView>
    private lateinit var obstacleViews: Array<Array<ImageView>>

    private lateinit var gameManager: GameManager

    private val handler = Handler(Looper.getMainLooper())

    private val gameRunnable = object : Runnable {
        override fun run() {

            if (gameManager.gameOverSteps > 0) {
                gameManager.nextGameOverStep()
                refreshUI()
                refreshLives()
                refreshObstacles()
            } else {
                gameManager.moveObstacles()
                refreshObstacles()
                checkCollision()
            }

            handler.postDelayed(this, 900)
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val mainView = findViewById<View>(R.id.main)

        val left = mainView.paddingLeft
        val top = mainView.paddingTop
        val right = mainView.paddingRight
        val bottom = mainView.paddingBottom

        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(
                left + systemBars.left,
                top + systemBars.top,
                right + systemBars.right,
                bottom + systemBars.bottom
            )

            insets
        }

        SignalManager.init(this)
        gameManager = GameManager()

        findViews()
        initViews()
    }


    private fun findViews() {
        main_BTN_left = findViewById(R.id.main_BTN_left)
        main_BTN_right = findViewById(R.id.main_BTN_right)

        main_IMG_players = arrayOf(
            findViewById(R.id.main_IMG_player_left),
            findViewById(R.id.main_IMG_player_middle),
            findViewById(R.id.main_IMG_player_right)
        )

        main_IMG_hearts = arrayOf(
            findViewById(R.id.main_IMG_heart0),
            findViewById(R.id.main_IMG_heart1),
            findViewById(R.id.main_IMG_heart2)
        )

        obstacleViews = arrayOf(
            arrayOf(
                findViewById(R.id.main_IMG_exam_left0),
                findViewById(R.id.main_IMG_exam_left1),
                findViewById(R.id.main_IMG_exam_left2),
                findViewById(R.id.main_IMG_exam_left3),
                findViewById(R.id.main_IMG_exam_left4),
                findViewById(R.id.main_IMG_exam_left5),
                findViewById(R.id.main_IMG_exam_left6)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_exam_middle0),
                findViewById(R.id.main_IMG_exam_middle1),
                findViewById(R.id.main_IMG_exam_middle2),
                findViewById(R.id.main_IMG_exam_middle3),
                findViewById(R.id.main_IMG_exam_middle4),
                findViewById(R.id.main_IMG_exam_middle5),
                findViewById(R.id.main_IMG_exam_middle6)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_exam_right0),
                findViewById(R.id.main_IMG_exam_right1),
                findViewById(R.id.main_IMG_exam_right2),
                findViewById(R.id.main_IMG_exam_right3),
                findViewById(R.id.main_IMG_exam_right4),
                findViewById(R.id.main_IMG_exam_right5),
                findViewById(R.id.main_IMG_exam_right6)
            )
        )
    }

    private fun initViews() {
        main_BTN_left.setOnClickListener {
            movePlayer(-1)
        }

        main_BTN_right.setOnClickListener {
            movePlayer(1)
        }

        refreshUI()
        refreshLives()
        refreshObstacles()
    }

    private fun movePlayer(direction: Int) {
        if (gameManager.movePlayer(direction)) {
            refreshUI()
            checkCollision()
        }
    }

    private fun refreshUI() {
        main_IMG_players.forEachIndexed { index, player ->
            player.visibility =
                if (index == gameManager.playerLane)
                    View.VISIBLE
                else
                    View.INVISIBLE
        }
    }

    private fun refreshLives() {
        main_IMG_hearts.forEachIndexed { index, heart ->
            heart.visibility =
                if (index < gameManager.lives)
                    View.VISIBLE
                else
                    View.INVISIBLE
        }
    }

    private fun refreshObstacles() {
        for (lane in 0 until gameManager.lanes) {
            for (row in 0 until gameManager.rows) {
                obstacleViews[lane][row].visibility =
                    if (gameManager.isObstacleAt(row, lane))
                        View.VISIBLE
                    else
                        View.INVISIBLE
            }
        }
    }

    private fun checkCollision() {
        if (gameManager.checkCollision()) {

            refreshObstacles()
            refreshLives()

            SignalManager.getInstance().vibrate()

            if (gameManager.lives > 0) {
                SignalManager.getInstance().toast(
                    "Oh NO!",
                    SignalManager.ToastLength.SHORT
                )
            } else {
                SignalManager.getInstance().toast(
                    "GAME OVER",
                    SignalManager.ToastLength.LONG
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        handler.removeCallbacks(gameRunnable)
        handler.postDelayed(gameRunnable, 900)
    }

    override fun onPause() {
        handler.removeCallbacks(gameRunnable)
        super.onPause()
    }
}
