package com.example.basicsc43gsunwed;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CalculatorActivity extends AppCompatActivity

{
    TextView resultTextView;
    String operation = "" ;
    String LHS = " ";
    Button equalButton;
    boolean isEqualCLiked = false;
    boolean isDotClicked = false;
    ImageView removeDigitButton;
    Button clearButton;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);
        resultTextView = findViewById(R.id.result_text_view);
        equalButton = findViewById(R.id.button_equal);
        equalButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                String RHS = resultTextView.getText().toString();
                if(!RHS.isEmpty() && !LHS.isEmpty())
                {
                    LHS = calculate(LHS , operation , RHS);
                    resultTextView.setText(LHS);
                    operation = " ";
                    LHS = " ";
                    isEqualCLiked = true;
                }

            }
        });
//        button7.setOnClickListener(new View.OnClickListener()
//        {
        // كانت معمولة علشان لما ادوس على الزرار يكتب بس دلوقتى انا عاوزاها لكل الزراير فا مش هقعد اعمل كل ده
//            @Override
//            public void onClick(View v)
//            {
//                resultTextView.append("7"); // append for store many numbers behind number 7
//
//            }
//        });


        removeDigitButton = findViewById(R.id.remove_digit_button);
        clearButton = findViewById(R.id.button_clear);
        removeDigitButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                String result= resultTextView.getText().toString();
                if(result.length() > 1)
                {
                    String newText = result.substring(0 , result.length() -1); // for delete the text
                    resultTextView.setText(newText);
                }
                else
                {
                    resultTextView.setText(" ");
                }
            }
        });

        clearButton.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                resultTextView.setText(null);
                operation = "";
                LHS = "";
                isDotClicked = false;
                isEqualCLiked = false;
            }
        });
    }


    // علشان انادى على كل ده لازم الفانكشن تكون
    // public + void + parameter(view)
    public void onDigitClick(View view) // polymorphism
    {
        if(view instanceof Button)
        {
            Button button = ((Button) view);

            if(isDotClicked && button.getText().toString().equals("."))
            {
                return;
            }
            if(isEqualCLiked)
            {
                resultTextView.setText(button.getText());
                isEqualCLiked = false;
                isDotClicked = false;
            }
            else
            {
                resultTextView.append(button.getText());
            }
            if(button.getText().toString().equals("."))
            {
                isDotClicked = true;
            }

        }
    }
    // Interface                         // abstract class
    // All abstract functions            // abstract functions
                                          // functions with body

    public void onOperationClick(View view)
    {
        if (view instanceof Button)
        {
            Button operationButton = ((Button) view);
            if (operation.isEmpty())
            {
                if(!resultTextView.getText().toString().isEmpty())
                {
                    LHS = resultTextView.getText().toString();
                    operation = operationButton.getText().toString();
                    resultTextView.setText(null);
                    isDotClicked = false;
                }

            }
            else
            {
                String RHS = resultTextView.getText().toString();
                if(!RHS.isEmpty())
                {
                    LHS = calculate(LHS , operation , RHS);
                    operation = operationButton.getText().toString();
                    resultTextView.setText(null);
                    isDotClicked = false;
                }

            }
        }
    }


    private String calculate(String lhs, String operation, String rhs) // this function to convert string numbers to double numbers
    {
        double LHS = Double.parseDouble(lhs);
        double RHS = Double.parseDouble(rhs);
        double res = 0.0;

        if (operation.equals("+"))
        {
            res = LHS + RHS ;
        }
        else if (operation.equals("-"))
        {
            res = LHS - RHS ;
        }
        else if (operation.equals("*"))
        {
            res = LHS * RHS ;
        }
       else  if (operation.equals("/"))
        {
            if (RHS != 0)
            {
                res = LHS / RHS ;
            }
            else
            {
                return res + "";
            }

        }

        return res + " ";
    }

}
