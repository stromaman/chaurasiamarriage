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
import com.chaurasiamarriage.Model.response.Country;
import com.chaurasiamarriage.R;

import java.util.ArrayList;
import java.util.List;

public class CountryAdapter2 extends RecyclerView.Adapter<CountryAdapter2.ViewHolder> implements Filterable {
    Context context;
    List<Country> mList, filterdList;
    FamilyDetailsActivity activity;

    public CountryAdapter2(Context context, List<Country> mList, FamilyDetailsActivity registerationActivity) {
        this.context = context;
        this.mList = mList;
        activity = registerationActivity;
        this.filterdList = mList;
    }

    @NonNull
    @Override
    public CountryAdapter2.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new CountryAdapter2.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CountryAdapter2.ViewHolder holder, int position) {
        Country s = filterdList.get(position);
        holder.mTxtName.setText(s.getCountryName());
        holder.itemView.setClickable(true);
        holder.mTxtName.setOnClickListener(view -> {
            activity.OnCountryClick(s.getId(), s.getCountryName());
        });

    }

    @Override
    public int getItemCount() {
        return filterdList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView mTxtName, mTxtHeaderText;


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
                    List<Country> mFilteredList = new ArrayList<>();
                    for (Country movie : mList) {
                        if (movie.getCountryName().toLowerCase().contains(charString.toLowerCase())) {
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
                filterdList = (ArrayList<Country>) filterResults.values;
                notifyDataSetChanged();
            }
        };

    }
}
