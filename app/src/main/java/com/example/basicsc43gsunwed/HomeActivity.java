package com.example.basicsc43gsunwed;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HomeActivity extends AppCompatActivity
{
    Button hotelsbutton, calcculatorButton, loginButton;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        hotelsbutton = findViewById(R.id.navigate_to_hotels_button);
        calcculatorButton = findViewById(R.id.navigate_to_calculator_button);
        loginButton = findViewById(R.id.navigate_to_login_button);
        hotelsbutton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(HomeActivity.this, HotelsActivity.class); // for change from home page to another page
                startActivity(intent);


            }
        });

        calcculatorButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
               Log.e("Home", "Navigating to calculator Activity");
                startCalculatorActivity();
            }
        });
        loginButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(HomeActivity.this, LoginActivity.class); // for change from home page to another page
                startActivity(intent);
            }
        });

    }

    private void startCalculatorActivity()
    {
        Intent intent = new Intent(this, CalculatorActivity.class); // for change from home page to another page
        startActivity(intent);
        Log.e("Tag", "startCalculatorActivity : Navigate to calculator Activity");
    }
}