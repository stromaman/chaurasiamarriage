package com.chaurasiamarriage.Adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;


import com.chaurasiamarriage.UI.Activity.ui.gallery.GalleryFragment;
import com.chaurasiamarriage.UI.Fragment.AboutMeFragment;
import com.chaurasiamarriage.UI.Fragment.PartnerPreferencesFragment;


public class ViewPageAdapter extends FragmentStateAdapter {
    private String[] title = new String[]{"About me","Partner preferences"};
    public ViewPageAdapter(@NonNull GalleryFragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch(position)
        {
            case 0:
                return new AboutMeFragment();
            case 1:
                return new PartnerPreferencesFragment();

        }
        return new AboutMeFragment();
    }

    @Override
    public int getItemCount() {
        return title.length;
    }
}
