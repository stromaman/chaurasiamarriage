package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.Model.request.QualificationModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.RegistrationActivity2;


import java.util.List;

public class QualificationSubAdapter extends RecyclerView.Adapter<QualificationSubAdapter.ViewHolder>{
    Context mcontext;
    private List<QualificationModel.QualificationResp.Qualification> services;
    RegistrationActivity2 activity;
    String qual;

    public QualificationSubAdapter(Context mcontext,List<QualificationModel.QualificationResp.Qualification> services, RegistrationActivity2 activity,String qual) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
        this.qual = qual;
    }

    public List<QualificationModel.QualificationResp.Qualification> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public QualificationSubAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new QualificationSubAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QualificationSubAdapter.ViewHolder holder, int position) {
        QualificationModel.QualificationResp.Qualification s = services.get(holder.getAdapterPosition());
        holder.text.setText(s.getQualificationName());
        holder.text.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(qual.equals("Highest Qualification")) {
                    activity.OnQualificationClick(s.getId(), s.getQualificationName());
                }else if (qual.equals("Other Qualification")){
                    activity.OnOtherQualificationClick(s.getId(), s.getQualificationName());
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView text;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            text = itemView.findViewById(R.id.txtDDLName);
        }
    }
}
