package com.plutus.common.process;

import android.os.Bundle;

import androidx.appcompat.widget.Toolbar;

import com.plutus.common.ClickTestActivity;
import com.plutus.common.R;

public class ClickTestActivityProcess extends ClickTestActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    protected void setSupportActionBar() {
        //子进程不需要setSupportActionBar
    }


    @Override
    public String getScreenUrl() {
        return "gravityengine://page/sub_process_click";
    }

}