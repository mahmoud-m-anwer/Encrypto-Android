package com.example.encrypto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import java.time.Instant;

public class MainActivity extends AppCompatActivity {
    private Button button1;
    private Button button2;
    private Button button3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        button1 = (Button) findViewById(R.id.button1);
        button1.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                openActivity2_Casear();
            }
        });
        button2 = (Button) findViewById(R.id.button2);
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openActivity_vigenere();
            }
        });
        button3 = (Button) findViewById(R.id.button3);
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openActivity_supstitution();
            }
        });
    }



    public void openActivity2_Casear() {
        Intent intent = new Intent(this, Activity2_Caesar.class);
        startActivity(intent);
    }
    public void openActivity_vigenere() {
        Intent intent = new Intent(this,Vigenere.class);
        startActivity(intent);
    }
    public void openActivity_supstitution() {
        Intent intent = new Intent(this,supstitution.class);
        startActivity(intent);
    }
}
