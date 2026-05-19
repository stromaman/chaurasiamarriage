package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.chaurasiamarriage.UI.Activity.LifestyleActivity;
import com.chaurasiamarriage.Model.request.IsDressStyleModel;
import com.chaurasiamarriage.R;

import java.util.List;

public class DressStyleAdapter extends RecyclerView.Adapter<DressStyleAdapter.ViewHolder>{

    Context mcontext;
    private List<IsDressStyleModel.DressstyleoptResp> services;
    LifestyleActivity activity;


    public DressStyleAdapter(Context mcontext, List<IsDressStyleModel.DressstyleoptResp> services, LifestyleActivity activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public List<IsDressStyleModel.DressstyleoptResp> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public DressStyleAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.multiple_list_item, parent, false);
        return new DressStyleAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DressStyleAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getDstyleName());
        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b){
                    activity.OnDressstyleClick(holder.getAdapterPosition() , services.get(holder.getAdapterPosition()).getDstyleName(), true);
                }else{
                    activity.OnDressstyleClick(holder.getAdapterPosition() , services.get(holder.getAdapterPosition()).getDstyleName(), false);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView mTxtName;
        CheckBox checkBox;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            mTxtName = itemView.findViewById(R.id.txtDDLName);
            checkBox = itemView.findViewById(R.id.checkbox);
        }
    }
}
