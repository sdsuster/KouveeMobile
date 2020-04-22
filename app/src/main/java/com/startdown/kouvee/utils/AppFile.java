package com.startdown.kouvee.utils;

import android.os.Environment;

import java.io.File;

public class AppFile {
    private static String pathToExternalStorage = Environment.getExternalStorageDirectory().toString();
    private static String appDir = "Kouvee";

    private AppFile(){

    }

    public static String getPath(){

        return pathToExternalStorage+"/"+appDir;
    }

    public static File getDir(){

        File appDirectory = new File(pathToExternalStorage + "/" + appDir);

        if (!appDirectory.isDirectory() || !appDirectory.exists()) //Checks if the directory exists
            appDirectory.mkdirs();

        return appDirectory;
    }
}
