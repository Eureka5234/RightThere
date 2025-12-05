package com.example.casper.jnuexperiment2025.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.example.casper.jnuexperiment2025.fragment.BookListFragment;
import com.example.casper.jnuexperiment2025.fragment.WebViewFragment;
import com.example.casper.jnuexperiment2025.fragment.TencentMapFragment; // 改为TencentMapFragment

public class ViewPagerAdapter extends FragmentStateAdapter {

    private static final int TAB_COUNT = 3;

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new BookListFragment();
            case 1:
                return new WebViewFragment();
            case 2:
                return new TencentMapFragment(); // 改为TencentMapFragment
            default:
                return new BookListFragment();
        }
    }

    @Override
    public int getItemCount() {
        return TAB_COUNT;
    }
}