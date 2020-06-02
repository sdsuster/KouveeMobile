package com.startdown.kouvee.views;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.startdown.kouvee.R;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.Session;
import com.startdown.kouvee.views.fragments.MasterAnimalFragment;
import com.startdown.kouvee.views.fragments.MasterAnimalSizeFragment;
import com.startdown.kouvee.views.fragments.MasterAnimalUserFragment;
import com.startdown.kouvee.views.fragments.MasterMemberFragment;
import com.startdown.kouvee.views.fragments.MasterProductFragment;
import com.startdown.kouvee.views.fragments.MasterAnimalTypeFragment;
import com.startdown.kouvee.views.fragments.MasterServiceFragment;
import com.startdown.kouvee.views.fragments.MasterSupplierFragment;
import com.startdown.kouvee.views.fragments.MasterServicePriceFragment;
import com.startdown.kouvee.views.fragments.ChangePasswordFragment;
import com.startdown.kouvee.views.fragments.ProductTransactionFragment;
import com.startdown.kouvee.views.fragments.ServiceTransactionFragment;


import butterknife.BindView;
import butterknife.ButterKnife;

public class CustomerServiceActivity extends AppCompatActivity {

    @BindView(R.id.bar)
    BottomAppBar bottomAppBar;

    int idIcon = R.drawable.ic_shopping_cart_black_24dp;

    @BindView(R.id.add_fab)
    FloatingActionButton addFab;

    ParentActionHandler fragmentActionHandler;

    Fragment fragment;

    AlertDialog loadingDialog;

    CustomerServiceBottomSheetNavigation customerServiceBottomSheetNavigation = new CustomerServiceBottomSheetNavigation(
            new NavigationView.OnNavigationItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    Fragment fragment = null;
                    switch (item.getItemId()){
                        case R.id.service_transaction:{
                            fragment = new ServiceTransactionFragment();
                            break;
                        }
                        case R.id.product_transaction:{
                            fragment = new ProductTransactionFragment();
                            break;
                        }
                        case R.id.animal:{
                            fragment = new MasterAnimalFragment();
                            break;
                        }
                        case R.id.animal_user:{
                            fragment = new MasterAnimalUserFragment();
                            break;
                        }
                        case R.id.logout:{
                            logout();
                            break;
                        }
                        case R.id.changePassword:{
                            fragment = new ChangePasswordFragment();
                            break;
                        }
                        case R.id.ownerMode:{
                            startActivity(new Intent(CustomerServiceActivity.this, EmployeeActivity.class));
                            finish();
                            break;
                        }
                        case R.id.cMode:{
                            startActivity(new Intent(CustomerServiceActivity.this, UserActivity.class));
                            finish();
                            break;
                        }
                    }
                    if(item.getItemId() == R.id.animal){
                        idIcon = R.drawable.ic_add_black_24dp;
                    }else{
                        idIcon = R.drawable.ic_shopping_cart_black_24dp;
                    }
                    if(fragment != null){
                        getSupportFragmentManager().beginTransaction()
                                .replace(R.id.container, fragment, "parent")
                                .commit();
                        fragmentActionHandler = (ParentActionHandler) fragment;
                        CustomerServiceActivity.this.fragment = fragment;
                    }
                    return true;
                }


            }, R.id.animal

    );



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_service);

        ButterKnife.bind(this);
        initView();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull String name, @NonNull Context context, @NonNull AttributeSet attrs) {
        return super.onCreateView(name, context, attrs);
    }

    private void logout(){
        Session.logout();
        startActivity(new Intent(getApplicationContext(), MainActivity.class));
    }


    private void initView(){
        bottomAppBar.setNavigationOnClickListener(navigationOnClick);
        bottomAppBar.setOnMenuItemClickListener(menuItemClickListener);

        fragment =  new MasterAnimalFragment();
        getSupportFragmentManager().beginTransaction()
                .add(R.id.container, fragment, "parent")
                .commit();
        fragmentActionHandler = (ParentActionHandler) fragment;


        getSupportFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() {
            @Override
            public void onBackStackChanged() {
                if (getSupportFragmentManager().getBackStackEntryCount()==0){
                    bottomAppBar.setFabAlignmentMode(BottomAppBar.FAB_ALIGNMENT_MODE_CENTER);
                    addFab.setImageDrawable(getDrawable(R.drawable.ic_shopping_cart_black_24dp));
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
            customerServiceBottomSheetNavigation.show(getSupportFragmentManager(),
                    customerServiceBottomSheetNavigation.getTag());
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
