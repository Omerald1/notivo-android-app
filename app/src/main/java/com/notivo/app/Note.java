package com.notivo.app;

public class Note {
    private String title;
    private String content;
    private String category;
    private long id;

    public Note(String title, String content, String category) {
        this.title = title;
        this.content = content;
        this.category = category;
        this.id = System.currentTimeMillis();
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}