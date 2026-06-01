package com.example.projetws;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projetws.beans.Etudiant;

import java.util.List;

public class EtudiantAdapter extends RecyclerView.Adapter<EtudiantAdapter.ViewHolder> {

    private List<Etudiant> etudiants;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onEditClick(Etudiant etudiant);
        void onDeleteClick(Etudiant etudiant);
    }

    public EtudiantAdapter(List<Etudiant> etudiants, OnItemClickListener listener) {
        this.etudiants = etudiants;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_etudiant, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Etudiant e = etudiants.get(position);
        holder.tvNom.setText(e.getNom());
        holder.tvPrenom.setText(e.getPrenom());
        holder.tvVille.setText(e.getVille());
        holder.tvSexe.setText(e.getSexe());

        holder.btnEdit.setOnClickListener(v -> listener.onEditClick(e));
        holder.btnDelete.setOnClickListener(v -> listener.onDeleteClick(e));
    }

    @Override
    public int getItemCount() {
        return etudiants.size();
    }

    public void updateList(List<Etudiant> newList) {
        this.etudiants = newList;
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNom, tvPrenom, tvVille, tvSexe;
        Button btnEdit, btnDelete;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNom = itemView.findViewById(R.id.tvNom);
            tvPrenom = itemView.findViewById(R.id.tvPrenom);
            tvVille = itemView.findViewById(R.id.tvVille);
            tvSexe = itemView.findViewById(R.id.tvSexe);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
