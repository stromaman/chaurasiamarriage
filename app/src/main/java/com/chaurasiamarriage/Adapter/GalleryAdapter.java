package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import com.chaurasiamarriage.UI.Activity.GalleryActivity;
import com.chaurasiamarriage.Model.request.GalleryListModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.Constant;
import com.squareup.picasso.Picasso;

import java.util.List;

public class GalleryAdapter extends RecyclerView.Adapter<GalleryAdapter.ViewHolder>{
    Context mcontext;
    private List<GalleryListModel.Image> services;
    GalleryActivity activity;

    public GalleryAdapter(Context mcontext,List<GalleryListModel.Image> services, GalleryActivity activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public List<GalleryListModel.Image> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public GalleryAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.profile_gallery_recycler, parent, false);
        return new GalleryAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GalleryAdapter.ViewHolder holder, int position) {
        GalleryListModel.Image s = services.get(holder.getAdapterPosition());
        if (s.getType().equals("video")) {
            Glide.with(mcontext)
                    .load(Constant.IMAGE_URL + s.getImages())
                    .centerCrop()
                    .into(holder.image);
        }else{
               Picasso.get().load(Constant.IMAGE_URL + s.getImages()).fit().centerCrop()
                .into(holder.image);
        }


        if (s.getType().equals("video")){
            holder.play.setVisibility(View.VISIBLE);
        }
        holder.image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (s.getType().equals("video")){
                    activity.videoDialog(s.getImages(), s.getId());
                }else {
                    activity.imageDialog(s.getImages(), s.getId());
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image, play;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            play = itemView.findViewById(R.id.play);
        }
    }
}
