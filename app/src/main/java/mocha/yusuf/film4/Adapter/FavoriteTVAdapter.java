package mocha.yusuf.film4.Adapter;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;

import mocha.yusuf.film4.Activity.DetailTV;
import mocha.yusuf.film4.Model.TVModel;
import mocha.yusuf.film4.R;

public class FavoriteTVAdapter extends RecyclerView.Adapter<FavoriteTVAdapter.ViewHolder>{
    private Context context;
    private ArrayList<TVModel> tvs;

    public void setTvs(ArrayList<TVModel> tvs) {
        this.tvs = tvs;
    }

    public FavoriteTVAdapter(Context context) {
        this.context = context;
        tvs = new ArrayList<>();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView tv_title;
        private TextView tv_description;
        private ImageView tv_image;
        private RelativeLayout tv;

        ViewHolder(View view) {
            super(view);
            tv_title = view.findViewById(R.id.tv_title);
            tv_description = view.findViewById(R.id.tv_description);
            tv_image = view.findViewById(R.id.tv_image);
            tv = view.findViewById(R.id.tv);
        }
    }

    @NonNull
    @Override
    public FavoriteTVAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_row_tv, viewGroup, false);
        return new FavoriteTVAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final FavoriteTVAdapter.ViewHolder holder, int position) {
        final TVModel tv = this.tvs.get(position);
        Glide.with(holder.itemView.getContext())
                .load(context.getString(R.string.image)+tv.getPoster_path())
                .apply(new RequestOptions().override(55, 55))
                .into(holder.tv_image);
        holder.tv_title.setText(tv.getName());
        holder.tv_description.setText(tv.getOverview());
        holder.tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent moveWithObjectIntent = new Intent(context, DetailTV.class);
                moveWithObjectIntent.putExtra(DetailTV.EXTRA_TV, tvs.get(holder.getAdapterPosition()));
                context.startActivity(moveWithObjectIntent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return this.tvs.size();
    }
}
