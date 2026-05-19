package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.chaurasiamarriage.UI.Activity.FamilyDetailsActivity;
import com.chaurasiamarriage.Model.request.FamilyTypeModel;
import com.chaurasiamarriage.R;

import java.util.List;

public class FamilyTypeAdapter extends RecyclerView.Adapter<FamilyTypeAdapter.ViewHolder>{
    Context mcontext;
    private List<FamilyTypeModel.FamilytypeoptResp> services;
    FamilyDetailsActivity activity;

    public FamilyTypeAdapter(Context mcontext,List<FamilyTypeModel.FamilytypeoptResp> services, FamilyDetailsActivity activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public List<FamilyTypeModel.FamilytypeoptResp> getServices(){
        return this.services;
    }

    @NonNull
    @Override
    public FamilyTypeAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new FamilyTypeAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FamilyTypeAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getFamilytypeName());
        holder.mTxtName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                 activity.OnTypeClick(services.get(holder.getAdapterPosition()).getId(),services.get(holder.getAdapterPosition()).getFamilytypeName());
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
