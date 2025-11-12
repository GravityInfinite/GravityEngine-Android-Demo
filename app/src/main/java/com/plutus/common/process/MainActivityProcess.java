package com.plutus.common.process;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.plutus.common.MainActivity;



public class MainActivityProcess extends MainActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    /**
     * 注册turbo平台账号，只调用一次即可
     *
     * @param view
     */
    public void initialize(View view) {
        Toast.makeText(MainActivityProcess.this, "Do not need to initialize in subprocess", Toast.LENGTH_SHORT).show();
    }

    public void clickTest(View view) {
        Intent intent = new Intent(MainActivityProcess.this, ClickTestActivityProcess.class);
        startActivity(intent);
    }

    public void subProcessTest(View view) {
        Toast.makeText(MainActivityProcess.this, "You are already in subprocess", Toast.LENGTH_SHORT).show();
    }

    public String getScreenUrl() {
        return "gravityengine://page/sub_process_main";
    }
}