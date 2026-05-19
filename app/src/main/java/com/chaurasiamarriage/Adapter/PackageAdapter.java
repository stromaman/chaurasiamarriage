package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaurasiamarriage.Model.request.PackagesModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.MembershipOffers;
import com.chaurasiamarriage.UI.Activity.YourCartActivity;


import java.util.List;

public class PackageAdapter extends RecyclerView.Adapter<PackageAdapter.ViewHolder>{
    Context mcontext;
    private List<PackagesModel.Package> services;
    MembershipOffers fragment;

    public PackageAdapter(Context mcontext,List<PackagesModel.Package> services, MembershipOffers fragment) {
        this.mcontext = mcontext;
        this.services = services;
        this.fragment = fragment;
    }

    public List<PackagesModel.Package> getServices(){
        return this.services;
    }

    @NonNull
    @Override
    public PackageAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.packages_recycler, parent, false);
        return new PackageAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PackageAdapter.ViewHolder holder, int position) {
        PackagesModel.Package s = services.get(holder.getAdapterPosition());
        holder.mrp.setText("₹ "+s.getAmount());
        holder.mrp.setPaintFlags(holder.mrp.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        float disc = Float.parseFloat(s.getDiscount());
        float mPrice = Float.parseFloat(s.getAmount());
        float cp = mPrice-(disc*mPrice)/100;
        holder.costprice.setText("₹ "+cp);

        String facility = s.getFacility().replace("\"","").replace("[","").replace("]","").replace(","," , ");
        holder.facilities.setText(facility);

        holder.card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(mcontext, YourCartActivity.class);
                intent.putExtra("id", s.getId());
                intent.putExtra("mrp", s.getAmount());
                intent.putExtra("cost_price", ""+cp);
                intent.putExtra("services", facility);
                intent.putExtra("validity", s.getValidity());
                intent.putExtra("duration", s.getPackageDuration());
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
        TextView facilities, mrp, costprice;
        CardView card;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            facilities = itemView.findViewById(R.id.facilities);
            mrp = itemView.findViewById(R.id.mrp);
            costprice = itemView.findViewById(R.id.cost_price);
            card = itemView.findViewById(R.id.card);
        }
    }
}
