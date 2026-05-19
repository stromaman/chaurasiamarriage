package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.Model.request.NotificationModel;
import com.chaurasiamarriage.R;

import java.util.List;


public class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.ViewHolder>{
    private List<NotificationModel.Notify> chatLists;
    private final Context mcontext;


    public NotificationAdapter(List<NotificationModel.Notify> chatLists, Context mcontext) {
        this.chatLists = chatLists;
        this.mcontext = mcontext;
    }

    @NonNull
    @Override
    public NotificationAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new NotificationAdapter.ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.notification_list,null));
    }

    @Override
    public void onBindViewHolder(@NonNull NotificationAdapter.ViewHolder holder, int position) {
        NotificationModel.Notify s = chatLists.get(holder.getAdapterPosition());
        holder.message.setText(s.getMessage());
        holder.time.setText(s.getCreatedAt());

    }
    @Override
    public int getItemCount() {
        return chatLists.size();
    }


    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView message, time;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            message = itemView.findViewById(R.id.message);
            time = itemView.findViewById(R.id.time);
        }
    }
}
