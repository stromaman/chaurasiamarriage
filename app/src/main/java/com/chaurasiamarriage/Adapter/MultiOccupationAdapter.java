package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.graphics.Typeface;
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
import com.chaurasiamarriage.Model.response.FilterModel;
import com.chaurasiamarriage.R;


import java.util.ArrayList;
import java.util.List;

public class MultiOccupationAdapter extends RecyclerView.Adapter<MultiOccupationAdapter.ViewHolder> implements Filterable {
    Context context;
    List<FilterModel> mList, filterdList;
    ExploreActivity activity;

    public MultiOccupationAdapter(Context context, List<FilterModel> mList, ExploreActivity registerationActivity) {
        this.context = context;
        this.mList = mList;
        activity = registerationActivity;
        this.filterdList = mList;
    }


    @NonNull
    @Override
    public MultiOccupationAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.multiple_list_item, parent, false);
        return new MultiOccupationAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MultiOccupationAdapter.ViewHolder holder, int position) {
        FilterModel s = filterdList.get(position);
        holder.mTxtName.setText(s.getName());
        holder.itemView.setClickable(true);
        if(s.getSub_id().equals("")){
            holder.mTxtName.setTypeface(null, Typeface. BOLD);
        }
        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b){
                    activity.OnOccupationClick(holder.getAdapterPosition() , s.getName(), true);
                }else{
                    activity.OnOccupationClick(holder.getAdapterPosition() , s.getName(), false);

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
                    List<FilterModel> mFilteredList = new ArrayList<>();
                    for (FilterModel movie : mList) {
                        if (movie.getName().toLowerCase().contains(charString.toLowerCase())) {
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
                filterdList = (ArrayList<FilterModel>) filterResults.values;
                notifyDataSetChanged();
            }
        };

    }
}
