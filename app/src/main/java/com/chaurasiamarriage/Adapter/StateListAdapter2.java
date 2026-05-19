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
import com.chaurasiamarriage.Model.response.State;
import com.chaurasiamarriage.R;


import java.util.ArrayList;
import java.util.List;

public class StateListAdapter2 extends RecyclerView.Adapter<StateListAdapter2.ViewHolder> implements Filterable {
    Context context;
    List<State> mList, filterdList;
    FamilyDetailsActivity activity;

    public StateListAdapter2(Context context, List<State> mList, FamilyDetailsActivity registerationActivity) {
        this.context = context;
        this.mList = mList;
        activity = registerationActivity;
        this.filterdList = mList;
    }

    @NonNull
    @Override
    public StateListAdapter2.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new StateListAdapter2.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StateListAdapter2.ViewHolder holder, int position) {
        State s = filterdList.get(position);
        holder.mTxtName.setText(s.getStateName());
        holder.itemView.setClickable(true);
        holder.mTxtName.setOnClickListener(view -> {
            activity.OnStateClick(s.getId(), s.getStateName());
        });

    }

    @Override
    public int getItemCount() {
        return filterdList.size();
    }


    class ViewHolder extends RecyclerView.ViewHolder {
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
                    List<State> mFilteredList = new ArrayList<>();
                    for (State movie : mList) {
                        if (movie.getStateName().toLowerCase().contains(charString.toLowerCase())) {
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
                filterdList = (ArrayList<State>) filterResults.values;
                notifyDataSetChanged();
            }
        };

    }
}
