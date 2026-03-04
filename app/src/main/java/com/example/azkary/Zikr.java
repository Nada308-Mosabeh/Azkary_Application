package com.example.azkary;
public class Zikr {
    private final String text;
    private final int repeat;
    public Zikr(String text, int repeat) {
        this.text = text;
        this.repeat = repeat;
    }
    public String getText() {
        return text;
    }
    public int getRepeat() {
        return repeat;
    }
}
