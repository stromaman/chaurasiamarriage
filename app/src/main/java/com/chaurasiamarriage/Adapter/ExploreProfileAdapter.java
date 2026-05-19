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
import com.chaurasiamarriage.UI.Activity.ExploreProfileActivity;
import com.chaurasiamarriage.Model.request.PartnerPrefSearchModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.Constant;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class ExploreProfileAdapter extends RecyclerView.Adapter<ExploreProfileAdapter.ViewHolder>{
    Context mcontext;
    private List<PartnerPrefSearchModel.SearchedResp> services;
    ExploreProfileActivity activity;
    String type;

    public ExploreProfileAdapter(Context mcontext,List<PartnerPrefSearchModel.SearchedResp> services, ExploreProfileActivity activity, String type) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
        this.type = type;
    }

    public List<PartnerPrefSearchModel.SearchedResp> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public ExploreProfileAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.explor_profile_recycler, parent, false);
        return new ExploreProfileAdapter.ViewHolder(view);
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    @Override
    public void onBindViewHolder(@NonNull ExploreProfileAdapter.ViewHolder holder, int position) {
        PartnerPrefSearchModel.SearchedResp s = services.get(holder.getAdapterPosition());


        if(s.getProfileImg().equals("")){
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
            holder.name.setText(s.getFullName());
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
            holder.layout1.setText(ageS+"yr " +s.getHeightName()+"\n"+s.getCasteId()+"\n"+s.getMotherToungeId()+"\n"+s.getCityName());
        } catch (ParseException e) {
            e.printStackTrace();
        }

        holder.layout2.setText(s.getOccupationId()+"\n"+s.getIncomeId()+"\n"+s.getHighEduId());


    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, layout1, layout2, sendInterest, chat, shortList, ignore;
        CardView card;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            card = itemView.findViewById(R.id.card);
            layout1 = itemView.findViewById(R.id.layout_1);
            layout2 = itemView.findViewById(R.id.layout_2);
            sendInterest = itemView.findViewById(R.id.send_interest);
            chat = itemView.findViewById(R.id.chat);
            shortList = itemView.findViewById(R.id.shortlist);
            ignore = itemView.findViewById(R.id.ignore);
            name = itemView.findViewById(R.id.name);

        }
    }
}
