package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.UI.Activity.ExploreActivity;
import com.chaurasiamarriage.Model.request.IsLanguagesModel;
import com.chaurasiamarriage.R;


import java.util.ArrayList;
import java.util.List;

public class MultilanguageAdapter extends RecyclerView.Adapter<MultilanguageAdapter.ViewHolder> implements Filterable {
    Context context;
    List<IsLanguagesModel.LanguageResp> mList, filterdList;
    ExploreActivity activity;

    public MultilanguageAdapter(Context context, List<IsLanguagesModel.LanguageResp> mList, ExploreActivity registerationActivity) {
        this.context = context;
        this.mList = mList;
        activity = registerationActivity;
        this.filterdList = mList;
    }


    @NonNull
    @Override
    public MultilanguageAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.multiple_list_item, parent, false);
        return new MultilanguageAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MultilanguageAdapter.ViewHolder holder, int position) {
        IsLanguagesModel.LanguageResp s = filterdList.get(position);
        holder.mTxtName.setText(s.getMothertongueName());
        holder.itemView.setClickable(true);
        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b){
                    activity.OnLanguageClick(holder.getAdapterPosition() , s.getMothertongueName(), true);
                }else{
                    activity.OnLanguageClick(holder.getAdapterPosition() , s.getMothertongueName(), false);

                }
            }
        });

    }

    @Override
    public int getItemCount() {
        return filterdList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView mTxtName;
        CheckBox checkBox;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            mTxtName = itemView.findViewById(R.id.txtDDLName);
            checkBox = itemView.findViewById(R.id.checkbox);
        }
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence charSequence) {
                String charString = charSequence.toString();
                if (charString.isEmpty()) {
                    filterdList = mList;
                } else {
                    List<IsLanguagesModel.LanguageResp> mFilteredList = new ArrayList<>();
                    for (IsLanguagesModel.LanguageResp movie : mList) {
                        if (movie.getMothertongueName().toLowerCase().contains(charString.toLowerCase())) {
                            mFilteredList.add(movie);
                        }
                    }
                    filterdList = mFilteredList;
                }

                FilterResults filterResults = new FilterResults();
                filterResults.values = filterdList;
                return filterResults;
            }

            @Override
            protected void publishResults(CharSequence charSequence, FilterResults filterResults) {
                filterdList = (ArrayList<IsLanguagesModel.LanguageResp>) filterResults.values;
                notifyDataSetChanged();
            }
        };

    }
}
