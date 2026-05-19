package com.chaurasiamarriage.UI.Activity.ui.gallery;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.chaurasiamarriage.Adapter.ViewPageAdapter;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.NavigationActivity;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;


public class GalleryFragment extends Fragment {
    private TabLayout tabLayout;
    private ViewPager2 viewPager2;
    ViewPageAdapter viewPageAdapter;
    private String[] title = new String[]{"About me","Partner preferences"};
    ImageView back;
    TextView name;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_gallery, container, false);
        tabLayout = view.findViewById(R.id.tabLayout);
        viewPager2 = view.findViewById(R.id.viewPager);
        back = view.findViewById(R.id.back);
        name = view.findViewById(R.id.name);

        MyPreferences preferences = new MyPreferences(getContext());
        name.setText(preferences.getFull_name());

        viewPageAdapter = new ViewPageAdapter(GalleryFragment.this);
        viewPager2.setAdapter(viewPageAdapter);

        new TabLayoutMediator(tabLayout,viewPager2,(tab, position) -> tab.setText(title[position])).attach();

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((NavigationActivity) getContext()).onBackPressed();
            }
        });

        return view;
    }

}