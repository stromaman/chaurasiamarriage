package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.chaurasiamarriage.Model.request.PhoneBookModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.Constant;
import com.squareup.picasso.Picasso;

import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class PhonebookAdapter extends RecyclerView.Adapter<PhonebookAdapter.ViewHolder>{
    Context mcontext;
    private List<PhoneBookModel.Phonebook> services;

    public PhonebookAdapter(Context mcontext,List<PhoneBookModel.Phonebook> services) {
        this.mcontext = mcontext;
        this.services = services;

    }

    public List<PhoneBookModel.Phonebook> getServices(){
        return this.services;
    }

    @NonNull
    @Override
    public PhonebookAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.phonebook_recycler, parent, false);
        return new PhonebookAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PhonebookAdapter.ViewHolder holder, int position) {
        PhoneBookModel.Phonebook s = services.get(holder.getAdapterPosition());
        Picasso.get().load(Constant.IMAGE_URL + s.getImg()).fit().centerCrop()
                .placeholder(R.drawable.blank)
                .error(R.drawable.blank)
                .into(holder.image);
        String upperString = s.getName().substring(0, 1).toUpperCase() + s.getName().substring(1);
        holder.name.setText(upperString);
        holder.number.setText(s.getMobile());
        holder.call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent callIntent = new Intent(Intent.ACTION_DIAL);
                callIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                callIntent.setData(Uri.parse("tel:"+s.getMobile()));
                mcontext.startActivity(callIntent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        CircleImageView image;
        TextView name, number;
        ImageView call;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            name = itemView.findViewById(R.id.name);
            call = itemView.findViewById(R.id.call);
            number = itemView.findViewById(R.id.number);
        }
    }
}
