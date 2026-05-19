package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.UI.Activity.ExploreActivity;
import com.chaurasiamarriage.Model.request.HeightModel;
import com.chaurasiamarriage.R;


import java.util.List;

public class MinMaxHeightAdapter extends RecyclerView.Adapter<MinMaxHeightAdapter.ViewHolder>{
    Context mcontext;
    private List<HeightModel.HightlistResp> services;
    ExploreActivity activity;
    String type;

    public MinMaxHeightAdapter(Context mcontext,List<HeightModel.HightlistResp> services, ExploreActivity activity, String type) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
        this.type = type;
    }

    public List<HeightModel.HightlistResp> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public MinMaxHeightAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new MinMaxHeightAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MinMaxHeightAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getHeight());
        holder.mTxtName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (type.equals("Min Height")) {
                    activity.OnMinHeightClick(services.get(holder.getAdapterPosition()).getHightValue(),services.get(holder.getAdapterPosition()).getHeight());
                }else if (type.equals("Max Height")) {
                    activity.OnMaxHeightClick(services.get(holder.getAdapterPosition()).getHightValue(),services.get(holder.getAdapterPosition()).getHeight());
                }else{}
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
