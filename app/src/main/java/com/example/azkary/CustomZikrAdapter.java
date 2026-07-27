package com.example.azkary;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CustomZikrAdapter extends RecyclerView.Adapter<CustomZikrAdapter.ViewHolder> {

    private Context context;
    private List<CustomZikr> list;

    public CustomZikrAdapter(Context context, List<CustomZikr> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_zikr, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        CustomZikr zikr = list.get(position);

        holder.tvText.setText(zikr.getTitle());

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(context, EditZikrActivity.class);

            intent.putExtra("id", zikr.getId());
            intent.putExtra("title", zikr.getTitle());
            intent.putExtra("content", zikr.getContent());
            intent.putExtra("repeat", zikr.getRepeatCount());

            context.startActivity(intent);

        });

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvText;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvText = itemView.findViewById(R.id.tvZikrText);
        }

    }

}