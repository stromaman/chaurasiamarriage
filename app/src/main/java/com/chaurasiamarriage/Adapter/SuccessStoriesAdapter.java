package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.Model.request.SuccessStoriesModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.Constant;

import com.squareup.picasso.Picasso;

import java.util.List;

public class SuccessStoriesAdapter extends RecyclerView.Adapter<SuccessStoriesAdapter.ViewHolder>{
    Context mcontext;
    private List<SuccessStoriesModel.Story> services;

    public SuccessStoriesAdapter(Context mcontext,List<SuccessStoriesModel.Story> services) {
        this.mcontext = mcontext;
        this.services = services;

    }

    public List<SuccessStoriesModel.Story> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public SuccessStoriesAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.success_story_recycler, parent, false);
        return new SuccessStoriesAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SuccessStoriesAdapter.ViewHolder holder, int position) {
        SuccessStoriesModel.Story s = services.get(holder.getAdapterPosition());
        Picasso.get().load(Constant.IMAGE_URL + s.getImage()).fit().centerCrop()
                .placeholder(R.drawable.blank)
                .error(R.drawable.blank)
                .into(holder.image);

        holder.names.setText(s.getGroomeName() + " ~ " +s.getBrideName());
        holder.stories.setText(s.getDescription());
    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView names, stories;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            names = itemView.findViewById(R.id.names);
            stories = itemView.findViewById(R.id.story);
        }
    }
}
