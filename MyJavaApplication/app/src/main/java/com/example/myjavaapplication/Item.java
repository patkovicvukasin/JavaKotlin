package com.example.myjavaapplication;

public class Item {
    public String text;
    public String spinnerValue;
    public boolean checked;

    public Item(String text, String spinnerValue, boolean checked) {
        this.text = text;
        this.spinnerValue = spinnerValue;
        this.checked = checked;
    }

    @Override
    public String toString() {
        return text + " (" + spinnerValue + ")" + (checked ? " [✓]" : "");
    }
}
