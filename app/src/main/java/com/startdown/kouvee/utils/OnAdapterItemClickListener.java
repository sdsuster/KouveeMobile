package com.startdown.kouvee.utils;

import androidx.recyclerview.widget.RecyclerView;

public interface OnAdapterItemClickListener<S extends RecyclerView.ViewHolder, T> {
    void onClick(S viewHolder, T obj, int position);
}
