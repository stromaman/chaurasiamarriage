package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.R;


import java.util.List;

public class CheckedListAdapter extends RecyclerView.Adapter<CheckedListAdapter.ViewHolder>{
    Context mcontext;
    private List<String> services;


    public CheckedListAdapter(Context mcontext,List<String> services) {
        this.mcontext = mcontext;
        this.services = services;
    }

    public List<String> getServices(){
        return this.services;
    }

    @NonNull
    @Override
    public CheckedListAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.checked_list, parent, false);
        return new CheckedListAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CheckedListAdapter.ViewHolder holder, int position) {
        holder.textView.setText(services.get(holder.getAdapterPosition()));
    }

    public void addNewRow(String name) {
        if (!services.contains(name)) {
            this.services.add(name);
            notifyDataSetChanged();
        }
    }
    public void remove(int pos, String name) {
        try {
            int i = services.indexOf(name);
            this.services.remove(i);
            notifyDataSetChanged();
        }catch(Exception e){
            Log.d("Exception",e.getLocalizedMessage());
        }
    }

    @Override
    public int getItemCount() {
        if (services.size()!=0){
            return services.size();
        }else {
            return 0;
        }
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView textView;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.txtDDLName);
        }
    }
}
