package com.example.firstgame;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.EdgeToEdge;

public class MainActivity extends AppCompatActivity {

    // --- Declare UI elements ---
    private Button upBtn;
    private Button downBtn;
    private Button leftBtn;
    private Button rightBtn;
    private EditText livesText;
    private ImageView characterImage;

    // --- Game state variable ---
    private int livesCount = 5;

    @SuppressLint("ResourceType") // This supresses a lint warning, but be careful with its use.
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // --- Initialize UI elements ---
        upBtn = findViewById(R.id.buttonUp);
        downBtn = findViewById(R.id.buttonDown);
        leftBtn = findViewById(R.id.buttonLeft);
        rightBtn = findViewById(R.id.buttonRight);
        characterImage = findViewById(R.id.imageView2);
        livesText = findViewById(R.id.textCount);

        // --- Set initial lives text ---
        updateLivesDisplay();

        // --- Set up button click listeners ---

        upBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // The FrameLayout has a top margin, so the "safe" Y coordinate is above 0.
                // We check if the new position would be out of bounds.
                if (characterImage.getY() - 20 > 0) {
                    characterImage.setY(characterImage.getY() - 20);
                    characterImage.setImageResource(R.drawable.img_1); // Normal image
                } else {
                    // Character hit the boundary
                    characterImage.setImageResource(R.drawable.img); // "Hit" image
                    loseLife();
                }
            }
        });

        downBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Get the parent FrameLayout to check its height for boundary
                View parentView = (View) characterImage.getParent();
                float boundary = parentView.getHeight() - characterImage.getHeight();

                if (characterImage.getY() + 20 < boundary) {
                    characterImage.setY(characterImage.getY() + 20);
                    characterImage.setImageResource(R.drawable.img_1); // Normal image
                } else {
                    characterImage.setImageResource(R.drawable.img); // "Hit" image
                    loseLife();
                }
            }
        });

        leftBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // The "safe" X coordinate is just past 0.
                if (characterImage.getX() - 20 > 0) {
                    characterImage.setX(characterImage.getX() - 20);
                    characterImage.setImageResource(R.drawable.img_1); // Normal image
                } else {
                    characterImage.setImageResource(R.drawable.img); // "Hit" image
                    loseLife();
                }
            }
        });

        rightBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Get the parent FrameLayout to check its width for boundary
                View parentView = (View) characterImage.getParent();
                float boundary = parentView.getWidth() - characterImage.getWidth();

                if (characterImage.getX() + 20 < boundary) {
                    characterImage.setX(characterImage.getX() + 20);
                    characterImage.setImageResource(R.drawable.img_1); // Normal image
                } else {
                    characterImage.setImageResource(R.drawable.img); // "Hit" image
                    loseLife();
                }
            }
        });
    }

    /**
     * Decrements the life count and updates the display. Ends the game if lives reach 0.
     */
    private void loseLife() {
        if (livesCount > 0) {
            livesCount--;
            updateLivesDisplay();

            if (livesCount == 0) {
                endGame();
            }
        }
    }

    /**
     * Updates the EditText to show the current number of lives.
     */
    private void updateLivesDisplay() {
        livesText.setText("Lives : " + livesCount);
    }

    /**
     * Handles the game over state by disabling buttons and showing a message.
     */
    private void endGame() {
        livesText.setText("Game Over");

        // Disable all movement buttons
        upBtn.setEnabled(false);
        downBtn.setEnabled(false);
        leftBtn.setEnabled(false);
        rightBtn.setEnabled(false);
    }
}
