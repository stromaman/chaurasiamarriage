package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.UI.Activity.LifestyleActivity;
import com.chaurasiamarriage.Model.request.IsFavBookModel;
import com.chaurasiamarriage.R;


import java.util.List;

public class FavBooksAdapter extends RecyclerView.Adapter<FavBooksAdapter.ViewHolder>{
    Context mcontext;
    private List<IsFavBookModel.FavbookoptResp> services;
    LifestyleActivity activity;


    public FavBooksAdapter(Context mcontext, List<IsFavBookModel.FavbookoptResp> services, LifestyleActivity activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public List<IsFavBookModel.FavbookoptResp> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public FavBooksAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.multiple_list_item, parent, false);
        return new FavBooksAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FavBooksAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getBookName());
        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b){
                    activity.OnFavBooksClick(holder.getAdapterPosition() , services.get(holder.getAdapterPosition()).getBookName(), true);
                }else{
                    activity.OnFavBooksClick(holder.getAdapterPosition() , services.get(holder.getAdapterPosition()).getBookName(), false);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView mTxtName;
        CheckBox checkBox;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            mTxtName = itemView.findViewById(R.id.txtDDLName);
            checkBox = itemView.findViewById(R.id.checkbox);
        }
    }
}
