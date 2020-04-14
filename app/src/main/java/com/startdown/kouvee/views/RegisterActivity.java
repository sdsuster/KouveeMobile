package com.startdown.kouvee.views;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;
import com.startdown.kouvee.R;
import com.startdown.kouvee.api.AuthService.AuthService;
import com.startdown.kouvee.api.AuthService.AuthServiceProvider;
import com.startdown.kouvee.contracts.sample.SampleContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.people.People;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.models.user.UserRequest;
import com.startdown.kouvee.utils.Session;

import butterknife.BindView;
import butterknife.ButterKnife;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity implements SampleContract.View {
    @BindView(R.id.user_name)
    TextInputLayout usernameInput;

    @BindView(R.id.email)
    TextInputLayout emailInput;

    @BindView(R.id.password)
    TextInputLayout passwordInput;

    @BindView(R.id.btn_login)
    MaterialButton btnLogin;

    @BindView(R.id.btn_register)
    MaterialButton btnRegister;

    @BindView(R.id.message)
    TextView message;

    SampleContract.Presenter presenter;

    private static AuthService authService = AuthServiceProvider.getService();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register_page);

        ButterKnife.bind(this);
//        new SamplePresenter(this);
        initView();
    }

    private void initView(){
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(RegisterActivity.this, MainActivity.class));
                finish();
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                register(usernameInput.getEditText().getText().toString(),passwordInput.getEditText().getText().toString(),emailInput.getEditText().getText().toString());
            }
        });

        message.setVisibility(View.GONE);
    }

    public void register(String username, String password, String email){
        ProgressDialog pd = new ProgressDialog(RegisterActivity.this,R.style.MyAlertDialogStyle);
        pd.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        pd.setMessage("Loading");
        pd.show();
        authService.register(UserRequest.builder().username(username).password(password).email(email).build())
                .enqueue(new Callback<BaseResponse<User>>() {
                    @Override
                    public void onResponse(Call<BaseResponse<User>> call, Response<BaseResponse<User>> response) {
                        if (response.isSuccessful()){
                            message.setVisibility(View.VISIBLE);
                            message.setTextColor(getResources().getColor(R.color.colorPrimaryDark));
                            message.setText("Berhasil mendaftar sikahkan konfirmasi email anda!");
                            pd.dismiss();
                        } else if (response.code()==409){
                            message.setVisibility(View.VISIBLE);
                            message.setTextColor(Color.RED);
                            message.setText("Email atau username telah digunakan!");
                            pd.dismiss();
                        } else {
                            message.setVisibility(View.VISIBLE);
                            message.setTextColor(Color.RED);
                            message.setText("Terjadi kesalahan");
                            pd.dismiss();
                        }
                    }
                    @Override
                    public void onFailure(Call<BaseResponse<User>> call, Throwable t) {
                        message.setVisibility(View.VISIBLE);
                        message.setTextColor(Color.RED);
                        message.setText(t.getLocalizedMessage());
                        pd.dismiss();
                    }
                });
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
