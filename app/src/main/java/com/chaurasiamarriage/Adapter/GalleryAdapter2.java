package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.chaurasiamarriage.Model.request.GalleryListModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.ShowGalleryActivity;
import com.chaurasiamarriage.Utils.Constant;


import java.util.List;

public class GalleryAdapter2 extends RecyclerView.Adapter<GalleryAdapter2.ViewHolder>{
    Context mcontext;
    private List<GalleryListModel.Image> services;
    ShowGalleryActivity activity;

    public GalleryAdapter2(Context mcontext,List<GalleryListModel.Image> services, ShowGalleryActivity activity) {
        this.mcontext = mcontext;
        this.services = services;
        this.activity = activity;
    }

    public List<GalleryListModel.Image> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public GalleryAdapter2.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.profile_gallery_recycler, parent, false);
        return new GalleryAdapter2.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GalleryAdapter2.ViewHolder holder, int position) {
        GalleryListModel.Image s = services.get(holder.getAdapterPosition());
        Glide.with(mcontext)
                .load(Constant.IMAGE_URL + s.getImages())
                .fitCenter()
                .into(holder.image);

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
