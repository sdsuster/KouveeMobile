package com.startdown.kouvee.views;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.sample.SampleContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.people.People;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.utils.Session;

import butterknife.BindView;
import butterknife.ButterKnife;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity implements SampleContract.View {

    @BindView(R.id.user_name)
    TextInputLayout usernameInput;

    @BindView(R.id.password)
    TextInputLayout passwordInput;

    @BindView(R.id.btn_login)
    MaterialButton materialButton;

    @BindView(R.id.btn_register)
    MaterialButton btnRegister;

    @BindView(R.id.message)
    TextView message;

    SampleContract.Presenter presenter;

    Callback loginRefreshCallback =new Callback<BaseResponse<User>>() {
        @Override
        public void onResponse(Call<BaseResponse<User>> call, Response<BaseResponse<User>> response) {

//            startActivity(new Intent(MainActivity.this, CustomerServiceActivity.class));
//            finish();
            if (response.isSuccessful()){
                if(response.body().getData().getRole().isOwner() || response.body().getData().getRole().isOwner() || response.body().getData().getRole().isCustomerService() || response.body().getData().getRole().isCashier()){
                    startActivity(new Intent(MainActivity.this, CustomerServiceActivity.class));
                    finish();
                }else{
                    startActivity(new Intent(MainActivity.this, UserActivity.class));
                    finish();
                }
            }else if(response.code()==401){
                message.setVisibility(View.VISIBLE);
                message.setTextColor(Color.RED);
                message.setText("Email Anda belum terverifikasi. Mohon lakukan verifikasi!");
            }else if(response.code()==404){
                message.setVisibility(View.VISIBLE);
                message.setTextColor(Color.RED);
                message.setText("Username atau password Anda salah!");
            }
        }

        @Override
        public void onFailure(Call<BaseResponse<User>> call, Throwable t) {
            t.printStackTrace();
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_page);

        ButterKnife.bind(this);
        Session.init(this);
//        new SamplePresenter(this);
        initView();
    }

    private void initView(){

        if (Session.isSignedIn()){
            Session.refresh(loginRefreshCallback);
        }

        materialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String username = usernameInput.getEditText().getText().toString();
                String password = passwordInput.getEditText().getText().toString();

                Session.login(username, password, loginRefreshCallback);
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, RegisterActivity.class));
                finish();
            }
        });

        message.setVisibility(View.GONE);
    }

    @Override
    protected void onResume() {
        super.onResume();

        if(presenter != null){
            presenter.loadData();
        }

    }

    @Override
    public void onReady(People people) {
//        name.setText(people.getName());
    }

    @Override
    public void setPresenter(SampleContract.Presenter presenter) {
        this.presenter = presenter;
    }
}
