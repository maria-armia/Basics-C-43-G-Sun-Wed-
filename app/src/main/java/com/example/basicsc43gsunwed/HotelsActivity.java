package com.example.basicsc43gsunwed;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
// AppCompat -> activity -> AppcompatActivity

public class HotelsActivity  extends AppCompatActivity
{
    TextView helloWorldText;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) //to show the results on the emulator
    {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_hotels);  // relate between xml and java يربطهم و يخلى ليهم علاقة ببعض
                           // و علشان اغير كونتنت كلمه هالو وورلد هعمل الار كلاس
        // R class --> لو محتاجه اى حاجه من الريسورس res فى الشريط اللى على جنب اعمل ار كلاس هيجيبها سواء صوررة او لون هيجيبها

         //helloWorldText = findViewById(R.id.greeting_text);  // to find the word hello world
                                                            // and call it to change it
       // helloWorldText.setText(" Greeting Android User ... "); // to change it

        // فى حالة انى مش عاوزة اعمل ال textview بتاعت ال xml
        // اعمل اتتريبيوت اسمه وليكن constraintlayout constraintlayoutmain و استدعيها
        // constraintlayoutmain = findviewbyid(R.id.constraintlayoutmain);
        // helloworldtext = new textview(this)
        // helloworldtext.setText("we are testing adding views runtime");
        // constraintlayoutmain.addview(hellowworldtext);


    }
}
