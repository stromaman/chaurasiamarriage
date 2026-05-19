package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.UI.Activity.ExploreActivity;
import com.chaurasiamarriage.Model.request.IncomeRangeModel;
import com.chaurasiamarriage.R;

import java.util.List;

public class MinMaxIncomeAdapter extends RecyclerView.Adapter<MinMaxIncomeAdapter.ViewHolder>{
    Context mcontext;
    private List<IncomeRangeModel.EmployedinResp> services;
    ExploreActivity activity;
    String type;

    public MinMaxIncomeAdapter(Context mcontext,List<IncomeRangeModel.EmployedinResp> services, ExploreActivity activity, String type) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
        this.type = type;
    }

    public List<IncomeRangeModel.EmployedinResp> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public MinMaxIncomeAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new MinMaxIncomeAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MinMaxIncomeAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getIncomerange());
        holder.mTxtName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (type.equals("Min Income")) {
                    activity.OnMinIncomeClick(services.get(holder.getAdapterPosition()).getMaxAmount(),services.get(holder.getAdapterPosition()).getIncomerange());
                }else if (type.equals("Max Income")) {
                    activity.OnMaxIncomeClick(services.get(holder.getAdapterPosition()).getMaxAmount(),services.get(holder.getAdapterPosition()).getIncomerange());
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
