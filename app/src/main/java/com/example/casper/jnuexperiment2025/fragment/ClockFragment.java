package com.example.casper.jnuexperiment2025.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

import com.example.casper.jnuexperiment2025.R;
import com.example.casper.jnuexperiment2025.view.CustomClockView;

public class ClockFragment extends Fragment {

    private CustomClockView clockView;

    public ClockFragment() {
        // 必需的空构造函数
    }

    public static ClockFragment newInstance() {
        return new ClockFragment();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // 直接返回CustomClockView实例
        clockView = new CustomClockView(getContext());
        return clockView;
    }
}