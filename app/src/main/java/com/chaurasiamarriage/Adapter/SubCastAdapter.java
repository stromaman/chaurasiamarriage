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

import com.chaurasiamarriage.Model.request.SubCastModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.RegistrationActivity3;


import java.util.ArrayList;
import java.util.List;

public class SubCastAdapter extends RecyclerView.Adapter<SubCastAdapter.ViewHolder> implements Filterable {
    Context context;
    List<SubCastModel.Subcaste> mList, filterdList;
    RegistrationActivity3 activity;

    public SubCastAdapter(Context context, List<SubCastModel.Subcaste> mList, RegistrationActivity3 registerationActivity) {
        this.context = context;
        this.mList = mList;
        activity = registerationActivity;
        this.filterdList = mList;
    }

    @NonNull
    @Override
    public SubCastAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new SubCastAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SubCastAdapter.ViewHolder holder, int position) {
        SubCastModel.Subcaste s = filterdList.get(position);
        holder.mTxtName.setText(s.getSubcasteName());
        holder.itemView.setClickable(true);
        holder.mTxtName.setOnClickListener(view -> {
            activity.OnSubCastClick(s.getId(), s.getSubcasteName());
        });
    }

    @Override
    public int getItemCount() {
        return filterdList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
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
                    List<SubCastModel.Subcaste> mFilteredList = new ArrayList<>();
                    for (SubCastModel.Subcaste movie : mList) {
                        if (movie.getSubcasteName().toLowerCase().contains(charString.toLowerCase())) {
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
                filterdList = (ArrayList<SubCastModel.Subcaste>) filterResults.values;

                notifyDataSetChanged();
            }
        };
    }

}
