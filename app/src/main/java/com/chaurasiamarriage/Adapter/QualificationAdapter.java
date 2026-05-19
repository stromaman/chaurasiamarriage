package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.chaurasiamarriage.Model.request.QualificationModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.RegistrationActivity2;


import java.util.List;

public class QualificationAdapter extends RecyclerView.Adapter<QualificationAdapter.ViewHolder> {
    Context mcontext;
    private List<QualificationModel.QualificationResp> services;
    RegistrationActivity2 activity;
    String qual;

    public QualificationAdapter(Context mcontext,List<QualificationModel.QualificationResp> services, RegistrationActivity2 activity, String qual) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
        this.qual = qual;
    }

    public List<QualificationModel.QualificationResp> getServices(){
        return this.services;
    }

    @NonNull
    @Override
    public QualificationAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.qualification_recycler, parent, false);
        return new QualificationAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QualificationAdapter.ViewHolder holder, int position) {
        QualificationModel.QualificationResp s = services.get(holder.getAdapterPosition());
        holder.text.setText(s.getQualificationcatgName());
        try{
            if(services.get(holder.getAdapterPosition()).getQualificationList().size()!=0) {
                com.chaurasiamarriage.Adapter.QualificationSubAdapter Adapter;
                Adapter = new com.chaurasiamarriage.Adapter.QualificationSubAdapter(activity.getApplicationContext(), services.get(holder.getAdapterPosition()).getQualificationList(), activity,qual);
                holder.recyclerView.setHasFixedSize(true);
                holder.recyclerView.setLayoutManager(new LinearLayoutManager(activity.getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                holder.recyclerView.setAdapter(Adapter);
            }
        }catch(Exception ex){
            Log.d("Exception.....ex",ex.getLocalizedMessage());
        }
    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView text;
        RecyclerView recyclerView;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            text = itemView.findViewById(R.id.text);
            recyclerView = itemView.findViewById(R.id.recyclerview);
        }
    }
}
