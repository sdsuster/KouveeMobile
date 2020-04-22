package com.startdown.kouvee.views.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textview.MaterialTextView;
import com.startdown.kouvee.models.user.User;

import java.util.List;

public class UserSpinnerAdapter extends ArrayAdapter<User> {
    // Your sent context
    private Context context;
    // Your custom values for the spinner (User)
    private List<User> values;

    public UserSpinnerAdapter(Context context, int textViewResourceId,
                                  List<User> values) {
        super(context, textViewResourceId, values);
        this.context = context;
        this.values = values;
    }

    @Override
    public int getCount(){
        return values.size();
    }

    @Override
    public User getItem(int position){
        return values.get(position);
    }

    @Override
    public long getItemId(int position){
        return position;
    }


    // And the "magic" goes here
    // This is for the "passive" state of the spinner
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // I created a dynamic TextView here, but you can reference your own  custom layout for each spinner item
        MaterialTextView label = (MaterialTextView) super.getView(position, convertView, parent);
        // Then you can get the current item using the values array (Users array) and the current position
        // You can NOW reference each method you has created in your bean object (User class)
        label.setText(values.get(position).getName() == null? values.get(position).getUsername():values.get(position).getName() );

        // And finally return your dynamic (or custom) view for each spinner item
        return label;
    }

    // And here is when the "chooser" is popped up
    // Normally is the same view, but you can customize it if you want
    @Override
    public View getDropDownView(int position, View convertView,
                                ViewGroup parent) {
        AutoCompleteTextView label = (AutoCompleteTextView) super.getDropDownView(position, convertView, parent);
//        label.setTextColor(Color.BLACK);
        label.setText(values.get(position).getName() == null? values.get(position).getUsername():values.get(position).getName() );

        return label;
    }
}
