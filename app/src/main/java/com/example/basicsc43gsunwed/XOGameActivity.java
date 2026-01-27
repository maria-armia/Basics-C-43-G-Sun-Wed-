package com.example.basicsc43gsunwed;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;

public class XOGameActivity extends AppCompatActivity {
    int counter = 0;
    TextView boardStatus;
    TextView boardScores;
    int player1Score = 0;
    int player2Score = 0;
    String[] boardState = {
            "" , "" , "" ,
            "" , "" , "" ,
            "" , "" , ""
    };
    int[] boardIds = {
            R.id.button_1, R.id.button_2, R.id.button_3,
            R.id.button_4, R.id.button_5, R.id.button_6,
            R.id.button_7, R.id.button_8, R.id.button_9,
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_xogame);
        boardStatus = findViewById(R.id.board_status);
        boardScores = findViewById(R.id.scores_text_view);
        boardScores.setText(player1Score + " : " + player2Score);
        boardStatus.setText("Player(X) Turn");

    }
    public void onPlayerClick(View view)
    {
        if(view instanceof ImageView)
        {
            ImageView imageView = ((ImageView) view);

            if (!checkImageEmpty( imageView.getId() ))
            {
                return;
            }

            if( counter%2 == 0 )
            {
                imageView.setImageResource(R.drawable.x_logo);
                putPlayerSymbolOnBoardState(imageView.getId(), "x");
                boardStatus.setText("Player (O)'s turn");
            }
            else
            {
                imageView.setImageResource(R.drawable.o_logo);
                putPlayerSymbolOnBoardState(imageView.getId(), "o");
                boardStatus.setText("Player (X)'s turn");
            }

            counter++;

            if(checkWinner("X"))
            {
                boardStatus.setText(R.string.player_1_x_wins);
                player1Score += 5;
                resetBoard();
            }
            else if (checkWinner("O"))
            {
                boardStatus.setText(R.string.player_2_o_wins);
                player1Score += 5;
                resetBoard();
            }
            else if (counter == 9)
            {
                boardStatus.setText(R.string.draw);
                resetBoard();
                player1Score += 2;
                player2Score += 2;
            }
            boardScores.setText(player1Score + " : " + player2Score);
        }
    }

    private void resetBoard()
    {
        for ( int i=0; i < boardIds.length; i++ )
        {
            ImageView imageView= findViewById(boardIds[i]);
            imageView.setImageDrawable(null);
        }
        counter = 0;
        Arrays.fill(boardState, "");
    }

    private boolean checkWinner(String symbol)
    {
        // check columns
        for(int i= 0; i<=2; i++)
        {
            if(boardState[i].equals(symbol) && boardState[i+3].equals(symbol) &&  boardState[i+6].equals(symbol))
            {
                return true;
            }
        }

        // check Rows
        for (int i= 0; i<=6; i+=3)
        {
            if(boardState[i].equals(symbol) && boardState[i+1].equals(symbol) && boardState[i+2].equals(symbol))
            {
                return true;
            }
        }
        if(boardState[0].equals(symbol) && boardState[4].equals(symbol) && boardState[8].equals(symbol))
        {
            return true;
        }
        if(boardState[2].equals(symbol) && boardState[4].equals(symbol) && boardState[6].equals(symbol))
        {
            return true;
        }
        return false;
    }

    private void putPlayerSymbolOnBoardState(int imageId, String symbol)
    {
        for(int i= 0; i < boardIds.length; i++)
        {
            if(imageId == boardIds[i])
            {
                boardState[i] = symbol;
            }
        }
    }

    private boolean checkImageEmpty(int imageId)
    {
        for(int i= 0; i < boardIds.length; i++)
        {
            if(imageId == boardIds[i] && !boardState[i].isEmpty())
            {
                return false;
            }
        }
        return true;
    }

}

// version control system (VCS) file states --> github , gitlab, bitbucket :-
      // 1- versioned files الجت هب شايف الفيلز و عارف التعديلات اللى هتتم عليه
     // 2- UnVersioned files دى الحاجات اللى مش بيهتم انه يشوفها
     // 3- Ignored files