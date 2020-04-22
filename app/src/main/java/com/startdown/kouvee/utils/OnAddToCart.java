package com.startdown.kouvee.utils;

public interface OnAddToCart {
    void onAdd(int total);
    default void onCancel(){}
}
