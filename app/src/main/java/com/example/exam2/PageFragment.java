package com.example.exam2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/**
 * Simple page that displays which tab it belongs to.
 */
public class PageFragment extends Fragment {

    private static final String ARG_PAGE = "arg_page";

    public static PageFragment newInstance(int page) {
        PageFragment fragment = new PageFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_PAGE, page);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_page, container, false);
        TextView pageText = root.findViewById(R.id.pageText);

        int page = getArguments() != null ? getArguments().getInt(ARG_PAGE, 1) : 1;
        String[] names = {
                getString(R.string.tab_first),
                getString(R.string.tab_second),
                getString(R.string.tab_third)
        };
        pageText.setText(getString(R.string.page_label, names[page - 1]));
        return root;
    }
}
