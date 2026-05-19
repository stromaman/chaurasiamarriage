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
import com.chaurasiamarriage.Model.request.IsLanguagesModel;
import com.chaurasiamarriage.R;

import java.util.List;

public class LanguageAdapter extends RecyclerView.Adapter<LanguageAdapter.ViewHolder>{
    Context mcontext;
    private List<IsLanguagesModel.LanguageResp> services;
    LifestyleActivity activity;


    public LanguageAdapter(Context mcontext, List<IsLanguagesModel.LanguageResp> services, LifestyleActivity activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public List<IsLanguagesModel.LanguageResp> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public LanguageAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.multiple_list_item, parent, false);
        return new LanguageAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LanguageAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getMothertongueName());
        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b){
                    activity.OnLanguageClick(holder.getAdapterPosition() , services.get(holder.getAdapterPosition()).getMothertongueName(), true);
                }else{
                    activity.OnLanguageClick(holder.getAdapterPosition() , services.get(holder.getAdapterPosition()).getMothertongueName(), false);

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
