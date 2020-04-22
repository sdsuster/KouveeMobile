package com.startdown.kouvee.views.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Filter;

import com.google.android.material.textview.MaterialTextView;
import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.animal_size.AnimalSize;

import java.util.ArrayList;
import java.util.List;

public class AnimalSpinnerAdapter extends ArrayAdapter<Animal> {
    // Your sent context
    private Context context;
    // Your custom values for the spinner (User)
    private List<Animal> animals;
    private List<Animal> buf;

    public AnimalSpinnerAdapter(Context context, int textViewResourceId,
                                List<Animal> values) {
        super(context, textViewResourceId, values);
        this.context = context;
        this.animals = values;
        this.buf = new ArrayList<>(values);
    }

    @Override
    public int getCount(){
        return animals.size();
    }

    @Override
    public Animal getItem(int position){
        return animals.get(position);
    }

    @Override
    public long getItemId(int position){
        return position;
    }

    @Override
    public Filter getFilter() {
        return nameFilter;
    }

    Filter nameFilter = new Filter() {
        @Override
        public String convertResultToString(Object resultValue) {
            return ((Animal)resultValue).getName();
        }

        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            FilterResults results = new FilterResults();

            if (constraint != null) {
                ArrayList<Animal> suggestions = new ArrayList<Animal>();
                for (Animal customer : buf) {
                    // Note: change the "contains" to "startsWith" if you only want starting matches
                    if (customer.getName().toLowerCase().contains(constraint.toString().toLowerCase())) {
                        suggestions.add(customer);
                    }
                }

                results.values = suggestions;
                results.count = suggestions.size();
            }

            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            clear();
            if (results != null && results.count > 0) {
                // we have filtered results
                addAll((ArrayList<Animal>) results.values);
            } else {
                // no filter, add entire original list back in
                addAll(buf);
            }
            notifyDataSetChanged();
        }
    };


    // And the "magic" goes here
    // This is for the "passive" state of the spinner
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // I created a dynamic TextView here, but you can reference your own  custom layout for each spinner item
        MaterialTextView label = (MaterialTextView) super.getView(position, convertView, parent);
        // Then you can get the current item using the values array (Users array) and the current position
        // You can NOW reference each method you has created in your bean object (User class)
        label.setText(String.format("%s (%s)",animals.get(position).getName(), animals.get(position).getUser() == null? "-":animals.get(position).getUser().getName()));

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
        label.setText(String.format("%s (%s)",animals.get(position).getName(), animals.get(position).getUser() == null? "-":animals.get(position).getUser().getName()));

        return label;
    }
}
