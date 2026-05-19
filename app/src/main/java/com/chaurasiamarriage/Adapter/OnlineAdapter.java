package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.Firebase.OnlineUsersList;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.chat.Chat;
import com.squareup.picasso.Picasso;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class OnlineAdapter extends RecyclerView.Adapter<OnlineAdapter.ViewHolder> {

    private List<OnlineUsersList> chatLists;
    private final Context mcontext;


    public OnlineAdapter(List<OnlineUsersList> chatLists, Context mcontext) {
        this.chatLists = chatLists;
        this.mcontext = mcontext;
    }

    @NonNull
    @Override
    public OnlineAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new OnlineAdapter.ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.online_list,null));
    }

    @Override
    public void onBindViewHolder(@NonNull OnlineAdapter.ViewHolder holder, int position) {
        OnlineUsersList s = chatLists.get(holder.getAdapterPosition());
        try {
            Picasso.get().load(chatLists.get(holder.getAdapterPosition()).getPic()).fit().centerCrop()
                    .placeholder(R.drawable.blank)
                    .error(R.drawable.blank)
                    .into(holder.image);
        }catch(Exception e){
            Log.e("Exception",e.getLocalizedMessage());
            Picasso.get().load(R.drawable.blank).fit().centerCrop()
                    .placeholder(R.drawable.blank)
                    .error(R.drawable.blank)
                    .into(holder.image);
        }
        holder.image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(mcontext, Chat.class);
                intent.putExtra("user_id",s.getId());
                intent.putExtra("mobile",s.getMobile());
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                mcontext.startActivity(intent);
            }
        });
    }
    @Override
    public int getItemCount() {
        return chatLists.size();
    }

    public void updateOnlineList(List<OnlineUsersList> chatLists){
        this.chatLists = chatLists;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        CircleImageView image;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
        }
    }
}
