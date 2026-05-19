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
import com.chaurasiamarriage.Model.request.GothraModel;
import com.chaurasiamarriage.R;

import java.util.ArrayList;
import java.util.List;

public class GothraAdapter extends RecyclerView.Adapter<GothraAdapter.ViewHolder> implements Filterable {
    Context mcontext;
    private List<GothraModel.GotralistResp>  mList, filterdList;
    FamilyDetailsActivity activity;

    public GothraAdapter(Context mcontext,List<GothraModel.GotralistResp> mList, FamilyDetailsActivity activity) {
        this.mcontext = mcontext;
        this.activity = activity;
        this.filterdList = mList;
        this.mList = mList;
    }

    @NonNull
    @Override
    public GothraAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new GothraAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GothraAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(filterdList.get(holder.getAdapterPosition()).getGotraName());
        holder.mTxtName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                 activity.OnGothraClick(filterdList.get(holder.getAdapterPosition()).getId(),filterdList.get(holder.getAdapterPosition()).getGotraName());
            }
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
                    List<GothraModel.GotralistResp> mFilteredList = new ArrayList<>();
                    for (GothraModel.GotralistResp movie : mList) {
                        if (movie.getGotraName().toLowerCase().contains(charString.toLowerCase())) {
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
                filterdList = (ArrayList<GothraModel.GotralistResp>) filterResults.values;

                notifyDataSetChanged();
            }
        };

    }
}
