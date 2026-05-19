package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.RegistrationActivity3;

public class ChildrenAdapter extends RecyclerView.Adapter<ChildrenAdapter.ViewHolder>{
    Context mcontext;
    private String[] services;
    RegistrationActivity3 activity;

    public ChildrenAdapter(Context mcontext, String[] services, RegistrationActivity3 activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public String[] getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public ChildrenAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new ChildrenAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChildrenAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services[holder.getAdapterPosition()]);
        holder.mTxtName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                activity.OnChildrenClick(""+holder.getAdapterPosition()+1,services[holder.getAdapterPosition()]);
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
