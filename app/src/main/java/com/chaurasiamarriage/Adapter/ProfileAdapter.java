package com.chaurasiamarriage.Adapter;

import android.annotation.SuppressLint;
import android.content.Context;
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
import com.chaurasiamarriage.UI.Activity.ui.home.HomeFragment;
import com.chaurasiamarriage.Utils.Constant;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class ProfileAdapter extends RecyclerView.Adapter<ProfileAdapter.ViewHolder> {
    Context mcontext;
    private List<MatchofthedayResp> services;
    HomeFragment fragment;

    public ProfileAdapter(Context mcontext,List<MatchofthedayResp> services, HomeFragment fragment) {
        this.mcontext = mcontext;
        this.services = services;
        this.fragment = fragment;
    }

    public List<MatchofthedayResp> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public ProfileAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.profile_recycler, parent, false);
        return new ProfileAdapter.ViewHolder(view);
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    @Override
    public void onBindViewHolder(@NonNull ProfileAdapter.ViewHolder holder, int position) {
        MatchofthedayResp s = services.get(holder.getAdapterPosition());
     /*   if(s.getProfileImg().equals("")){
            if(s.getGender().equals("male")) {
//                Glide.with(mcontext)
//                        .load(R.drawable.man)
//                        .fitCenter()
//                        .into(holder.image);

               holder.image.setImageDrawable(mcontext.getResources().getDrawable(R.drawable.man, mcontext.getTheme()));

            }else{
//                Glide.with(mcontext)
//                        .load(R.drawable.girl)
//                        .fitCenter()
//                        .into(holder.image);
                holder.image.setImageDrawable(mcontext.getResources().getDrawable(R.drawable.girl, mcontext.getTheme()));
            }
        }else if (s.getProfileImg().length()!=0){
            Glide.with(mcontext)
                    .load(Constant.IMAGE_URL + s.getProfileImg())
                    .fitCenter()
                    .into(holder.image);
        }*/


        if(s.getProfileImg()==null){
//            Glide.with(mcontext)
//                    .load(Constant.IMAGE_URL + "\\/assets\\/app_img\\/blank.png")
//                    .fitCenter()
//                    .into(holder.image);
            holder.image.setImageDrawable(mcontext.getResources().getDrawable(R.drawable.blank, mcontext.getTheme()));
            Log.d("IMAGE",""+s.getProfileImg());
        }else{
            Glide.with(mcontext)
                    .load(Constant.IMAGE_URL + s.getProfileImg())
                    .fitCenter()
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
            holder.agHeight.setText(ageS+"yr|"+s.getCityName()+"|"+s.getHeightName());
        } catch (ParseException e) {
            e.printStackTrace();
        }

        holder.religion.setText(s.getReligionId()+": "+s.getCasteId()/*+s.getSectId()+s.getJammatId()*/);
        holder.motherTongue.setText(s.getMotherToungeId());
        holder.income.setText(s.getIncomeId());


    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, agHeight, religion, motherTongue, income;
        CardView card;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            name = itemView.findViewById(R.id.name);
            agHeight = itemView.findViewById(R.id.age_height);
            religion = itemView.findViewById(R.id.religion);
            motherTongue = itemView.findViewById(R.id.mother_tongue);
            income = itemView.findViewById(R.id.income);
            card = itemView.findViewById(R.id.card);
        }
    }
}
