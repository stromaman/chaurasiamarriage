package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.chaurasiamarriage.UI.Activity.FamilyDetailsActivity;
import com.chaurasiamarriage.Model.request.FamilyValuesModel;
import com.chaurasiamarriage.R;

import java.util.List;

public class FamilyValuesAdapter extends RecyclerView.Adapter<FamilyValuesAdapter.ViewHolder>{
    Context mcontext;
    private List<FamilyValuesModel.FamilyvalueoptResp> services;
    FamilyDetailsActivity activity;

    public FamilyValuesAdapter(Context mcontext,List<FamilyValuesModel.FamilyvalueoptResp> services, FamilyDetailsActivity activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public List<FamilyValuesModel.FamilyvalueoptResp> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public FamilyValuesAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new FamilyValuesAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FamilyValuesAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getFamilyvalueName());
        holder.mTxtName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                 activity.OnValuesClick(services.get(holder.getAdapterPosition()).getId(),services.get(holder.getAdapterPosition()).getFamilyvalueName());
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
