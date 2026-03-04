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

public class ZikrAdapter extends RecyclerView.Adapter<ZikrAdapter.ZikrViewHolder> {
    private final Context context;
    private final List<Zikr> zikrList;
    public ZikrAdapter(Context context, List<Zikr> zikrList) {
        this.context = context;
        this.zikrList = zikrList;
    }

    @NonNull
    @Override
    public ZikrViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_zikr, parent, false);
        return new ZikrViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ZikrViewHolder holder, int position) {

        Zikr zikr = zikrList.get(position);
        holder.tvZikrText.setText(zikr.getText());
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ZikrDetailsActivity.class);
            intent.putExtra("zikrText", zikr.getText());
            intent.putExtra("repeatCount", zikr.getRepeat());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return zikrList.size();
    }

    static class ZikrViewHolder extends RecyclerView.ViewHolder {

        TextView tvZikrText;

        public ZikrViewHolder(@NonNull View itemView) {
            super(itemView);
            tvZikrText = itemView.findViewById(R.id.tvZikrText);
        }
    }
}