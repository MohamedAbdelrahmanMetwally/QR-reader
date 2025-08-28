package com.example.qrreader.Main.view_model;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class MainViewModel extends ViewModel {
    private MutableLiveData<String> qrResult = new MutableLiveData<>();
    private MutableLiveData<Boolean> isUrl = new MutableLiveData<>(false);
    public MainViewModel(){}
    public MutableLiveData<String> getQrResult() {
        return qrResult;
    }
    public MutableLiveData<Boolean> getIsUrl() {
        return isUrl;
    }
    public void setIsUrl(boolean isUrl) {
        this.isUrl = isUrl;
    }
    public void setQrResult(String qrResult) {
        this.qrResult.setValue(qrResult);
    }
}
