package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.chaurasiamarriage.UI.Activity.FamilyDetailsActivity;
import com.chaurasiamarriage.Model.request.ChildNumberModel;
import com.chaurasiamarriage.R;

import java.util.List;

public class ChildNoAdapter extends RecyclerView.Adapter<ChildNoAdapter.ViewHolder>{
    Context mcontext;
    private List<ChildNumberModel.ChildnolistResp> services;
    FamilyDetailsActivity activity;
    String auth;

    public ChildNoAdapter(Context mcontext,List<ChildNumberModel.ChildnolistResp> services, FamilyDetailsActivity activity, String auth) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
        this.auth = auth;
    }

    public List<ChildNumberModel.ChildnolistResp> getServices(){
        return this.services;
    }

    @NonNull
    @Override
    public ChildNoAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new ChildNoAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChildNoAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getChildnoName());
        holder.mTxtName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(auth.equals("brother")) {
                    activity.OnBrotherClick(services.get(holder.getAdapterPosition()).getId(),services.get(holder.getAdapterPosition()).getChildnoName());
                }else if(auth.equals("sister")){
                    activity.OnSisterClick(services.get(holder.getAdapterPosition()).getId(),services.get(holder.getAdapterPosition()).getChildnoName());
                }else if(auth.equals("brother of which married")){
                    activity.OnBrotherMarriedClick(services.get(holder.getAdapterPosition()).getId(),services.get(holder.getAdapterPosition()).getChildnoName());
                }else if(auth.equals("sister of which married")){
                    activity.OnSisterMarriedClick(services.get(holder.getAdapterPosition()).getId(),services.get(holder.getAdapterPosition()).getChildnoName());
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
