package com.example.weterynarz;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    private ListView list;
    private Button okButton;
    private SeekBar ageProgressBar;
    private TextView ageText;
    private TextView resultText;
    private EditText timeEdit;
    private EditText purposeEdit;
    private EditText nameEdit;

    private int selectedSpecie = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        list = findViewById(R.id.list);
        ageProgressBar = findViewById(R.id.ageProgressBar);
        ageText = findViewById(R.id.ageText);
        okButton = findViewById(R.id.okButton);
        nameEdit = findViewById(R.id.nameEdit);
        purposeEdit = findViewById(R.id.purposeEdit);
        timeEdit = findViewById(R.id.timeEdit);
        resultText = findViewById(R.id.resultText);

        ArrayList<String> animals = new ArrayList<>(
                Arrays.asList("Pies", "Kot", "Świnka morska")
        );

        ArrayAdapter adapter = new ArrayAdapter<String>(this, R.layout.list_view_row, animals);

        list.setAdapter(adapter);

        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if(position == 0)
                    ageProgressBar.setMax(18);
                else if(position == 1)
                    ageProgressBar.setMax(20);
                else if(position == 2)
                    ageProgressBar.setMax(9);

                selectedSpecie = position;
            }
        });

        okButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String specie = animals.get(selectedSpecie);

                resultText.setText("Imię i nazwisko: " + nameEdit.getText() +
                                   ", Gatunek: " + specie +
                                   ", Wiek: " + ageProgressBar.getProgress() +
                                   ", Cel: " + purposeEdit.getText() +
                                   ", Czas: " + timeEdit.getText());
            }
        });

        ageProgressBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                ageText.setText(String.valueOf(progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }
}