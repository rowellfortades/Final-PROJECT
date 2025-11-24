package com.example.tictactoe;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class PlayerSetup extends AppCompatActivity {

    private EditText player1;
    private EditText player2;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.player_setup);

        player1 = findViewById(R.id.player1Name);
        player2 = findViewById(R.id.player2Name);
    }

    public void submitButtonClick(View view) {
        // Check if the views were actually found before using them
        if (player1 == null || player2 == null) {
            // This prevents the crash and logs the error so you can see it
            android.util.Log.e("PlayerSetup", "EditTexts not found! Check IDs in player_setup.xml");
            return;
        }

        String player1Name = player1.getText().toString();
        String player2Name = player2.getText().toString();

        Intent intent = new Intent(this, GameDisplay.class);
        intent.putExtra("PLAYER_NAMES", new String[]{player1Name, player2Name});
        startActivity(intent);
    }
}
