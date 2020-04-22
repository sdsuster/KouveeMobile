package com.startdown.kouvee.utils;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Formatting {
    static DateFormat dateFormat = SimpleDateFormat.getDateInstance();


    public static String getServerImgUrl(String path){
        return Configuration.BaseAPI+path.replaceFirst("/", "");
    }
    public static String formatDate(Date date){
        if(date == null) return  "-";
        return  dateFormat.format(date);
    }
}
