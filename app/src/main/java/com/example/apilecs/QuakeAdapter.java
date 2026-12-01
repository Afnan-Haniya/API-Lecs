package com.example.apilecs;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.apilecs.databinding.ItemQuakeBinding;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class QuakeAdapter extends RecyclerView.Adapter<QuakeAdapter.QuakeVieHolder> {
    ArrayList<Quake> quakeData;
    ItemQuakeBinding binding;
    onQuackItemClickListener listener;

    public QuakeAdapter(ArrayList<Quake> quakeData, onQuackItemClickListener listener) {
        this.quakeData = quakeData;
        this.listener=listener;
    }


    @NonNull
    @Override
    public QuakeVieHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemQuakeBinding itemQuakeBinding=ItemQuakeBinding.inflate(LayoutInflater.from(parent.getContext()),parent,false);
        return new QuakeVieHolder(itemQuakeBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull QuakeVieHolder holder, int position) {
        Quake q=quakeData.get(position);

        holder.placeTv.setText(q.getPlace());

        DecimalFormat df=new DecimalFormat("0.0");
        holder.magTv.setText(df.format(q.getMag()));

        SimpleDateFormat dateFormat=new SimpleDateFormat("yyyy/MM/dd ");//2024/1/11
        SimpleDateFormat timeFormat=new SimpleDateFormat("HH:mm:ss a");//10:55:55 AM

        String date= dateFormat.format(q.getTime());
        String time= timeFormat.format(q.getTime());

        holder.dateTv.setText(date);
        holder.timeTv.setText(time);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uri uri=Uri.parse(q.getUrl());
                listener.onItemClick(uri);
            }
        });

    }

    @Override
    public int getItemCount() {
        return quakeData.size();
    }

    class QuakeVieHolder extends RecyclerView.ViewHolder{
TextView magTv,placeTv,dateTv,timeTv;
        public QuakeVieHolder(@NonNull ItemQuakeBinding binding) {
            super(binding.getRoot());
            magTv=binding.magTv;
            placeTv=binding.placeTv;
            dateTv=binding.dateTv;
            timeTv=binding.timeTv;

        }
    }

}
