package com.aashu.tictactoeprodigy

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var statusText: TextView
    private lateinit var buttons: Array<Button>

    private var currentPlayer = 'X'
    private var board = CharArray(9) { ' ' }
    private var gameOver = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        statusText = findViewById(R.id.tvStatus)

        buttons = arrayOf(
            findViewById(R.id.btn0),
            findViewById(R.id.btn1),
            findViewById(R.id.btn2),
            findViewById(R.id.btn3),
            findViewById(R.id.btn4),
            findViewById(R.id.btn5),
            findViewById(R.id.btn6),
            findViewById(R.id.btn7),
            findViewById(R.id.btn8)
        )

        buttons.forEachIndexed { index, button ->
            button.setOnClickListener { onCellClicked(index) }
        }

        findViewById<Button>(R.id.btnReset).setOnClickListener { resetGame() }

        resetGame()
    }

    private fun onCellClicked(index: Int) {
        if (gameOver) return
        if (board[index] != ' ') return

        board[index] = currentPlayer
        buttons[index].text = currentPlayer.toString()

        if (checkWin()) {
            statusText.text = "Player $currentPlayer wins!"
            gameOver = true
            return
        }

        if (board.all { it != ' ' }) {
            statusText.text = "It's a draw!"
            gameOver = true
            return
        }

        currentPlayer = if (currentPlayer == 'X') 'O' else 'X'
        statusText.text = "Player $currentPlayer's turn"
    }

    private fun checkWin(): Boolean {
        val winPatterns = arrayOf(
            intArrayOf(0, 1, 2),
            intArrayOf(3, 4, 5),
            intArrayOf(6, 7, 8),
            intArrayOf(0, 3, 6),
            intArrayOf(1, 4, 7),
            intArrayOf(2, 5, 8),
            intArrayOf(0, 4, 8),
            intArrayOf(2, 4, 6)
        )

        for (pattern in winPatterns) {
            val (a, b, c) = pattern
            if (board[a] != ' ' &&
                board[a] == board[b] &&
                board[a] == board[c]
            ) {
                return true
            }
        }
        return false
    }

    private fun resetGame() {
        board = CharArray(9) { ' ' }
        buttons.forEach { it.text = "" }
        currentPlayer = 'X'
        gameOver = false
        statusText.text = "Player X's turn"
    }
}