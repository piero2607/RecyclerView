package com.piero2607.historitacleventsrecycle;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import kotlin.contracts.Returns;

public class AdaptadorEventosRv extends RecyclerView.Adapter<AdaptadorEventosRv.SostenDeVistas> {

    Context context;
    ArrayList<EvenModel> events;

    public AdaptadorEventosRv(Context context, ArrayList<EvenModel> events) {
        this.context = context;
        this.events = events;
    }

    @NonNull
    @Override
    public AdaptadorEventosRv.SostenDeVistas onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater=LayoutInflater.from(context);
        View view = layoutInflater.inflate(R.layout.cv_row,parent,false);
        return new AdaptadorEventosRv.SostenDeVistas(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdaptadorEventosRv.SostenDeVistas sosten, int position) {
        sosten.tvName.setText(events.get(position).evenName);
        sosten.tvDate.setText(events.get(position).evenDate);
        sosten.tvLocation.setText(events.get(position).evenLocation);

    }

    @Override
    public int getItemCount() {
        return events.size();
    }

    public static class SostenDeVistas extends RecyclerView.ViewHolder {
        TextView tvName, tvDate, tvLocation;
        public SostenDeVistas(@NonNull View itemView) {
            super(itemView);
            tvName=itemView.findViewById(R.id.evenName);
            tvDate=itemView.findViewById(R.id.evenDate);
            tvLocation=itemView.findViewById(R.id.evenLocation);
        }
    }
}
