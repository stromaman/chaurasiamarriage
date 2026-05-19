package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.PrivacySettings;


public class UpdateTimingAdapter extends RecyclerView.Adapter<UpdateTimingAdapter.ViewHolder>{
    Context mcontext;
    private String[] services;
    PrivacySettings activity;
    String auth;

    public UpdateTimingAdapter(Context mcontext, String[] services, PrivacySettings activity, String auth) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
        this.auth = auth;
    }

    public String[] getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public UpdateTimingAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new UpdateTimingAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UpdateTimingAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services[holder.getAdapterPosition()]);
        holder.mTxtName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(auth.equals("call From")) {
                    activity.OnCall1Click(""+holder.getAdapterPosition()+1,services[holder.getAdapterPosition()]);
                }else if(auth.equals("call To")) {
                    activity.OnCall2Click(""+holder.getAdapterPosition()+1,services[holder.getAdapterPosition()]);
                }else if(auth.equals("Video call from")) {
                    activity.OnVid1Click(""+holder.getAdapterPosition()+1,services[holder.getAdapterPosition()]);
                }else if(auth.equals("Video call To")) {
                    activity.OnVid2Click(""+holder.getAdapterPosition()+1,services[holder.getAdapterPosition()]);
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
