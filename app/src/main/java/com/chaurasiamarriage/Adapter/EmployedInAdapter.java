package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.Model.request.EmployedInListModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.RegistrationActivity2;


import java.util.ArrayList;
import java.util.List;

public class EmployedInAdapter extends RecyclerView.Adapter<EmployedInAdapter.ViewHolder> implements Filterable {
    Context mcontext;
    private List<EmployedInListModel.EmployedinResp> services,  filterdList;
    RegistrationActivity2 activity;

    public EmployedInAdapter(Context mcontext,List<EmployedInListModel.EmployedinResp> services, RegistrationActivity2 activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
        this.filterdList = services;
    }

    public List<EmployedInListModel.EmployedinResp> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public EmployedInAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ddl_list_item, parent, false);
        return new EmployedInAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EmployedInAdapter.ViewHolder holder, int position) {
        EmployedInListModel.EmployedinResp s = filterdList.get(holder.getAdapterPosition());
        holder.text.setText(s.getEmployedcatgName());
        holder.text.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                 activity.OnEmployedInClick(s.getId(), s.getEmployedcatgName());
            }
        });
    }

    @Override
    public int getItemCount() {
        return filterdList.size();
    }



    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView text;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            text = itemView.findViewById(R.id.txtDDLName);
        }
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence charSequence) {
                String charString = charSequence.toString();
                if (charString.isEmpty()) {
                    filterdList = services;
                } else {
                    List<EmployedInListModel.EmployedinResp> mFilteredList = new ArrayList<>();
                    for (EmployedInListModel.EmployedinResp movie : services) {
                        if (movie.getEmployedcatgName().toLowerCase().contains(charString.toLowerCase())) {
                            mFilteredList.add(movie);
                        }
                    }
                    filterdList = mFilteredList;
                }

                FilterResults filterResults = new FilterResults();
                filterResults.values = filterdList;
                return filterResults;
            }

            @Override
            protected void publishResults(CharSequence charSequence, FilterResults filterResults) {
                filterdList = (ArrayList<EmployedInListModel.EmployedinResp>) filterResults.values;

                notifyDataSetChanged();
            }
        };

    }
}
