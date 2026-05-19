package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.UI.Activity.ExploreActivity;
import com.chaurasiamarriage.R;


public class AgeAdapter extends RecyclerView.Adapter<AgeAdapter.ViewHolder>{
    Context mcontext;
    private String[] services;
    ExploreActivity activity;
    String type;

    public AgeAdapter(Context mcontext, String[] services, ExploreActivity activity, String type) {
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
    public AgeAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new AgeAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AgeAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services[holder.getAdapterPosition()] + "Years");
        holder.mTxtName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (type.equals("Min Age")) {
                    activity.OnMinAgeClick("" + holder.getAdapterPosition() + 1, services[holder.getAdapterPosition()]);
                }else if (type.equals("Max Age")) {
                    activity.OnMaxAgeClick("" + holder.getAdapterPosition() + 1, services[holder.getAdapterPosition()]);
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
