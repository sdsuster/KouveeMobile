package com.startdown.kouvee.views.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.squareup.picasso.Picasso;
import com.startdown.kouvee.R;
import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class MemberAdapter extends RecyclerView.Adapter<MemberAdapter.ViewHolder>{

    List<User> memberDatas;
    OnAdapterItemClickListener<MemberAdapter.ViewHolder, User> onAdapterItemClickListener;

    public MemberAdapter(OnAdapterItemClickListener<MemberAdapter.ViewHolder, User> onAdapterItemClickListener){
        this.onAdapterItemClickListener = onAdapterItemClickListener;
    }

    @NonNull
    @Override
    public MemberAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewMember
    ) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.member_card, parent, false);


        return new MemberAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MemberAdapter.ViewHolder holder, int position) {

        User memberData = memberDatas.get(position);
        if(memberData.getRole()==null) {
            holder.roleTV.setSelected(memberData.getRole().isCustomer());
            holder.updatedByTV.setText(String.format("%s - %s",
                    memberData.getUpdatedBy(),
                    Formatting.formatDate(memberData.getUpdated())));
            holder.nameTV.setText(memberData.getName());
            holder.usernameTV.setText(memberData.getUsername());
            holder.emailTV.setText(memberData.getEmail());
            holder.addressTV.setText(memberData.getAddress());
            holder.telephoneTV.setText(memberData.getTelephone());
            holder.verifiedTV.setSelected(memberData.isVerified());
            if (!memberData.getPhotoUrl().equalsIgnoreCase("")) {
                Picasso.get().load(Formatting.getServerImgUrl(memberData.getPhotoUrl())).into(holder.photoUser);
            } else {
                Picasso.get().load(R.drawable.ic_person_outline_black_24dp).into(holder.photoUser);
            }
        }
        ViewCompat.setTransitionName(holder.nameTV, String.valueOf(position) + "_name");
        ViewCompat.setTransitionName(holder.usernameTV, String.valueOf(position) + "_username");
        ViewCompat.setTransitionName(holder.emailTV, String.valueOf(position) + "_email");
        ViewCompat.setTransitionName(holder.addressTV, String.valueOf(position) + "_address");
        ViewCompat.setTransitionName(holder.telephoneTV, String.valueOf(position) + "_telephone");
        ViewCompat.setTransitionName(holder.verifiedTV, String.valueOf(position) + "_verified");
        ViewCompat.setTransitionName(holder.updatedByTV, String.valueOf(position) + "_updated");

        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onAdapterItemClickListener.onClick(holder, memberData, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return memberDatas == null?0:memberDatas.size();
    }

    public void setMemberDatas(List<User> memberDatas){
        this.memberDatas = memberDatas;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        @BindView(R.id.photoUser)
        public ImageView photoUser;
        @BindView(R.id.nameTV)
        public TextView nameTV;

        @BindView(R.id.usernameTV)
        public TextView usernameTV;

        @BindView(R.id.emailTV)
        public TextView emailTV;

        @BindView(R.id.addressTV)
        public TextView addressTV;

        @BindView(R.id.telephoneTV)
        public TextView telephoneTV;

        @BindView(R.id.verifiedTV)
        public TextView verifiedTV;
        public TextView roleTV;
        @BindView(R.id.updatedByTV)
        public TextView updatedByTV;

        @BindView(R.id.layout)
        public MaterialCardView layout;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }
}
