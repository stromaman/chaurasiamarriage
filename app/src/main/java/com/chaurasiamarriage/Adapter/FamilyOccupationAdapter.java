package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.UI.Activity.FamilyDetailsActivity;
import com.chaurasiamarriage.Model.request.FamilyOccupationModel;
import com.chaurasiamarriage.R;


import java.util.List;

public class FamilyOccupationAdapter extends RecyclerView.Adapter<FamilyOccupationAdapter.ViewHolder>{
    Context mcontext;
    private List<FamilyOccupationModel.FamilyoccupResp> services;
    FamilyDetailsActivity activity;
    String auth;

    public FamilyOccupationAdapter(Context mcontext,List<FamilyOccupationModel.FamilyoccupResp> services, FamilyDetailsActivity activity, String auth) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
        this.auth = auth;
    }

    public List<FamilyOccupationModel.FamilyoccupResp> getServices(){
        return this.services;
    }

    @NonNull
    @Override
    public FamilyOccupationAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new FamilyOccupationAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FamilyOccupationAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getFamilyoccupationName());
        holder.mTxtName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(auth.equals("father")) {
                     activity.OnFatherOccClick(services.get(holder.getAdapterPosition()).getId(),services.get(holder.getAdapterPosition()).getFamilyoccupationName());
                }else if(auth.equals("mother")){
                     activity.OnMotherOccClick(services.get(holder.getAdapterPosition()).getId(),services.get(holder.getAdapterPosition()).getFamilyoccupationName());
                }else{}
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
