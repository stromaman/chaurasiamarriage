package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.UI.Activity.FamilyDetailsActivity;
import com.chaurasiamarriage.Model.response.Area;
import com.chaurasiamarriage.R;


import java.util.ArrayList;
import java.util.List;

public class AreaAdapter2 extends RecyclerView.Adapter<AreaAdapter2.ViewHolder> implements Filterable {
    Context context;
    List<Area> mList, filterdList;
    FamilyDetailsActivity activity;

    public AreaAdapter2(Context context, List<Area> mList, FamilyDetailsActivity registerationActivity) {
        this.context = context;
        this.mList = mList;
        activity = registerationActivity;
        this.filterdList = mList;
    }

    @NonNull
    @Override
    public AreaAdapter2.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new AreaAdapter2.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AreaAdapter2.ViewHolder holder, int position) {
        Area s = filterdList.get(position);
        holder.mTxtName.setText(s.getCityName());
        holder.itemView.setClickable(true);
        holder.mTxtName.setOnClickListener(view -> {
            activity.OnCityClick(s.getId(), s.getCityName());
        });
    }

    @Override
    public int getItemCount() {
        return filterdList.size();
    }


    class ViewHolder extends RecyclerView.ViewHolder {
        TextView mTxtName;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            mTxtName = itemView.findViewById(R.id.txtDDLName);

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
                    List<Area> mFilteredList = new ArrayList<>();
                    for (Area movie : mList) {
                        if (movie.getCityName().toLowerCase().contains(charString.toLowerCase())) {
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
                filterdList = (ArrayList<Area>) filterResults.values;

                notifyDataSetChanged();
            }
        };

    }
}
