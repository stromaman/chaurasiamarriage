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

import com.chaurasiamarriage.Model.request.IncomeRangeModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.RegistrationActivity2;


import java.util.ArrayList;
import java.util.List;

public class IncomeAdapter extends RecyclerView.Adapter<IncomeAdapter.ViewHolder> implements Filterable {
    Context context;
    List<IncomeRangeModel.EmployedinResp> mList, filterdList;
    RegistrationActivity2 activity;

    public IncomeAdapter(Context context, List<IncomeRangeModel.EmployedinResp> mList, RegistrationActivity2 activity) {
        this.context = context;
        this.mList = mList;
        this.activity = activity;
        this.filterdList = mList;
    }

    @NonNull
    @Override
    public IncomeAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new IncomeAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull IncomeAdapter.ViewHolder holder, int position) {
        IncomeRangeModel.EmployedinResp s = filterdList.get(position);
        holder.mTxtName.setText(s.getIncomerange());
        holder.itemView.setClickable(true);
        holder.mTxtName.setOnClickListener(view -> {
            activity.OnIncomeClick(s.getMaxAmount(), s.getIncomerange());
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
                    List<IncomeRangeModel.EmployedinResp> mFilteredList = new ArrayList<>();
                    for (IncomeRangeModel.EmployedinResp movie : mList) {
                        if (movie.getIncomerange().toLowerCase().contains(charString.toLowerCase())) {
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
                filterdList = (ArrayList<IncomeRangeModel.EmployedinResp>) filterResults.values;

                notifyDataSetChanged();
            }
        };
    }
}
