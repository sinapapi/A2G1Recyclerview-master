package com.example.a2g1;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class AddapterContact extends RecyclerView.Adapter<AddapterContact.ContactViewHolder> {
    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_layout_contact_item,parent,false);
        return new ContactViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
    holder.setContactName("Sample :"+position);
    }

    @Override
    public int getItemCount() {
        return 200;
    }

    public class ContactViewHolder extends RecyclerView.ViewHolder {
        private TextView contactName;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            contactName = itemView.findViewById(R.id.txt_list);
        }
        public void setContactName(String name) {
            contactName.setText(name);
        }
    }
}
