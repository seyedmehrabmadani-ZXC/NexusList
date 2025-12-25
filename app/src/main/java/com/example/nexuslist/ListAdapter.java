package com.example.nexuslist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class ListAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<UserModel> data;

    public ListAdapter(Context context, ArrayList<UserModel> data) {
        this.context = context;
        this.data = data;
    }

    @Override
    public int getCount() {
        return data.size();
    }

    @Override
    public Object getItem(int position) {
        return data.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_user, parent, false);
            holder = new ViewHolder();
            holder.imgAvatar = convertView.findViewById(R.id.img_avatar);
            holder.tvFullName = convertView.findViewById(R.id.tv_full_name);
            holder.tvJobTitle = convertView.findViewById(R.id.tv_job_title);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        UserModel model = data.get(position);
        holder.tvFullName.setText(model.getFullName());
        holder.tvJobTitle.setText(model.getJobTitle());
        holder.imgAvatar.setImageResource(model.getAvatarRes());

        return convertView;
    }

    static class ViewHolder {
        ImageView imgAvatar;
        TextView tvFullName;
        TextView tvJobTitle;
    }
}