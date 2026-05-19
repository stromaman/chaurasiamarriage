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

import com.chaurasiamarriage.UI.Activity.ExploreActivity;
import com.chaurasiamarriage.R;

public class MultiManglikAdapter extends RecyclerView.Adapter<MultiManglikAdapter.ViewHolder>{
    Context mcontext;
    private String[] services;
    ExploreActivity activity;
    String type;


    public MultiManglikAdapter(Context mcontext, String[] services, ExploreActivity activity, String type) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
        this.type = type;
    }

    @NonNull
    @Override
    public MultiManglikAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.multiple_list_item, parent, false);
        return new MultiManglikAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MultiManglikAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services[holder.getAdapterPosition()]);
        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b){
                    if (type.equals("Manglik Status")) {
                        activity.OnManglikClick(holder.getAdapterPosition(), services[holder.getAdapterPosition()], true);
                    }else if (type.equals("Diet")){
                        activity.OnDietClick(holder.getAdapterPosition(), services[holder.getAdapterPosition()], true);
                    }
                }else{
                    if (type.equals("Manglik Status")) {
                        activity.OnManglikClick(holder.getAdapterPosition() , services[holder.getAdapterPosition()], false);
                    }else if (type.equals("Diet")){
                        activity.OnDietClick(holder.getAdapterPosition() , services[holder.getAdapterPosition()], false);
                    }
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return services.length;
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
