package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.UI.Activity.LifestyleActivity;
import com.chaurasiamarriage.R;


public class DietAdapter extends RecyclerView.Adapter<DietAdapter.ViewHolder>{
    Context mcontext;
    private String[] services;
    LifestyleActivity activity;
    String type;

    public DietAdapter(Context mcontext, String[] services, LifestyleActivity activity, String type) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
        this.type = type;
    }

    public String[] getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public DietAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new DietAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DietAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services[holder.getAdapterPosition()]);
        holder.mTxtName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (type.equals("Dietary Habits")) {
                    activity.OnDietClick("" + holder.getAdapterPosition() + 1, services[holder.getAdapterPosition()]);
                }else if (type.equals("Drinking Habits")) {
                    activity.OnDrinkingClick("" + holder.getAdapterPosition() + 1, services[holder.getAdapterPosition()]);
                }else if (type.equals("Smoking Habits")) {
                    activity.OnSmokingClick("" + holder.getAdapterPosition() + 1, services[holder.getAdapterPosition()]);
                }else if (type.equals("Blood Group")) {
                    activity.OnBloodgroupClick("" + holder.getAdapterPosition() + 1, services[holder.getAdapterPosition()]);
                }else{}
            }
        });
    }

    @Override
    public int getItemCount() {
        return services.length;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView mTxtName;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            mTxtName = itemView.findViewById(R.id.txtDDLName);
        }
    }
}
