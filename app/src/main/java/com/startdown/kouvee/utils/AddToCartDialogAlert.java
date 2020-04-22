package com.startdown.kouvee.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ProgressBar;

import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.style.CubeGrid;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;
import com.startdown.kouvee.R;

public class AddToCartDialogAlert {
    private AddToCartDialogAlert(){

    }
    public static AlertDialog create(Activity activity, OnAddToCart onAddToCart, int max, int def){
        Sprite doubleBounce = new CubeGrid();
        AlertDialog.Builder al = new AlertDialog.Builder(activity, R.style.ProgressDialogAlert);

        View dialogView = activity.getLayoutInflater().inflate(R.layout.dialog_total_item, null);
        al.setView(dialogView);
        al.setCancelable(false);
        AlertDialog alertDialog = al.create();
        MaterialButton cancel = dialogView.findViewById(R.id.cancel);
        TextInputLayout total = dialogView.findViewById(R.id.total);
        MaterialButton add = dialogView.findViewById(R.id.add);

        total.getEditText().setText(String.valueOf(def));

        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                alertDialog.cancel();
            }
        });

        total.getEditText().addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                try {
                    if(total.getEditText().getText().toString() == null){
                        add.setEnabled(false);
                        total.setError("Tidak boleh kosong");
                        return;
                    }
                    int a = Integer.parseInt(total.getEditText().getText().toString());
                    if(a > 0){
                        add.setEnabled(true);
                        total.setErrorEnabled(false);
                    }else if(a > max){
                        add.setEnabled(false);
                        total.setError(String.format("Tidak boleh melebihi batas jumlah pemesanan(layanan)/stock(produk): %d", max));

                    }
                    else {
                        add.setEnabled(false);
                        total.setError("Harus lebih dari 0");
                    }
                }catch (Exception e){
                    add.setEnabled(false);
                    total.setError("Inputan tidak valid");
                }

            }
        });

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onAddToCart.onAdd(Integer.parseInt(total.getEditText().getText().toString()));
                alertDialog.dismiss();
            }
        });



        return alertDialog;
    }
}
