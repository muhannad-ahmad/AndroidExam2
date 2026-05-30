package com.example.exam2;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

/**
 * Supplies the three fragments backing the swipeable tabs.
 */
public class ModePagerAdapter extends FragmentStateAdapter {

    private static final int TAB_COUNT = 3;

    public ModePagerAdapter(@NonNull FragmentActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return PageFragment.newInstance(position + 1);
    }

    @Override
    public int getItemCount() {
        return TAB_COUNT;
    }
}
