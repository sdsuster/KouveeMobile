package com.startdown.kouvee.utils;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.startdown.kouvee.R;


public class MessageBoxDialog extends AlertDialog {
    private final int id_title = R.id.title;
    private final int id_caption = R.id.caption;
    private final int id_button_ok = R.id.button_yes;
    private final int id_button_no = R.id.button_no;
    private final int id_button_divider = R.id.button_divider;
    private final int id_icon = R.id.icon;


    public static final int BUTTON_OK = 1;
    public static final int BUTTON_NO = 2;

    public static int INFORMATION_TYPE = R.drawable.ic_info_24dp;
    public static int WARNING_TYPE = R.drawable.ic_warning_black_24dp;
    public static int ERROR_TYPE = R.drawable.ic_error_24dp;

    private TextView title, caption;
    private Button btnYes, btnNo;
    private View btnDivider;
    private ImageView icon;

    private boolean btn1, btn2;

    private Context context;

    private MessageBoxDialog(Context context) {

        super(context, R.style.RoundedAlertDialog);
        View layout = LayoutInflater.from(context).inflate(R.layout.view_message_box, null);

        title = layout.findViewById(id_title);
        caption = layout.findViewById(id_caption);
        btnYes = layout.findViewById(id_button_ok);
        btnNo = layout.findViewById(id_button_no);
        btnDivider = layout.findViewById(id_button_divider);
        icon = layout.findViewById(id_icon);
        this.context = context;

        setView(layout);
    }

    public static MessageBoxDialog builder(Context context){
        return new MessageBoxDialog(context);
    }

    public static MessageBoxDialog builder(Context context, boolean isModal){
        MessageBoxDialog messageBoxDialog = new MessageBoxDialog(context);
        messageBoxDialog.setCancelable(!isModal);
        return messageBoxDialog;
    }

    public MessageBoxDialog setTitle(String title){
        this.title.setText(title);
        return this;
    }

    public MessageBoxDialog setTitleByResource(int r_title){
        this.title.setText(r_title);
        return this;
    }

    public MessageBoxDialog setMessage(String message){
        this.caption.setText(message);
        return this;
    }

    public MessageBoxDialog setLayoutIcon(int resource){
        this.icon.setImageResource(resource);
        return this;
    }
    public MessageBoxDialog setButton(int buttonType, String caption){
        switch (buttonType){
            case BUTTON_OK:{
                btnYes.setVisibility(View.VISIBLE);
                btnYes.setText(caption);
                btnYes.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dismiss();
                    }
                });
                btn1 = true;
                break;
            }
            case BUTTON_NO:{
                btnNo.setVisibility(View.VISIBLE);
                btn2 = true;
                btnNo.setText(caption);
                btnNo.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dismiss();
                    }
                });
                break;
            }
        }
        if(btn1 && btn2){
            btnDivider.setVisibility(View.VISIBLE);
        }
        return this;
    }

    public MessageBoxDialog setButton(int buttonType, String caption, final View.OnClickListener onClickListener){
        switch (buttonType){
            case BUTTON_OK:{
                btnYes.setVisibility(View.VISIBLE);
                btnYes.setText(caption);
                btnYes.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        onClickListener.onClick(view);
                        dismiss();
                    }
                });
                btn1 = true;
                break;
            }
            case BUTTON_NO:{
                btnNo.setVisibility(View.VISIBLE);
                btn2 = true;
                btnNo.setText(caption);
                btnNo.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        onClickListener.onClick(view);
                        dismiss();
                    }
                });
                break;
            }
        }
        if(btn1 && btn2){
            btnDivider.setVisibility(View.VISIBLE);
        }
        return this;
    }
    public MessageBoxDialog setButton(int buttonType, String caption, final View.OnClickListener onClickListener, int color){
        switch (buttonType){
            case BUTTON_OK:{
                btnYes.setVisibility(View.VISIBLE);
                btnYes.setText(caption);
                btnYes.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        onClickListener.onClick(view);
                        dismiss();
                    }
                });
                btn1 = true;
                btnYes.setTextColor(color);
                break;
            }
            case BUTTON_NO:{
                btnNo.setVisibility(View.VISIBLE);
                btn2 = true;
                btnNo.setText(caption);
                btnNo.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        onClickListener.onClick(view);
                        dismiss();
                    }
                });
                btnNo.setTextColor(color);
                break;
            }
        }
        if(btn1 && btn2){
            btnDivider.setVisibility(View.VISIBLE);
        }
        return this;
    }

    public MessageBoxDialog setOnClickListener(int buttonType, final View.OnClickListener onClickListener){
        switch (buttonType){
            case BUTTON_OK:{
                btnYes.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        onClickListener.onClick(view);
                        dismiss();
                    }
                });
                break;
            }
            case BUTTON_NO:{
                btnNo.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        onClickListener.onClick(view);
                        dismiss();
                    }
                });
                break;
            }
        }
        return this;
    }

    @Override
    public void create() {
        super.create();
    }
}
