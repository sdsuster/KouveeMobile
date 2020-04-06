package com.startdown.kouvee.views;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.navigation.NavigationView;
import com.squareup.picasso.Picasso;
import com.startdown.kouvee.R;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.Session;

import butterknife.BindView;
import butterknife.ButterKnife;

public class EmployeeBottomSheetNavigation extends BottomSheetDialogFragment {
    private ImageView photoProfile;

    private TextView nameTV;

    private TextView emailTV;

    private NavigationView navigationView;
    NavigationView.OnNavigationItemSelectedListener listener ;
    int checked = 0;

    public EmployeeBottomSheetNavigation(NavigationView.OnNavigationItemSelectedListener listener, int checked){
        this.listener = listener;
        this.checked = checked;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.employee_bottom_sheet_navigation, container, false);
        view.findViewById(R.id.photoProfile);

        bindView(view);
        setProfile();

        return view;
    }

    public void bindView(View view){
        photoProfile = view.findViewById(R.id.photoProfile);
        nameTV = view.findViewById(R.id.nameTV);
        emailTV = view.findViewById(R.id.emailTV);
        navigationView = view.findViewById(R.id.navigation_view);
    }

    public void setProfile(){
        User user = Session.getUser();
        if(user!=null){

            Picasso.get().load(Formatting.getServerImgUrl(user.getPhotoUrl())).into(photoProfile);

            nameTV.setText(user.getName());
            emailTV.setText(user.getEmail());
        }
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                checked = item.getItemId();
                item.setChecked(true);
                listener.onNavigationItemSelected(item);
                dismiss();
                return true;
            }
        });
        navigationView.getMenu().findItem(checked).setChecked(true);
        super.onViewCreated(view, savedInstanceState);
    }
}
