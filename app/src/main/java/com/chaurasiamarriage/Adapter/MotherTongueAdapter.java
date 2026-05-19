package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.chaurasiamarriage.Model.response.FilterModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.RegistrationActivity3;

import java.util.ArrayList;
import java.util.List;

public class MotherTongueAdapter extends RecyclerView.Adapter<MotherTongueAdapter.ViewHolder> implements Filterable {
    Context context;
    List<FilterModel> mList, filterdList;
    RegistrationActivity3 activity;

    public MotherTongueAdapter(Context context, List<FilterModel> mList, RegistrationActivity3 registerationActivity) {
        this.context = context;
        this.mList = mList;
        activity = registerationActivity;
        this.filterdList = mList;
    }



    @NonNull
    @Override
    public MotherTongueAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new MotherTongueAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MotherTongueAdapter.ViewHolder holder, int position) {
        FilterModel s = filterdList.get(position);
        if(s.getSub_id().equals("")){
            holder.mTxtName.setTypeface(null, Typeface. BOLD);
            holder.v.setVisibility(View.GONE);
        }
        holder.mTxtName.setText(s.getName());
        holder.mTxtName.setOnClickListener(view -> {
            if(!s.getSub_id().equals("")) {
                activity.OnMotherTongueClick(s.getSub_id(), s.getName());
                Log.d("Click",""+s.getName());
            }
        });
    }

    @Override
    public int getItemCount() {
        return filterdList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView mTxtName;
        View v;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            mTxtName = itemView.findViewById(R.id.txtDDLName);
            v = itemView.findViewById(R.id.view);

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
                            if(movie.getType().equals("child")) {
                                mFilteredList.add(movie);
                            }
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
