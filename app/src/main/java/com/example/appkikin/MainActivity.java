package com.example.appkikin;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId()==R.id.sumar)
            Toast.makeText(this, "click en sumar", Toast.LENGTH_SHORT).show();
        if (item.getItemId()==R.id.restar)
            Toast.makeText(this, "click en restar", Toast.LENGTH_SHORT).show();
        if (item.getItemId()==R.id.bien)
            Toast.makeText(this, "click en palomita", Toast.LENGTH_SHORT).show();
        if (item.getItemId()==R.id.mal)
            Toast.makeText(this, "click en tache", Toast.LENGTH_SHORT).show();

        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mainmenu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

    }
}