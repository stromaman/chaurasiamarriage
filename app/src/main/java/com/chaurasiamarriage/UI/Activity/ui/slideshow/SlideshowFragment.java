package com.chaurasiamarriage.UI.Activity.ui.slideshow;


import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.ProfileActivity;
import com.skydoves.elasticviews.ElasticButton;

//Search By Profile id
public class SlideshowFragment extends Fragment {
    ElasticButton Search;
    EditText searchTxt;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_slideshow, container, false);
        Search = view.findViewById(R.id.search);
        searchTxt = view.findViewById(R.id.search_txt);

        Search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (searchTxt.getText().toString().length()==0){
                    Toast.makeText(getContext(), "Enter Profile Id", Toast.LENGTH_SHORT).show();
                }else {
                    Intent intent = new Intent(getContext(), ProfileActivity.class);
                    intent.putExtra("word",searchTxt.getText().toString().trim());
                    intent.putExtra("action","send");
                    intent.putExtra("type", "search");
                    startActivity(intent);
                }
            }
        });

        return view;
    }

}