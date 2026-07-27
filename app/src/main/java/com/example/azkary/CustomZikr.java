package com.example.azkary;

public class CustomZikr {

    private int id;
    private String title;
    private String content;
    private int repeatCount;

    public CustomZikr(
            int id,
            String title,
            String content,
            int repeatCount
    ) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.repeatCount = repeatCount;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public int getRepeatCount() {
        return repeatCount;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setRepeatCount(int repeatCount) {
        this.repeatCount = repeatCount;
    }
}