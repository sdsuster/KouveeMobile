package com.startdown.kouvee.views;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.startdown.kouvee.R;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.views.fragments.HistoryFragment;
import com.startdown.kouvee.views.fragments.HomeFragment;
import com.startdown.kouvee.views.fragments.ServiceUserFragment;
import com.startdown.kouvee.views.fragments.ChangeProfilFragment;
import com.startdown.kouvee.views.fragments.MasterAnimalUserFragment;

import butterknife.BindView;
import butterknife.ButterKnife;

public class UserActivity extends AppCompatActivity {

    @BindView(R.id.bottom_navigation)
    BottomNavigationView bottomNavigationView;

    ActionBar toolbar;

    ParentActionHandler fragmentActionHandler;
    Fragment fragment;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        toolbar = getSupportActionBar();
        ButterKnife.bind(this);

        initView();
    }

    private void initView(){
        bottomNavigationView.setOnNavigationItemSelectedListener(navigationItemSelectedListener);

        fragment =  new HomeFragment();
        getSupportFragmentManager().beginTransaction()
                .add(R.id.container, fragment, "parent")
                .commit();
    }

    BottomNavigationView.OnNavigationItemSelectedListener navigationItemSelectedListener =  new BottomNavigationView.OnNavigationItemSelectedListener() {
        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            Fragment fragment = null;
            switch (item.getItemId()){
                case R.id.kouvee:{
                    fragment = new HomeFragment();
                    break;
                }
                case R.id.history_transaction:{
                    fragment = new HistoryFragment();
                    break;
                }
                case R.id.service_customer:{
                    fragment = new ServiceUserFragment();
                case R.id.animal_user:{
                    fragment = new MasterAnimalUserFragment();
                    break;
                }
                case R.id.profile:{
                    fragment = new ChangeProfilFragment();
                    break;
                }
                case R.id.tools:{

                    break;
                }
            }
            if(fragment != null){
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.container, fragment, "parent")
                        .commit();
                UserActivity.this.fragment = fragment;
            }
            return true;
        }
    };

    private void setFragment(Fragment fragment){
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.container, fragment)
                .addToBackStack(null)
                .commit();
    }
}
