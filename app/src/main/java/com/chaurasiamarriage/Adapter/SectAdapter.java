package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.chaurasiamarriage.Model.response.Sect;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.RegistrationActivity3;

import java.util.List;

public class SectAdapter extends RecyclerView.Adapter<SectAdapter.ViewHolder>{
    Context mcontext;
    private List<Sect> services;
    RegistrationActivity3 activity;

    public SectAdapter(Context mcontext, List<Sect> services, RegistrationActivity3 activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public List<Sect> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public SectAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new SectAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SectAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getSectName());
        holder.mTxtName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                activity.OnSectClick(services.get(holder.getAdapterPosition()).getId(),services.get(holder.getAdapterPosition()).getSectName());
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
