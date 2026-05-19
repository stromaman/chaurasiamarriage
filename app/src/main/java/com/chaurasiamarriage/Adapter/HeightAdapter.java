package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.chaurasiamarriage.Model.request.HeightModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.RegisterationActivity;

import java.util.List;

public class HeightAdapter extends RecyclerView.Adapter<HeightAdapter.ViewHolder>  {
    Context mcontext;
    private List<HeightModel.HightlistResp> services;
    RegisterationActivity activity;

    public HeightAdapter(Context mcontext,List<HeightModel.HightlistResp> services, RegisterationActivity activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public List<HeightModel.HightlistResp> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public HeightAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new HeightAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HeightAdapter.ViewHolder holder, int position) {
          holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getHeight());
          holder.mTxtName.setOnClickListener(new View.OnClickListener() {
              @Override
              public void onClick(View view) {
                    activity.OnHeightClick(services.get(holder.getAdapterPosition()).getId(),services.get(holder.getAdapterPosition()).getHeight());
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
