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
import com.chaurasiamarriage.Model.request.IsCuisineModel;
import com.chaurasiamarriage.R;

import java.util.List;

public class CuisineAdapter extends RecyclerView.Adapter<CuisineAdapter.ViewHolder>{
    Context mcontext;
    private List<IsCuisineModel.CuisineoptResp> services;
    LifestyleActivity activity;


    public CuisineAdapter(Context mcontext, List<IsCuisineModel.CuisineoptResp> services, LifestyleActivity activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public List<IsCuisineModel.CuisineoptResp> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public CuisineAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.multiple_list_item, parent, false);
        return new CuisineAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CuisineAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getCuisineName());
        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b){
                    activity.OnCuisineClick(holder.getAdapterPosition() , services.get(holder.getAdapterPosition()).getCuisineName(), true);
                }else{
                    activity.OnCuisineClick(holder.getAdapterPosition() , services.get(holder.getAdapterPosition()).getCuisineName(), false);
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
