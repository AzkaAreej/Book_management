package com.example.assignment3;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.VH> {

    ArrayList<Book> list;
    FirebaseFirestore db = FirebaseFirestore.getInstance();

    public BookAdapter(ArrayList<Book> list) {
        this.list = list;
    }

    class VH extends RecyclerView.ViewHolder {
        TextView title, author;

        VH(View v) {
            super(v);
            title = v.findViewById(R.id.titleTxt);
            author = v.findViewById(R.id.authorTxt);

            v.setOnLongClickListener(view -> {
                Book b = list.get(getAdapterPosition());

                new AlertDialog.Builder(view.getContext())
                        .setTitle("Choose Action")
                        .setItems(new String[]{"Update", "Delete"}, (d, which) -> {
                            if (which == 1) {
                                db.collection("books").document(b.id).delete();
                                list.remove(getAdapterPosition());
                                notifyDataSetChanged();
                            }
                        }).show();

                return true;
            });
        }
    }

    @Override
    public VH onCreateViewHolder(ViewGroup p, int v) {
        return new VH(LayoutInflater.from(p.getContext())
                .inflate(R.layout.activity_item_book, p, false));
    }

    @Override
    public void onBindViewHolder(VH h, int i) {
        h.title.setText(list.get(i).title);
        h.author.setText(list.get(i).author);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
