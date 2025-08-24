package com.notivo.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
// java.util.stream.Collectors import'u kaldırıldı

public class MainActivity extends AppCompatActivity implements NotesAdapter.OnNoteClickListener {
    private RecyclerView recyclerView;
    private NotesAdapter adapter;
    private List<Note> allNotes;
    private List<Note> filteredNotes;
    private String currentCategory = "all";
    
    private Button tabAll, tabPersonal, tabWork, tabShopping;
    private ImageButton btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupRecyclerView();
        setupTabs();
        loadSampleNotes();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recycler_notes);
        tabAll = findViewById(R.id.tab_all);
        tabPersonal = findViewById(R.id.tab_personal);
        tabWork = findViewById(R.id.tab_work);
        tabShopping = findViewById(R.id.tab_shopping);
        btnAdd = findViewById(R.id.btn_add);

        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddNoteActivity.class);
            startActivityForResult(intent, 1);
        });
    }

    private void setupRecyclerView() {
        allNotes = new ArrayList<>();
        filteredNotes = new ArrayList<>();
        adapter = new NotesAdapter(filteredNotes, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private void setupTabs() {
        tabAll.setOnClickListener(v -> filterNotes("all"));
        tabPersonal.setOnClickListener(v -> filterNotes("personal"));
        tabWork.setOnClickListener(v -> filterNotes("work"));
        tabShopping.setOnClickListener(v -> filterNotes("shopping"));
    }

    private void filterNotes(String category) {
        currentCategory = category;
        updateTabSelection();
        
        if (category.equals("all")) {
            filteredNotes.clear();
            filteredNotes.addAll(allNotes);
        } else {
            filteredNotes.clear();
            for (Note note : allNotes) {
                if (note.getCategory().equals(category)) {
                    filteredNotes.add(note);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }

    private void updateTabSelection() {
        tabAll.setSelected(currentCategory.equals("all"));
        tabPersonal.setSelected(currentCategory.equals("personal"));
        tabWork.setSelected(currentCategory.equals("work"));
        tabShopping.setSelected(currentCategory.equals("shopping"));
    }

    private void loadSampleNotes() {
        allNotes.add(new Note("Alışveriş Listesi", "Süt, ekmek, yumurta almayı unutma", "shopping"));
        allNotes.add(new Note("Toplantı Notları", "Pazartesi saat 14:00'te proje toplantısı", "work"));
        allNotes.add(new Note("Kişisel Hedefler", "Bu ay 3 kitap okumayı hedefliyorum", "personal"));
        allNotes.add(new Note("İş Görevleri", "Raporu tamamla ve sunuma hazırlan", "work"));
        
        filterNotes("all");
    }

    @Override
    public void onNoteClick(Note note) {
        Intent intent = new Intent(this, AddNoteActivity.class);
        intent.putExtra("note_id", note.getId());
        intent.putExtra("note_title", note.getTitle());
        intent.putExtra("note_content", note.getContent());
        intent.putExtra("note_category", note.getCategory());
        startActivityForResult(intent, 2);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            String title = data.getStringExtra("title");
            String content = data.getStringExtra("content");
            String category = data.getStringExtra("category");
            
            if (requestCode == 1) { // New note
                allNotes.add(new Note(title, content, category));
            } else if (requestCode == 2) { // Edit note
                long noteId = data.getLongExtra("note_id", -1);
                for (Note note : allNotes) {
                    if (note.getId() == noteId) {
                        note.setTitle(title);
                        note.setContent(content);
                        note.setCategory(category);
                        break;
                    }
                }
            }
            filterNotes(currentCategory);
        }
    }
}