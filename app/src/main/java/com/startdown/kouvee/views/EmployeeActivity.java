package com.startdown.kouvee.views;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.startdown.kouvee.R;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.views.fragments.MasterAnimalSizeFragment;
import com.startdown.kouvee.views.fragments.MasterMemberFragment;
import com.startdown.kouvee.views.fragments.MasterProductFragment;
import com.startdown.kouvee.views.fragments.MasterAnimalTypeFragment;
import com.startdown.kouvee.views.fragments.MasterServiceFragment;
import com.startdown.kouvee.views.fragments.MasterSupplierFragment;


import butterknife.BindView;
import butterknife.ButterKnife;

public class EmployeeActivity extends AppCompatActivity {

    @BindView(R.id.bar)
    BottomAppBar bottomAppBar;

    @BindView(R.id.add_fab)
    FloatingActionButton addFab;

    ParentActionHandler fragmentActionHandler;

    Fragment fragment;

    EmployeeBottomSheetNavigation employeeBottomSheetNavigation = new EmployeeBottomSheetNavigation(
            new NavigationView.OnNavigationItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    Fragment fragment = null;
                    switch (item.getItemId()){
                        case R.id.animal_size:{
                            fragment = new MasterAnimalSizeFragment();
                            break;
                        }
                        case R.id.product:{
                            fragment = new MasterProductFragment();
                            break;
                        }
                        case R.id.animal_type:{
                            fragment = new MasterAnimalTypeFragment();
                            break;
                        }
                        case R.id.supplier:{
                            fragment = new MasterSupplierFragment();
                            break;
                        }
                        case R.id.service:{
                            fragment = new MasterServiceFragment();
                            break;
                        }
                        case R.id.member:{
                            fragment = new MasterMemberFragment();
                            break;
                        }
                    }
                    if(fragment != null){
                        getSupportFragmentManager().beginTransaction()
                                .replace(R.id.container, fragment, "parent")
                                .commit();
                        fragmentActionHandler = (ParentActionHandler) fragment;
                        EmployeeActivity.this.fragment = fragment;
                    }
                    return true;
                }


            }, R.id.animal_type

    );



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee);

        ButterKnife.bind(this);
        initView();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull String name, @NonNull Context context, @NonNull AttributeSet attrs) {
        return super.onCreateView(name, context, attrs);
    }

    private void initView(){

        bottomAppBar.setNavigationOnClickListener(navigationOnClick);
        bottomAppBar.setOnMenuItemClickListener(menuItemClickListener);

        fragment =  new MasterAnimalSizeFragment();
        fragment =  new MasterAnimalTypeFragment();
        fragment =  new MasterSupplierFragment();
        fragment = new MasterServiceFragment();
        getSupportFragmentManager().beginTransaction()
                .add(R.id.container, fragment, "parent")
                .commit();
        fragmentActionHandler = (ParentActionHandler) fragment;

        fragment = new MasterProductFragment();
        getSupportFragmentManager().beginTransaction()
                .add(R.id.container, fragment, "parent")
                .commit();
        fragmentActionHandler = (ParentActionHandler) fragment;

        getSupportFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() {
            @Override
            public void onBackStackChanged() {
                if (getSupportFragmentManager().getBackStackEntryCount()==0){
                    bottomAppBar.setFabAlignmentMode(BottomAppBar.FAB_ALIGNMENT_MODE_CENTER);
                    addFab.setImageDrawable(getDrawable(R.drawable.ic_add_black_24dp));
                    bottomAppBar.replaceMenu(R.menu.employee_menu);
                }else {
                    bottomAppBar.setFabAlignmentMode(BottomAppBar.FAB_ALIGNMENT_MODE_END);
                    addFab.setImageDrawable(getDrawable(R.drawable.ic_reply_black_24dp));
                    if(fragmentActionHandler.customMenu() != 0){
//                        bottomAppBar.replaceMenu(fragmentActionHandler.customMenu());
                    }else {
                        bottomAppBar.getMenu().clear();
                    }
                }
            }
        });

        addFab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (getSupportFragmentManager().getBackStackEntryCount()==0){

                    fragmentActionHandler.onAdd();
                }else {
                    if(fragmentActionHandler.isPopAll()){
                        getSupportFragmentManager().popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);
                    }else
                        getSupportFragmentManager().popBackStack();
                }
            }
        });
    }


    View.OnClickListener navigationOnClick = new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            employeeBottomSheetNavigation.show(getSupportFragmentManager(),
                    employeeBottomSheetNavigation.getTag());
        }
    };
    Toolbar.OnMenuItemClickListener menuItemClickListener = new Toolbar.OnMenuItemClickListener() {
        @Override
        public boolean onMenuItemClick(MenuItem menuItem) {
            switch (menuItem.getItemId()){
                case R.id.search:{
                    if(fragmentActionHandler != null){
                        fragmentActionHandler.onSearch();
                    }
                    break;
                }
            }
            fragmentActionHandler.onMenuClick(menuItem);
            return true;
        }
    };
}
