package com.example.mykotlinapplication

data class Item(
    val text: String,
    val spinnerValue: String,
    val checked: Boolean
) {
    override fun toString(): String {
        return "$text ($spinnerValue)" + if (checked) " [✓]" else ""
    }
}
