package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.chaurasiamarriage.Model.response.Horoscopeoption;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.RegistrationActivity3;

import java.util.List;

public class HoroscopeAdapter extends RecyclerView.Adapter<HoroscopeAdapter.ViewHolder> {
    Context mcontext;
    private List<Horoscopeoption> services;
    RegistrationActivity3 activity;

    public HoroscopeAdapter(Context mcontext,List<Horoscopeoption> services, RegistrationActivity3 activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public List<Horoscopeoption> getServices(){
        return this.services;
    }

    @NonNull
    @Override
    public HoroscopeAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new HoroscopeAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HoroscopeAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getHoroscopeoptionName());
        holder.mTxtName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                activity.OnHoroscopeClick(services.get(holder.getAdapterPosition()).getId(),services.get(holder.getAdapterPosition()).getHoroscopeoptionName());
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
