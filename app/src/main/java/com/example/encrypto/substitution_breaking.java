package com.example.encrypto;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class substitution_breaking extends AppCompatActivity {

    private EditText inputText;
    private Button breakButton;
    private EditText outputEditText;
    private EditText charEditText;
    private EditText newCharEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_substitution_breaking);

        inputText = findViewById(R.id.input_text);
        breakButton = findViewById(R.id.convert_button);
        outputEditText = findViewById(R.id.outputEditText);
        charEditText = findViewById(R.id.charEditText);
        newCharEditText = findViewById(R.id.newCharEditText);

        breakButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = inputText.getText().toString();
                // Count the frequency of each character in the text
                Map<Character, Integer> freq = new HashMap<>();
                for (char c : text.toCharArray()) {
                    freq.put(c, freq.getOrDefault(c, 0) + 1);
                }

                // Get the most common characters
                List<Character> sortedKeys = new ArrayList<>(freq.keySet());
                Collections.sort(sortedKeys, new Comparator<Character>() {
                    @Override
                    public int compare(Character c1, Character c2) {
                        return freq.get(c2) - freq.get(c1);
                    }
                });
                List<Character> most_common_chars = sortedKeys.subList(0, Math.min(sortedKeys.size(), 7));

                // Replace the most common characters with the letters 'e', 't', 'a', 'o', 'i', 'h', 'n'
                StringBuilder new_text = new StringBuilder();
                for (char c : text.toCharArray()) {
                    if (c == ' ') {
                        new_text.append(c);
                    } else if (most_common_chars.contains(c)) {
                        if (c == most_common_chars.get(0)) {
                            new_text.append('e');
                        } else if (c == most_common_chars.get(1)) {
                            new_text.append('t');
                        } else if (c == most_common_chars.get(2)) {
                            new_text.append('a');
                        } else if (c == most_common_chars.get(3)) {
                            new_text.append('o');
                        } else if (c == most_common_chars.get(4)) {
                            new_text.append('i');
                        } else if (c == most_common_chars.get(5)) {
                            new_text.append('h');
                        } else if (c == most_common_chars.get(6)) {
                            new_text.append('n');
                        }
                    } else {
                        new_text.append(c);
                    }
                }

                outputEditText.setText(new_text.toString());

                String message = outputEditText.getText().toString().toUpperCase();
                String charToReplace = charEditText.getText().toString().toUpperCase();
                String newChar = newCharEditText.getText().toString().toUpperCase();


                String newMessage = message.replace(charToReplace, newChar);
                outputEditText.setText(newMessage.toUpperCase());

            }


        });
    }
}
