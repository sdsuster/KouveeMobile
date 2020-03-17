package com.startdown.kouvee.utils;

import android.view.Menu;
import android.view.MenuItem;

public interface ParentActionHandler {
    default void onAdd(){}
    default void onSearch(){}
    default public void onMenuClick(MenuItem menuItem){

    }
    default public int customMenu(){
        return 0;
    }
    default boolean isPopAll(){return true;}
}
