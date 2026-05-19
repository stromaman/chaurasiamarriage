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
import com.chaurasiamarriage.Model.request.IsFavMusicModel;
import com.chaurasiamarriage.R;


import java.util.List;

public class FavMusicAdapter extends RecyclerView.Adapter<FavMusicAdapter.ViewHolder>{
    Context mcontext;
    private List<IsFavMusicModel.FavmusicoptResp> services;
    LifestyleActivity activity;


    public FavMusicAdapter(Context mcontext, List<IsFavMusicModel.FavmusicoptResp> services, LifestyleActivity activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public List<IsFavMusicModel.FavmusicoptResp> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public FavMusicAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.multiple_list_item, parent, false);
        return new FavMusicAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FavMusicAdapter.ViewHolder holder, int position) {
        holder.mTxtName.setText(services.get(holder.getAdapterPosition()).getMusicName());
        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(b){
                    activity.OnFavMusicClick(holder.getAdapterPosition() , services.get(holder.getAdapterPosition()).getMusicName(), true);
                }else{
                    activity.OnFavMusicClick(holder.getAdapterPosition() , services.get(holder.getAdapterPosition()).getMusicName(), false);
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
