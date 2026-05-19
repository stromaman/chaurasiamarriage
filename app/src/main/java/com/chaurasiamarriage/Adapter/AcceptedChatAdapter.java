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


import com.chaurasiamarriage.chat.Chat;
import com.chaurasiamarriage.Model.response.Requests;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.Constant;
import com.squareup.picasso.Picasso;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import de.hdodenhof.circleimageview.CircleImageView;

public class AcceptedChatAdapter extends RecyclerView.Adapter<AcceptedChatAdapter.ViewHolder>{
    Context mcontext;
    private List<Requests> services;

    public AcceptedChatAdapter(Context mcontext,List<Requests> services) {
        this.mcontext = mcontext;
        this.services = services;
    }

    public List<Requests> getServices(){
        return this.services;
    }

    @NonNull
    @Override
    public AcceptedChatAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new AcceptedChatAdapter.ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.messages_adaper_lay,null));
    }

    @Override
    public void onBindViewHolder(@NonNull AcceptedChatAdapter.ViewHolder holder, int position) {
        Requests s = services.get(holder.getAdapterPosition());

        if (s == null) {
            // You can handle the case where the Requests object is null
            holder.name.setText("Unknown");
            holder.lastMessage.setText("No details available");
            holder.image.setImageResource(R.drawable.notfound); // Use a default image if necessary
            return;
        }

        holder.unSceenMessageLay.setVisibility(View.GONE);
        String aTime = s.getDob();

        // Ensure name visibility is handled safely
        if (s.getNameVisiblity() != null && (s.getNameVisiblity().equals("1") || s.getNameVisiblity().equals("3"))) {
            holder.name.setText(s.getFullName() + "(" + s.getEpin() + ")");
        } else {
            holder.name.setText(s.getEpin());
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        try {
            Calendar cal = Calendar.getInstance();
            if (aTime != null) {
                cal.setTime(sdf.parse(aTime));
            }

            Calendar today = Calendar.getInstance();
            int age = today.get(Calendar.YEAR) - cal.get(Calendar.YEAR);

            if (today.get(Calendar.DAY_OF_YEAR) < cal.get(Calendar.DAY_OF_YEAR)) {
                age--;
            }

            Integer ageInt = age;
            String ageS = ageInt.toString();

            if (s.getProfileImg() != null) {
                Picasso.get().load(Constant.IMAGE_URL + s.getProfileImg()).into(holder.image);
            } else {
                holder.image.setImageResource(R.drawable.notfound); // Use default image if necessary
            }

            holder.lastMessage.setText(ageS + "yr " + s.getHeightName() + "\n" + s.getCasteId() + "\n" + s.getMotherToungeId() + "\n" + s.getCityName());
        } catch (ParseException e) {
            e.printStackTrace();
        }

        holder.chatView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(mcontext, Chat.class);
                intent.putExtra("user_id", s.getId());
                intent.putExtra("mobile", s.getMobile());
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                mcontext.startActivity(intent);
            }
        });
    }


    @Override
    public int getItemCount() {
        return services.size();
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
