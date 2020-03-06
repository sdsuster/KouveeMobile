package com.startdown.kouvee.views;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.sample.SampleContract;
import com.startdown.kouvee.models.people.People;
import com.startdown.kouvee.presenters.SamplePresenter;

import butterknife.BindView;
import butterknife.ButterKnife;

public class MainActivity extends AppCompatActivity implements SampleContract.View {

//    @BindView(R.id.name)
//    TextView name;

    @BindView(R.id.btn_login)
    MaterialButton materialButton;

    SampleContract.Presenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_page);

        ButterKnife.bind(this);
//        new SamplePresenter(this);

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
