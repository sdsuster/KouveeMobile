package com.startdown.kouvee.views;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.CameraX;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureConfig;
import androidx.camera.core.Preview;
import androidx.camera.core.PreviewConfig;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.startdown.kouvee.R;
import com.startdown.kouvee.utils.AppFile;

import java.io.File;

public class CameraActivity extends AppCompatActivity {

    private CameraX.LensFacing lensFacing = CameraX.LensFacing.BACK;
    TextureView textureView;
    FloatingActionButton capture;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_camera);
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            // Permission is not granted
            // Should we show an explanation?
            if (ActivityCompat.shouldShowRequestPermissionRationale(this,
                    Manifest.permission.READ_CONTACTS)) {
                // Show an explanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.
            } else {
                // No explanation needed; request the permission
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.CAMERA},
                        23);

                // MY_PERMISSIONS_REQUEST_READ_CONTACTS is an
                // app-defined int constant. The callback method gets the
                // result of the request.
            }

        }


        textureView = findViewById(R.id.texture);
        capture = findViewById(R.id.capture);
        textureView.post(new Runnable() {
            @Override
            public void run() {
                startCamera();
            }
        });
        textureView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View view, int i, int i1, int i2, int i3, int i4, int i5, int i6, int i7) {
                updateTransform();
            }
        });
    }
    private void startCamera(){
        DisplayMetrics metrics = new DisplayMetrics();
        Size size = new Size(metrics.widthPixels, metrics.heightPixels);
        Rational rational = new Rational(metrics.widthPixels, metrics.heightPixels);

        PreviewConfig previewConfig = new PreviewConfig.Builder().setLensFacing(lensFacing).
                setTargetResolution(size).
                setTargetAspectRatio(rational).
                setTargetRotation(getWindowManager().getDefaultDisplay().getRotation()).
                setTargetRotation(textureView.getDisplay().getRotation()).build();
        Preview preview = new Preview(previewConfig);
        preview.setOnPreviewOutputUpdateListener(new Preview.OnPreviewOutputUpdateListener() {
            @Override
            public void onUpdated(Preview.PreviewOutput output) {
                ViewGroup parent = (ViewGroup) textureView.getParent();
                parent.removeView(textureView);
                parent.addView(textureView, 0);
                textureView.setSurfaceTexture(output.getSurfaceTexture());
            }
        });

        final ImageCaptureConfig captureConfig = new ImageCaptureConfig.Builder().setLensFacing(lensFacing).
                setTargetAspectRatio(rational).
                setTargetRotation(textureView.getDisplay().getRotation()).
                setCaptureMode(ImageCapture.CaptureMode.MAX_QUALITY).
                build();

        final ImageCapture imageCapture = new ImageCapture(captureConfig);

        capture.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                File file = new File(AppFile.getDir().getPath()+"/"+System.currentTimeMillis()+".jpg");

                imageCapture.takePicture(file, new ImageCapture.OnImageSavedListener() {
                    @Override
                    public void onImageSaved(@NonNull File file) {

                        Intent intent = new Intent();
                        intent.putExtra("CameraResult", file.getPath());
                        setResult(RESULT_OK, intent);
                        finish();

                    }

                    @Override
                    public void onError(@NonNull ImageCapture.ImageCaptureError imageCaptureError, @NonNull String message, @Nullable Throwable cause) {
                        Toast.makeText(getApplicationContext(), cause.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
            }
        });
//        preview.setOnPreviewOutputUpdateListener(new Preview.OnPreviewOutputUpdateListener() {
//            @Override
//            public void onUpdated(Preview.PreviewOutput output) {
//                textureView.setSurfaceTexture(output.getSurfaceTexture());
//                updateTransform();
//            }
//        });



//        ImageCapture imageCapture = new ImageCapture(previewConfig)
        CameraX.bindToLifecycle(this, preview, imageCapture);

    }

    private void updateTransform() {
        Matrix matrix = new Matrix();
        float centerX = textureView.getWidth() / 2f;
        float centerY = textureView.getHeight() / 2f;

        int rotationDegrees = 0;
        switch (textureView.getDisplay().getRotation()){
            case Surface.ROTATION_0 :
                rotationDegrees = 0;
                break;
            case Surface.ROTATION_90:
                rotationDegrees = 90;
                break;
            case Surface.ROTATION_180:
                rotationDegrees = 180;
                break;
            case Surface.ROTATION_270:
                rotationDegrees = 270;
                break;
        }
        matrix.postRotate(-rotationDegrees, centerX, centerY);
        textureView.setTransform(matrix);
    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("CameraResult", "Canceled");
        setResult(RESULT_CANCELED, intent);
        finish();
    }
}
