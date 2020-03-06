package com.startdown.kouvee.contracts.sample;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.people.People;

public class SampleContract {
    public interface View extends BaseView<Presenter> {
        void onReady(People people);
    }
    public interface Presenter extends BasePresenter {
        void loadData();
    }
}
