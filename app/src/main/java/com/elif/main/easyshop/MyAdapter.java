package com.elif.main.easyshop;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

public class MyAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private Context context;
    private List<DataClass> dataList;

    public MyAdapter(Context context, List<DataClass> dataList) {
        this.context = context;
        this.dataList = dataList;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recycler_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        DataClass currentItem = dataList.get(position);

        Glide.with(context).load(currentItem.getDataImage()).into(holder.recImage);
        holder.recTitle.setText(currentItem.getDataTitle());
        holder.recDesc.setText(currentItem.getDataDesc());
        holder.recLang.setText(currentItem.getDataLang());

        holder.recCard.setOnClickListener(view -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("Image", dataList.get(holder.getAdapterPosition()).getDataImage());
            intent.putExtra("Description", dataList.get(holder.getAdapterPosition()).getDataDesc());
            intent.putExtra("Title", dataList.get(holder.getAdapterPosition()).getDataTitle());
            intent.putExtra("Key", dataList.get(holder.getAdapterPosition()).getKey());
            intent.putExtra("Language", dataList.get(holder.getAdapterPosition()).getDataLang());
            context.startActivity(intent);
        });

        if (context instanceof CartActivity) {
            holder.btnDelete.setVisibility(View.VISIBLE);

            holder.btnDelete.setOnClickListener(v -> {
                int currentPos = holder.getAdapterPosition();
                CartManager cartManager = new CartManager(context);
                cartManager.removeFromCart(currentPos);

                dataList.remove(currentPos);
                notifyItemRemoved(currentPos);
                notifyItemRangeChanged(currentPos, dataList.size());
            });
        } else {
            holder.btnDelete.setVisibility(View.GONE);
        }

        if (holder.btnDelete != null) {
            holder.btnDelete.setOnClickListener(v -> {
                int currentPos = holder.getAdapterPosition();

                CartManager cartManager = new CartManager(context);
                cartManager.removeFromCart(currentPos);

                dataList.remove(currentPos);

                notifyItemRemoved(currentPos);
                notifyItemRangeChanged(currentPos, dataList.size());
            });
        }
    }

    @Override
    public int getItemCount() {
        return dataList.size();
    }

    public void searchDataList(ArrayList<DataClass> searchList) {
        dataList = searchList;
        notifyDataSetChanged();
    }
}

class MyViewHolder extends RecyclerView.ViewHolder {
    ImageView recImage, btnDelete;
    TextView recTitle, recDesc, recLang;
    View recCard;

    public MyViewHolder(@NonNull View itemView) {
        super(itemView);
        recImage = itemView.findViewById(R.id.recImage);
        recTitle = itemView.findViewById(R.id.recTitle);
        recDesc = itemView.findViewById(R.id.recDesc);
        recLang = itemView.findViewById(R.id.recLang);
        recCard = itemView.findViewById(R.id.recCard);

        btnDelete = itemView.findViewById(R.id.btnDelete);
    }
}