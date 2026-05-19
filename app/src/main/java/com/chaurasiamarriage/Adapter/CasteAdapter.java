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

import com.chaurasiamarriage.Model.response.Caste;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.RegistrationActivity3;


import java.util.ArrayList;
import java.util.List;

public class CasteAdapter extends RecyclerView.Adapter<CasteAdapter.ViewHolder> implements Filterable {

    Context context;
    List<Caste> mList, filterdList;
    RegistrationActivity3 activity;

    public CasteAdapter(Context context, List<Caste> mList, RegistrationActivity3 registerationActivity) {
        this.context = context;
        this.mList = mList;
        activity = registerationActivity;
        this.filterdList = mList;
    }
    @NonNull
    @Override
    public CasteAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new CasteAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CasteAdapter.ViewHolder holder, int position) {
        Caste s = filterdList.get(position);
        holder.mTxtName.setText(s.getCasteName());
        holder.itemView.setClickable(true);
        holder.mTxtName.setOnClickListener(view -> {
            activity.OnCastClick(s.getId(), s.getCasteName());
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
                    List<Caste> mFilteredList = new ArrayList<>();
                    for (Caste movie : mList) {
                        if (movie.getCasteName().toLowerCase().contains(charString.toLowerCase())) {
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
                filterdList = (ArrayList<Caste>) filterResults.values;

                notifyDataSetChanged();
            }
        };

    }
}
