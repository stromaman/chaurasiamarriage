package com.chaurasiamarriage.chat;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;


import com.chaurasiamarriage.R;
import com.squareup.picasso.Picasso;

import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ViewHolder> {

    private  List<ChatList> chatLists;
    private final Context context;
    String userMobile;
    Chat activity;

    public ChatAdapter(List<ChatList> chatLists, Context context, String userMobile, Chat activity) {
        this.chatLists = chatLists;
        this.context = context;
        this.userMobile = userMobile;
        this.activity = activity;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.chat_adapter_layout,null));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ChatList list2 = chatLists.get(holder.getAdapterPosition());

        String url = list2.getMessage().replace("img:","");
        if (list2.getMessage().contains("img:")){
            holder.textLayout.setVisibility(View.GONE);
            holder.imageLayout.setVisibility(View.VISIBLE);
            if (list2.getMobile().equals(userMobile)) {
                holder.myCard.setVisibility(View.VISIBLE);
                holder.oppoCard.setVisibility(View.GONE);

                Picasso.get().load(url).fit().centerCrop()
                        .into(holder.myImage);
                holder.myImgTime.setText(list2.getTime());
            } else {
                holder.myCard.setVisibility(View.GONE);
                holder.oppoCard.setVisibility(View.VISIBLE);

                Picasso.get().load(url).fit().centerCrop()
                        .into(holder.oppoImage);
                holder.oppoImgTime.setText(list2.getTime());
            }
        }else {
            holder.textLayout.setVisibility(View.VISIBLE);
            holder.imageLayout.setVisibility(View.GONE);
            if (list2.getMobile().equals(userMobile)) {
                holder.myLayout.setVisibility(View.VISIBLE);
                holder.oppoLayout.setVisibility(View.GONE);

                holder.myMessage.setText(list2.getMessage());
                holder.myTime.setText(list2.getTime());
            } else {
                holder.myLayout.setVisibility(View.GONE);
                holder.oppoLayout.setVisibility(View.VISIBLE);

                holder.oppoMessage.setText(list2.getMessage());
                holder.oppoTime.setText(list2.getTime());
            }
        }

        holder.myCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                  activity.imageDialog(url);
            }
        });
        holder.oppoCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                activity.imageDialog(url);
            }
        });

        Log.e("msg",list2.getMessage());

    }

    @Override
    public int getItemCount() {
        return chatLists.size();
    }

    public void updateChatList(List<ChatList> chatLists){
        this.chatLists = chatLists;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        LinearLayout oppoLayout, myLayout;
        TextView oppoMessage, myMessage;
        TextView oppoTime, myTime, oppoImgTime, myImgTime;
        RelativeLayout textLayout, imageLayout;
        CardView oppoCard, myCard;
        ImageView oppoImage, myImage;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            oppoLayout = itemView.findViewById(R.id.oppo_layout);
            myLayout = itemView.findViewById(R.id.my_layout);
            oppoMessage = itemView.findViewById(R.id.oppo_message);
            myMessage = itemView.findViewById(R.id.my_message);
            oppoTime = itemView.findViewById(R.id.oppo_message_timing);
            myTime = itemView.findViewById(R.id.my_message_timing);
            textLayout = itemView.findViewById(R.id.text_layout);
            imageLayout = itemView.findViewById(R.id.image_layout);
            oppoCard = itemView.findViewById(R.id.oppo_card);
            myCard = itemView.findViewById(R.id.my_card);
            oppoImage = itemView.findViewById(R.id.oppo_img);
            myImage = itemView.findViewById(R.id.my_img);
            oppoImgTime = itemView.findViewById(R.id.oppo_img_timing);
            myImgTime = itemView.findViewById(R.id.my_img_timing);
        }
    }
}
