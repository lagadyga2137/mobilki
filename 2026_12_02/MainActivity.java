
package com.diva.abababababa;
import android.content.Context;
import android.os.Bundle;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText edit2;
    private Toast toast;
    View.OnClickListener sluchacz = new View.OnClickListener()
    {//nie wiem emulator nie dziala 16gb ramu :c
        @Override
        public void onClick(View view) {

            String text = edit2.getText().toString();
            if (text.trim().isEmpty()) {
                return;
            }

            if (toast != null) {
                toast.cancel();
            }
            toast = Toast.makeText(MainActivity.this, text, Toast.LENGTH_SHORT);
            toast.show();
        }
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Button btn2 = findViewById(R.id.b2);
        btn2.setOnClickListener(sluchacz);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void btn1(View view){
        System.out.println("XDDDDDDDD");
        TextView text = findViewById(R.id.text1);
        EditText edit = findViewById(R.id.t1);
        text.setText(edit.getText());
    }
}