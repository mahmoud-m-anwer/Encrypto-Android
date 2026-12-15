package com.example.encrypto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class supstitution extends AppCompatActivity {
    private Button back1;
    private Button DecryptionButton;
    private Button Breaking;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_supstitution);
        back1 = (Button) findViewById(R.id.back1);
        back1.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {

                openMainActivity();
            }
        });
        DecryptionButton = (Button) findViewById(R.id.Encryption);
        DecryptionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openEncryptionActivity();
            }
        });
        Breaking = (Button) findViewById(R.id.Breaking);
        Breaking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openBreakingActivity();
            }
        });
    }


    public void openMainActivity() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
    public void openEncryptionActivity(){
        Intent intent = new Intent(this,Supstitution_encryption.class);
        startActivity(intent);
    }
    public void openBreakingActivity(){
        Intent intent = new Intent(this,substitution_breaking.class);
        startActivity(intent);
    }
}