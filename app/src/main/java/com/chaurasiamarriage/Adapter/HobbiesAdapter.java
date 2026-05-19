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
import com.chaurasiamarriage.Model.request.IsHobbiesModel;
import com.chaurasiamarriage.R;


import java.util.List;

public class HobbiesAdapter extends RecyclerView.Adapter<HobbiesAdapter.ViewHolder>{
    Context mcontext;
    private List<IsHobbiesModel.HobbiesoptResp> services;
    LifestyleActivity activity;


    public HobbiesAdapter(Context mcontext, List<IsHobbiesModel.HobbiesoptResp> services, LifestyleActivity activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public List<IsHobbiesModel.HobbiesoptResp> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public HobbiesAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.multiple_list_item, parent, false);
        return new HobbiesAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HobbiesAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getHobbiesName());
        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b){
                    activity.OnHobbiesClick(holder.getAdapterPosition() , services.get(holder.getAdapterPosition()).getHobbiesName(), true);
                }else{
                    activity.OnHobbiesClick(holder.getAdapterPosition() , services.get(holder.getAdapterPosition()).getHobbiesName(), false);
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
