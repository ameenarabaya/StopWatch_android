package com.example.watch;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import org.w3c.dom.Text;

import java.util.Locale;

//Stopwatch Application
public class MainActivity extends AppCompatActivity {
    String tag="Lecture9";
    //Number of seconds displayed in the stopwatch
    private int seconds=0;
    //is the stopwatch running??
    private boolean running;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(tag, "onCreate()");
        if(savedInstanceState !=null)
        {
            seconds=savedInstanceState.getInt("seconds", 0);
            running=savedInstanceState.getBoolean("running");
        }
        runTimer();
    }

    public void onClickStart(View v){
        running=true;
    }

    public void onClickStop(View v){
        running=false;
    }
    public void onClickReset(View v){
        running=false;
        seconds=0;
    }
    private void runTimer()
    {
        TextView txt = findViewById(R.id.timev);
        Handler handelr = new Handler();
        handelr.post(new Runnable() {
            @Override
            public void run() {
                int hours = seconds/3600;
                int minutes = (seconds%3600)/60;
                int sec = seconds%60;

                String text = String.format(Locale.getDefault(),"%d:%02d:%02d",hours,minutes,sec);
                txt.setText(text);
                if(running)
                    seconds++;
                handelr.postDelayed(this,1000);
            }
        });

    }

    public void onSaveInstanceState(Bundle saveinstantState) {
        super.onSaveInstanceState(saveinstantState);
        saveinstantState.putInt("seconds", seconds);
        saveinstantState.putBoolean("running", running);
        Log.d(tag, "onSaveInstanceState");
    }

}