package com.chaurasiamarriage.Adapter;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chaurasiamarriage.Model.request.FAQModel;
import com.chaurasiamarriage.R;


import java.util.List;

public class FAQAdapter extends RecyclerView.Adapter<FAQAdapter.ViewHolder>{
    Context mcontext;
    private List<FAQModel.Faq> services;

    public FAQAdapter(Context mcontext,List<FAQModel.Faq> services) {
        this.mcontext = mcontext;
        this.services = services;
    }

    public List<FAQModel.Faq> getServices(){
        return this.services;
    }
    @NonNull
    @Override
    public FAQAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.faq_recycler, parent, false);
        return new FAQAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FAQAdapter.ViewHolder holder, int position) {
        FAQModel.Faq s = services.get(holder.getAdapterPosition());
        holder.question.setText(s.getQuestion());

        holder.question.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(holder.answer.getVisibility()==View.GONE){
                    holder.answer.setVisibility(View.VISIBLE);
                    holder.question.setBackgroundColor(Color.parseColor("#FF5C93"));
                }else{
                    holder.answer.setVisibility(View.GONE);
                    holder.question.setBackgroundColor(Color.parseColor("#D8D8D8"));
                }
            }
        });

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            holder.answer.setText(Html.fromHtml(s.getAnswer(), Html.FROM_HTML_SEPARATOR_LINE_BREAK_PARAGRAPH));
        } else {
            holder.answer.setText(Html.fromHtml(s.getAnswer()));
        }
    }

    @Override
    public int getItemCount() {
        return services.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView question, answer;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            question = itemView.findViewById(R.id.question);
            answer = itemView.findViewById(R.id.answer);
        }
    }
}
