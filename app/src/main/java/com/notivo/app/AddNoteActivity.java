package com.notivo.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {
    private EditText editTitle, editContent;
    private Spinner spinnerCategory;
    private Button btnSave;
    private long noteId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        initViews();
        setupSpinner();
        loadNoteData();
        setupSaveButton();
    }

    private void initViews() {
        editTitle = findViewById(R.id.edit_title);
        editContent = findViewById(R.id.edit_content);
        spinnerCategory = findViewById(R.id.spinner_category);
        btnSave = findViewById(R.id.btn_save);
    }

    private void setupSpinner() {
        String[] categories = {"personal", "work", "shopping"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, 
            android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);
    }

    private void loadNoteData() {
        Intent intent = getIntent();
        if (intent.hasExtra("note_id")) {
            noteId = intent.getLongExtra("note_id", -1);
            editTitle.setText(intent.getStringExtra("note_title"));
            editContent.setText(intent.getStringExtra("note_content"));
            
            String category = intent.getStringExtra("note_category");
            String[] categories = {"personal", "work", "shopping"};
            for (int i = 0; i < categories.length; i++) {
                if (categories[i].equals(category)) {
                    spinnerCategory.setSelection(i);
                    break;
                }
            }
        }
    }

    private void setupSaveButton() {
        btnSave.setOnClickListener(v -> {
            String title = editTitle.getText().toString().trim();
            String content = editContent.getText().toString().trim();
            String category = spinnerCategory.getSelectedItem().toString();

            if (!title.isEmpty() && !content.isEmpty()) {
                Intent resultIntent = new Intent();
                resultIntent.putExtra("title", title);
                resultIntent.putExtra("content", content);
                resultIntent.putExtra("category", category);
                if (noteId != -1) {
                    resultIntent.putExtra("note_id", noteId);
                }
                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
    }
}