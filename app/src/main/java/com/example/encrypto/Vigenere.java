package com.example.encrypto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class Vigenere extends AppCompatActivity {
    private Button back2;
    private Button encryptButton;
    private Button DecryptionButton;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vigenere);
        back2 = (Button) findViewById(R.id.back2);
        back2.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {

                openMainActivity();
            }
        });
        encryptButton = (Button) findViewById(R.id.Encryption);
        encryptButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                OpenVigenereEncryptionActivity();
            }
        });
        DecryptionButton = (Button) findViewById(R.id.Decryption);
        DecryptionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                OpenVigenerDecryptioneActivity();
            }
        });
    }
    public void openMainActivity() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
    public void OpenVigenereEncryptionActivity(){
        Intent intent = new Intent(this,Vigenere_Encryption.class);
        startActivity(intent);
    }
    public void OpenVigenerDecryptioneActivity(){
        Intent intent = new Intent(this,Vigenere_Decryption.class);
        startActivity(intent);
    }
}