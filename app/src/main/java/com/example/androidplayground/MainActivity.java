package com.example.androidplayground;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button getStartedButton = findViewById(R.id.get_started_button);
        TextView statusMessage = findViewById(R.id.status_message);

        getStartedButton.setOnClickListener(view ->
                statusMessage.setText(R.string.ready_message));
    }
}
