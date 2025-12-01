package com.arman.digitaltajbih;

import androidx.appcompat.app.AppCompatActivity;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {


     LinearLayout imageall;
     TextView tvcount, textView, textadd;
     Button button1, button2, button3;
     int count = 0;
     MediaPlayer mediaPlayer;
     TextToSpeech textToSpeech;


     //================================================


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvcount = findViewById(R.id.tvcount);
        textView = findViewById(R.id.textview);
        textadd = findViewById(R.id.textadd);
        imageall = findViewById(R.id.imageall);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);



        textToSpeech = new TextToSpeech(getApplicationContext(), new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {

                if (status!=TextToSpeech.ERROR);{

                    textToSpeech.setLanguage(Locale.ENGLISH);
                }

            }
        });


        //=======================================

        // code here

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                mediaPlayer = MediaPlayer.create(MainActivity.this, R.raw.click);

                mediaPlayer.start();

             count++;
             tvcount.setText(""+count);

                textToSpeech.speak(""+tvcount.getText(), TextToSpeech.QUEUE_FLUSH, null);


            }
        });

        // <<<<<<<<<<<< Code Here >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>




      button2.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {

          count--;

          tvcount.setText(""+count);

          mediaPlayer = MediaPlayer.create(MainActivity.this, R.raw.click);

          mediaPlayer.start();

              textToSpeech.speak(""+tvcount.getText(), TextToSpeech.QUEUE_FLUSH, null);

          }
      });


       //<<<<<<<<<<<<<<<<<<<<< button3 >>>>>>>>>> Code Here >>>>>>>>>>>>>>>>>>>

        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

              count = 0;
              tvcount.setText(""+count);

              mediaPlayer = MediaPlayer.create(MainActivity.this, R.raw.click);

              mediaPlayer.start();

                textToSpeech.speak(""+button3.getText(), TextToSpeech.QUEUE_FLUSH, null);


            }
        });







    }




}