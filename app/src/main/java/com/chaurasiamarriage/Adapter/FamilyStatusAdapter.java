package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.UI.Activity.FamilyDetailsActivity;
import com.chaurasiamarriage.Model.request.FamilyStatusModel;
import com.chaurasiamarriage.R;


import java.util.List;

public class FamilyStatusAdapter extends RecyclerView.Adapter<FamilyStatusAdapter.ViewHolder> {
    Context mcontext;
    private List<FamilyStatusModel.FamilystatusoptResp> services;
    FamilyDetailsActivity activity;

    public FamilyStatusAdapter(Context mcontext,List<FamilyStatusModel.FamilystatusoptResp> services, FamilyDetailsActivity activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public List<FamilyStatusModel.FamilystatusoptResp> getServices(){
        return this.services;
    }

    @NonNull
    @Override
    public FamilyStatusAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new FamilyStatusAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FamilyStatusAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getFamilystatusName());
        holder.mTxtName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                activity.OnStatusClick(services.get(holder.getAdapterPosition()).getId(),services.get(holder.getAdapterPosition()).getFamilystatusName());
            }
        });
    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView mTxtName;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            mTxtName = itemView.findViewById(R.id.txtDDLName);
        }
    }
}
