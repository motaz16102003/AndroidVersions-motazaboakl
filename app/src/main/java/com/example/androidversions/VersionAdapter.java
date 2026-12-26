package com.example.androidversions;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class VersionAdapter extends RecyclerView.Adapter<VersionAdapter.Holder> {
    private final List<AndroidVersion> items;

    public VersionAdapter(List<AndroidVersion> items) {
        this.items = items;
    }

    static class Holder extends RecyclerView.ViewHolder {
        final ImageView logo;
        final TextView codeName, version;

        Holder(View view) {
            super(view);
            logo = view.findViewById(R.id.logo);
            codeName = view.findViewById(R.id.codeName);
            version = view.findViewById(R.id.version);
        }
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Holder(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_version, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        AndroidVersion item = items.get(position);
        holder.logo.setImageResource(item.imageResId);
        holder.codeName.setText(item.codeName);
        holder.version.setText(item.version);

        int color = position % 2 == 0 ? R.color.row_even : R.color.row_odd;
        ((CardView) holder.itemView).setCardBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), color));

        holder.itemView.setOnClickListener(v -> Toast.makeText(v.getContext(),
                "You selected: " + item.codeName + " (" + item.version + ")",
                Toast.LENGTH_SHORT).show());
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
