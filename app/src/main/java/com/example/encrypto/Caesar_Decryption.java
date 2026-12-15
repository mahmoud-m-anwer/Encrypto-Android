package com.example.encrypto;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class Caesar_Decryption extends AppCompatActivity {

    private EditText inputEditText;
    private EditText keyEditText;
    private Button decryptButton;
    private EditText resultEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_caesar_decryption);

        inputEditText = findViewById(R.id.inputEditText);
        keyEditText = findViewById(R.id.keyEditText);
        decryptButton = findViewById(R.id.DecryptButton);
        resultEditText = findViewById(R.id.resultEditText);
        decryptButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = inputEditText.getText().toString();
                String keyString = keyEditText.getText().toString();
                if (input.isEmpty()) {
                    resultEditText.setText("Input field is empty");
                    return;
                }
                if (keyString.isEmpty()) {
                    resultEditText.setText("Key field is empty");
                    return;
                }
                int key;
                try {
                    key = Integer.parseInt(keyString);
                } catch (NumberFormatException e) {
                    resultEditText.setText("You must enter a number for the key.");
                    return;
                }
                String result = "";
                for (char c : input.toCharArray()) {
                    if (!Character.isLetter(c) && c != ' ') {
                        continue;
                    }
                    char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toCharArray();
                    int index = -1;
                    for (int i = 0; i < alphabet.length; i++) {
                        if (alphabet[i] == Character.toLowerCase(c)) {
                            index = i;
                            break;
                        }
                    }
                    if (index != -1) {
                        int newIndex = (index - key) % 26;
                        if (newIndex < 0) {
                            newIndex += 26;
                        }
                        result += alphabet[newIndex];
                    } else {
                        result += c;
                    }
                }
                resultEditText.setText(result);
            }

        });
    }
}
