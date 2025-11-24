package com.example.tictactoe;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GameDisplay extends AppCompatActivity {

    // UI Components
    private TextView playerTurnTextView;
    private Button[] buttons = new Button[9];

    // Game State Variables
    private String[] playerNames = {"Player 1", "Player 2"};

    // 0 = Player 1 (X), 1 = Player 2 (O)
    private int activePlayer = 0;

    // 2 means unplayed. 0 = X, 1 = O
    private int[] gameState = {2, 2, 2, 2, 2, 2, 2, 2, 2};

    private boolean gameActive = true;

    // All possible winning positions (Rows, Columns, Diagonals)
    private int[][] winningPositions = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // Rows
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // Columns
            {0, 4, 8}, {2, 4, 6}             // Diagonals
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.game_display);

        // Adjust layout for system bars (EdgeToEdge)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        playerTurnTextView = findViewById(R.id.textView5);

        // Initialize Board Buttons
        buttons[0] = findViewById(R.id.b1);
        buttons[1] = findViewById(R.id.b2);
        buttons[2] = findViewById(R.id.b3);
        buttons[3] = findViewById(R.id.b4);
        buttons[4] = findViewById(R.id.b5);
        buttons[5] = findViewById(R.id.b6);
        buttons[6] = findViewById(R.id.b7);
        buttons[7] = findViewById(R.id.b8);
        buttons[8] = findViewById(R.id.b9);

        // Retrieve Player Names from Intent
        Intent intent = getIntent();
        String[] names = intent.getStringArrayExtra("PLAYER_NAMES");
        if (names != null) {
            playerNames = names;
        }

        // Set initial text
        playerTurnTextView.setText(playerNames[0] + "'s Turn (X)");
    }

    // Linked via android:onClick="boardTapped" in XML
    public void boardTapped(View view) {
        Button tappedButton = (Button) view;

        // Determine which button index was clicked based on ID
        int tappedButtonIndex = 0;
        int id = tappedButton.getId();

        if (id == R.id.b1) tappedButtonIndex = 0;
        else if (id == R.id.b2) tappedButtonIndex = 1;
        else if (id == R.id.b3) tappedButtonIndex = 2;
        else if (id == R.id.b4) tappedButtonIndex = 3;
        else if (id == R.id.b5) tappedButtonIndex = 4;
        else if (id == R.id.b6) tappedButtonIndex = 5;
        else if (id == R.id.b7) tappedButtonIndex = 6;
        else if (id == R.id.b8) tappedButtonIndex = 7;
        else if (id == R.id.b9) tappedButtonIndex = 8;

        // If the spot is already taken or game is over, do nothing
        if (gameState[tappedButtonIndex] != 2 || !gameActive) {
            return;
        }

        // Register the move
        gameState[tappedButtonIndex] = activePlayer;

        // Update UI for the button
        if (activePlayer == 0) {
            tappedButton.setText("X");
            tappedButton.setTextColor(Color.RED);
            playerTurnTextView.setText(playerNames[1] + "'s Turn (O)");
            activePlayer = 1;
        } else {
            tappedButton.setText("O");
            tappedButton.setTextColor(Color.BLUE);
            playerTurnTextView.setText(playerNames[0] + "'s Turn (X)");
            activePlayer = 0;
        }

        checkForWin();
    }

    private void checkForWin() {
        // Check winning positions
        for (int[] winPosition : winningPositions) {
            if (gameState[winPosition[0]] == gameState[winPosition[1]] &&
                    gameState[winPosition[1]] == gameState[winPosition[2]] &&
                    gameState[winPosition[0]] != 2) {

                // Someone has won
                gameActive = false;
                String winnerStr;

                // Check who made the last move (activePlayer was just swapped, so look at the previous one)
                if (activePlayer == 1) {
                    winnerStr = playerNames[0] + " Won!";
                } else {
                    winnerStr = playerNames[1] + " Won!";
                }

                playerTurnTextView.setText(winnerStr);
                Toast.makeText(this, winnerStr, Toast.LENGTH_LONG).show();
                return;
            }
        }

        // Check for Draw (if no 2s left in gameState)
        boolean emptySquareLeft = false;
        for (int state : gameState) {
            if (state == 2) {
                emptySquareLeft = true;
                break;
            }
        }

        if (!emptySquareLeft && gameActive) {
            gameActive = false;
            playerTurnTextView.setText("It's a Draw!");
        }
    }

    public void playAgainButtonClick(View view) {
        // Reset logic
        activePlayer = 0;
        gameActive = true;
        playerTurnTextView.setText(playerNames[0] + "'s Turn (X)");

        // Reset internal state and UI
        for (int i = 0; i < buttons.length; i++) {
            gameState[i] = 2; // 2 means empty
            buttons[i].setText("");
        }
    }

    public void homeButtonClick(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish(); // Close current activity
    }
}
