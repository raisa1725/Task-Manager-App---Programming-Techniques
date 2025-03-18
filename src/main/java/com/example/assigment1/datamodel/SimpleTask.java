package com.example.assigment1.datamodel;

public non-sealed class SimpleTask extends Task {
    private int start;
    private int end;

    public SimpleTask(String name, int start, int end) {
        super(name);
        this.start = start;
        this.end = end;
    }

    // Getters & Setters
    public int getStart() {
        return start;
    }

    public void setStart(int start) {
        this.start = start;
    }

    public int getEnd() {
        return end;
    }

    public void setEnd(int end) {
        this.end = end;
    }

    @Override
    public int estimateDuration() {
        return Math.max(0, end - start);
    }

    @Override
    public String toString() {
        return "SimpleTask: " + name + " (start-" + start + " / end:" + end + ")";
    }
}
