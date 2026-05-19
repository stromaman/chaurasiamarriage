package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.chaurasiamarriage.Firebase.OnlineUsersList2;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.chat.Chat;
import com.squareup.picasso.Picasso;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class OnlineAdapter2 extends RecyclerView.Adapter<OnlineAdapter2.ViewHolder> {
    private List<OnlineUsersList2> chatLists;
    private final Context mcontext;


    public OnlineAdapter2(List<OnlineUsersList2> chatLists, Context mcontext) {
        this.chatLists = chatLists;
        this.mcontext = mcontext;
    }

    @NonNull
    @Override
    public OnlineAdapter2.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new OnlineAdapter2.ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.online_list2,null));
    }

    @Override
    public void onBindViewHolder(@NonNull OnlineAdapter2.ViewHolder holder, int position) {
        OnlineUsersList2 s = chatLists.get(holder.getAdapterPosition());
        Picasso.get().load(chatLists.get(holder.getAdapterPosition()).getPic()).fit().centerCrop()
                .placeholder(R.drawable.blank)
                .error(R.drawable.blank)
                .into(holder.image);

        holder.lastMessage.setVisibility(View.GONE);

        holder.chat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(mcontext, Chat.class);
                intent.putExtra("user_id",s.getId());
                intent.putExtra("mobile",s.getMobile());
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                mcontext.startActivity(intent);
            }
        });

        if(s.getName_visiblity().equals("1")||s.getName_visiblity().equals("3")){
            holder.name.setText(s.getName()+"("+s.getEpin()+")");
        }else{
            holder.name.setText(s.getEpin());
        }
    }
    @Override
    public int getItemCount() {
        return chatLists.size();
    }

    public void updateOnlineList(List<OnlineUsersList2> chatLists){
        this.chatLists = chatLists;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        CircleImageView image;
        TextView name, lastMessage;
        LinearLayout chat;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            name = itemView.findViewById(R.id.name);
            lastMessage = itemView.findViewById(R.id.last_message);
            chat = itemView.findViewById(R.id.chatView);
        }
    }
}
