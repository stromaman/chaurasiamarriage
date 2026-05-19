package com.chaurasiamarriage.Message;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.chaurasiamarriage.R;
import com.squareup.picasso.Picasso;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class MessagesAdapter extends RecyclerView.Adapter<MessagesAdapter.ViewHolder> {
    private final List<MessagesList> messagesList;
    private final Context context;

    public MessagesAdapter(List<MessagesList> messagesList, Context context) {
        this.messagesList = messagesList;
        this.context = context;
    }


    @NonNull
    @Override
    public MessagesAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.messages_adaper_lay,null));
    }

    @Override
    public void onBindViewHolder(@NonNull MessagesAdapter.ViewHolder holder, int position) {
          MessagesList list2 = messagesList.get(holder.getAdapterPosition());
          if (!list2.getProfilePic().isEmpty()){
              Picasso.get().load(list2.getProfilePic()).into(holder.image);
          }

          holder.name.setText(list2.getName());
          holder.lastMessage.setText(list2.getLastMessages());

          if (list2.getUnseenMessages() == 0){
              holder.unSceenMessageLay.setVisibility(View.GONE);
          }else{
              holder.unSceenMessageLay.setVisibility(View.VISIBLE);
          }
    }

    @Override
    public int getItemCount() {
        return messagesList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        CircleImageView image;
        TextView name, lastMessage, unSceenMessages;
        LinearLayout chatView, unSceenMessageLay;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.name);
            lastMessage = itemView.findViewById(R.id.last_message);
            unSceenMessages = itemView.findViewById(R.id.unsceenmessages);
            image = itemView.findViewById(R.id.image);
            chatView = itemView.findViewById(R.id.chatView);
            unSceenMessageLay = itemView.findViewById(R.id.unsceenMsgLay);
        }
    }
}
