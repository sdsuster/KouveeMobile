package com.startdown.kouvee.views;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.squareup.picasso.Picasso;
import com.startdown.kouvee.R;
import com.startdown.kouvee.utils.MyGlideEngine;
import com.startdown.kouvee.utils.PhotoProvider;
import com.zhihu.matisse.Matisse;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.engine.impl.PicassoEngine;

import java.io.File;


public class PhotoUtilityActivity extends AppCompatActivity {


    MaterialButton simpan_BT;
    CardView takePictureCV, openFileCV;
    ImageView imageView;


    Uri selectedImage;

    private final int REQUESTCODE_CHOOSE_PICTURE = 1;
    private final int REQUESTCODE_TAKE_PICTURE = 2;
    public static final String RESPONSE_STR = "response_str";
    public static final String DEFAULT_IMAGE_STR = "default_image";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_picture);

        String s = getIntent().getStringExtra(DEFAULT_IMAGE_STR);

        if(s != null){

            selectedImage = Uri.parse(s);
        }

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                switch (item.getItemId()){
                    case R.id.save:{
                        onSave();
                    }
                }
                return true;
            }
        });
        initView();
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()){
            case R.id.save:{
                onSave();
            }
        }
        return super.onOptionsItemSelected(item);

    }


    @Override
    public void onBackPressed() {
        setResult(RESULT_CANCELED);
        finish();
    }

    private void initView(){

        simpan_BT = findViewById(R.id.buttonAction);
        simpan_BT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onSave();
            }
        });
        imageView = findViewById(R.id.foto);

        if(selectedImage !=null){

//            selectedImage = PhotoProvider.getPhotoUri(new File(selectedImage.getPath()));

            Picasso.get().load(selectedImage).resize(500, 500).
                    centerCrop().into(imageView);
        }



        openFileCV = findViewById(R.id.pilihberkas);
        openFileCV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Matisse.from(PhotoUtilityActivity.this)
                        .choose(MimeType.ofImage())
                        .countable(false)
                        .maxSelectable(1)
                        .gridExpectedSize(getResources().getDimensionPixelSize(R.dimen.grid_expected_size))
                        .restrictOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED)
                        .thumbnailScale(0.85f)
                        .imageEngine(new MyGlideEngine())
                        .forResult(1);
            }
        });

        takePictureCV = findViewById(R.id.take_picture);
        takePictureCV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivityForResult(new Intent(PhotoUtilityActivity.this, CameraActivity.class), REQUESTCODE_TAKE_PICTURE);
            }
        });

    }

    public void onSave(){
        Intent intent = new Intent();
        if(selectedImage == null){
            setResult(RESULT_CANCELED);
            finish();
        }
        intent.putExtra(RESPONSE_STR, selectedImage.getPath());
        setResult(RESULT_OK, intent);
        finish();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        switch (requestCode){
            case REQUESTCODE_TAKE_PICTURE:{
                if (resultCode == RESULT_OK){
                    String path = data.getStringExtra("CameraResult");
                    selectedImage = PhotoProvider.getPhotoUri(new File(path));


                    ContentResolver cr = getContentResolver();
                    cr.notifyChange(selectedImage, null);
                    try {
                        Picasso.get().load(selectedImage).resize(imageView.getWidth(), imageView.getWidth()).centerCrop().into(imageView);
                    } catch (Exception e) {
                        Toast.makeText(this, "Failed to load", Toast.LENGTH_SHORT)
                                .show();
                        Log.e("Camera", e.toString());
                    }
                }
                break;
            }

            case 1:{
                if(resultCode == RESULT_OK){
                    selectedImage = Matisse.obtainResult(data).get(0);

                    String path = getRealFilePath(this, selectedImage);
                    selectedImage = PhotoProvider.getPhotoUri(new File(path));
                    Picasso.get().load(selectedImage).resize(imageView.getWidth(), imageView.getWidth()).centerCrop().into(imageView);
                }
                break;
            }
        }
    }
    public static String getRealFilePath(Context context, Uri uri) {
        if (null == uri) return null;
        final String scheme = uri.getScheme();
        String realPath = null;
        if (scheme == null)
            realPath = uri.getPath();
        else if (ContentResolver.SCHEME_FILE.equals(scheme)) {
            realPath = uri.getPath();
        } else if (ContentResolver.SCHEME_CONTENT.equals(scheme)) {
            Cursor cursor = context.getContentResolver().query(uri,
                    new String[]{MediaStore.Images.ImageColumns.DATA},
                    null, null, null);
            if (null != cursor) {
                if (cursor.moveToFirst()) {
                    int index = cursor.getColumnIndex(MediaStore.Images.ImageColumns.DATA);
                    if (index > -1) {
                        realPath = cursor.getString(index);
                    }
                }
                cursor.close();
            }
        }
        if (TextUtils.isEmpty(realPath)) {
            if (uri != null) {
                String uriString = uri.toString();
                int index = uriString.lastIndexOf("/");
                String imageName = uriString.substring(index);
                File storageDir;

                storageDir = Environment.getExternalStoragePublicDirectory(
                        Environment.DIRECTORY_PICTURES);
                File file = new File(storageDir, imageName);
                if (file.exists()) {
                    realPath = file.getAbsolutePath();
                } else {
                    storageDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
                    File file1 = new File(storageDir, imageName);
                    realPath = file1.getAbsolutePath();
                }
            }
        }
        return realPath;
    }
}
