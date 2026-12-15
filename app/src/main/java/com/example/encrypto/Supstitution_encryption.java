package com.example.encrypto;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.List;

public class Supstitution_encryption extends AppCompatActivity {
    private EditText inputEditText;
    private EditText charEditText;
    private EditText newCharEditText;
    private EditText outputEditText;
    private Button encryptButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_supstitution_encryption);

        charEditText = findViewById(R.id.charEditText);
        newCharEditText = findViewById(R.id.newCharEditText);
        outputEditText = findViewById(R.id.outputEditText);
        encryptButton = findViewById(R.id.encryptButton);

        encryptButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = outputEditText.getText().toString().toUpperCase();
                String charToReplace = charEditText.getText().toString().toUpperCase();
                String newChar = newCharEditText.getText().toString().toUpperCase();


                String newMessage = message.replace(charToReplace, newChar);
                outputEditText.setText(newMessage.toUpperCase());
            }
        });
    }
}