package com.chaurasiamarriage.Adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.InputType;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;


import com.chaurasiamarriage.Model.response.MatchofthedayResp;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.ProfileActivity;
import com.chaurasiamarriage.UI.Activity.ui.home.HomeFragment;
import com.chaurasiamarriage.Utils.Constant;
import com.skydoves.elasticviews.ElasticButton;
import com.squareup.picasso.Picasso;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class ProfileAdapter2 extends RecyclerView.Adapter<ProfileAdapter2.ViewHolder>{
    Context mcontext;
    private List<MatchofthedayResp> services;
    HomeFragment fragment;

    public ProfileAdapter2(Context mcontext,List<MatchofthedayResp> services, HomeFragment fragment) {
        this.mcontext = mcontext;
        this.services = services;
        this.fragment = fragment;
    }

    public List<MatchofthedayResp> getServices(){
        return this.services;
    }

    @NonNull
    @Override
    public ProfileAdapter2.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.profile_recycler2, parent, false);
        return new ProfileAdapter2.ViewHolder(view);
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    @Override
    public void onBindViewHolder(@NonNull ProfileAdapter2.ViewHolder holder, int position) {
        MatchofthedayResp s = services.get(holder.getAdapterPosition());


        if(s.getProfileImg()==null){
            Picasso.get().load(R.drawable.blank).fit().centerCrop()
                    .placeholder(R.drawable.blank)
                    .error(R.drawable.blank)
                    .into(holder.image);

            Log.d("IMAGE",""+s.getProfileImg());
        }else{
//            Glide.with(mcontext)
//                    .load(Constant.IMAGE_URL + s.getProfileImg())
//                    .fitCenter()
//                    .into(holder.image);

            Picasso.get().load(Constant.IMAGE_URL + s.getProfileImg()).fit().centerCrop()
                    .placeholder(R.drawable.blank)
                    .error(R.drawable.blank)
                    .into(holder.image);
            Log.d("IMAGE...",""+s.getProfileImg());
        }


        if(s.getNameVisiblity().equals("1")) {
            String upperString = s.getFullName().substring(0, 1).toUpperCase() + s.getFullName().substring(1);
            holder.name.setText(upperString);
        }else{
            holder.name.setText(s.getEpin());
        }

        String aTime = s.getDob();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        try {
            Calendar cal = Calendar.getInstance();
            cal.setTime(sdf.parse(aTime));

            Calendar today = Calendar.getInstance();

            int age = today.get(Calendar.YEAR) - cal.get(Calendar.YEAR);

            if (today.get(Calendar.DAY_OF_YEAR) < cal.get(Calendar.DAY_OF_YEAR)){
                age--;
            }

            Integer ageInt = new Integer(age);
            String ageS = ageInt.toString();

            //Log.i("TAG", "time = " + ageS);
            holder.agHeight.setText(ageS+"yr | "+s.getCityName()+" | "+s.getHeightName());
        } catch (ParseException e) {
            e.printStackTrace();
        }

        holder.religion.setText(s.getReligionId()+": "+s.getCasteId()/*+s.getSectId()+s.getJammatId()*/);
        holder.motherTongue.setText(s.getMotherToungeId());
        holder.income.setText(s.getIncomeId());

        holder.sendInterest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        holder.sendInterest.setVisibility(View.GONE);

        holder.card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(mcontext, ProfileActivity.class);
                intent.putExtra("type","id");
                intent.putExtra("action","send");
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.putExtra("user_id",s.getId());
                mcontext.startActivity(intent);

            }
        });

    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, agHeight, religion, motherTongue, income;
        CardView card;
        ElasticButton sendInterest;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            name = itemView.findViewById(R.id.name);
            agHeight = itemView.findViewById(R.id.age_height);
            religion = itemView.findViewById(R.id.religion);
            motherTongue = itemView.findViewById(R.id.mother_tongue);
            income = itemView.findViewById(R.id.income);
            card = itemView.findViewById(R.id.card);
            sendInterest = itemView.findViewById(R.id.send_interest);
        }
    }
}
