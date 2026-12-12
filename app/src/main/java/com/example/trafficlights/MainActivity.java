package com.example.trafficlights;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private ConstraintLayout myConstraintLayout;
    private TextView myTextView;
   private TextView textViewTimer;
   private Button buttonRed;
   private Button buttonYellow;
   private Button buttonGreen;
   private Button buttonAuto;

   //для авто
   private CountDownTimer countDownTimer;
   private boolean isAutoMode;
   private int autoColorIndex = 0;






    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // инициализация
        myConstraintLayout = findViewById(R.id.root_layout);
        myTextView = findViewById(R.id.textView);
        textViewTimer = findViewById(R.id.textViewTimer);
        buttonRed = findViewById(R.id.button_red);
        buttonYellow = findViewById(R.id.button_yellow);
        buttonGreen = findViewById(R.id.button_green);
        buttonAuto = findViewById(R.id.button_auto);

        buttonYellow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isAutoMode) return;
                myTextView.setText(R.string.yellow);
                myConstraintLayout.setBackgroundColor(
                        ContextCompat.getColor(MainActivity.this, R.color.yellowColor));
            }
        });


        buttonAuto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isAutoMode) {
                    stopAutoMode();
                } else {
                    startAutoMode();
                }
            }
        });
    }


    public void onRedButtonClick(View view){
        if (isAutoMode)
        {
            return;
        }

        myTextView.setText(R.string.red);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.redColor));
    }


    public void onGreenButtonClick(View view){
        if (isAutoMode) return;
        myTextView.setText(R.string.green);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.greenColor));
    }

                //авто

    public void startAutoMode() {
        isAutoMode = true;
        autoColorIndex = 0;

        buttonRed.setAlpha(0.5f);
        buttonYellow.setAlpha(0.5f);
        buttonGreen.setAlpha(0.5f);

        buttonAuto.setText(R.string.stop);
        myConstraintLayout.setBackgroundColor(
                ContextCompat.getColor(this, R.color.grayColor));

        applyAutoColor();
        runTimer();
    }

    private void stopAutoMode() {
        //выкл
        isAutoMode = false;

        // таймер выкл
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        //исхожгый вид кнопок
        buttonRed.setAlpha(1f);
        buttonYellow.setAlpha(1f);
        buttonGreen.setAlpha(1f);
        buttonRed.setBackgroundColor(ContextCompat.getColor(this, R.color.redColor));
        buttonYellow.setBackgroundColor(ContextCompat.getColor(this, R.color.yellowColor));
        buttonGreen.setBackgroundColor(ContextCompat.getColor(this, R.color.greenColor));

        // вернуть исходн вид счетуика
        buttonAuto.setText(R.string.auto);
        myTextView.setText(R.string.red);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.redColor));
        textViewTimer.setText("10");
    }

    private void applyAutoColor() {
        buttonRed.setBackgroundColor(ContextCompat.getColor(this, R.color.grayColor));
        buttonYellow.setBackgroundColor(ContextCompat.getColor(this, R.color.grayColor));
        buttonGreen.setBackgroundColor(ContextCompat.getColor(this, R.color.grayColor));

        switch (autoColorIndex){
            case 0:
                buttonRed.setBackgroundColor(ContextCompat.getColor(this, R.color.redColor));
                myTextView.setText(R.string.red);
                break;

            case 1:
                buttonYellow.setBackgroundColor(ContextCompat.getColor(this, R.color.yellowColor));
                myTextView.setText(R.string.yellow);
                break;


            case 2:
                buttonGreen.setBackgroundColor(ContextCompat.getColor(this, R.color.greenColor));

                myTextView.setText(R.string.green);
                break;
        }
    }

    private void runTimer() {
        countDownTimer = new CountDownTimer(10_000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                textViewTimer.setText(String.valueOf(millisUntilFinished / 1000));
            }
            @Override
            public void onFinish() {
                autoColorIndex = (autoColorIndex + 1) % 3;
                applyAutoColor();
                runTimer();
            }
        }.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) countDownTimer.cancel();
    }
}