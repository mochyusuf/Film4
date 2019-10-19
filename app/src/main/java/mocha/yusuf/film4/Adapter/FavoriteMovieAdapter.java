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

import mocha.yusuf.film4.Activity.DetailMovie;
import mocha.yusuf.film4.Model.MovieModel;
import mocha.yusuf.film4.R;

public class FavoriteMovieAdapter extends RecyclerView.Adapter<FavoriteMovieAdapter.ViewHolder>{
    private Context context;
    private ArrayList<MovieModel> movies;

    public void setMovies(ArrayList<MovieModel> movies) {
        this.movies = movies;
    }

    public FavoriteMovieAdapter(Context context) {
        this.context = context;
        movies = new ArrayList<>();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView movie_title;
        private TextView movie_description;
        private ImageView movie_image;
        private RelativeLayout movie;

        ViewHolder(View view) {
            super(view);
            movie_title = view.findViewById(R.id.movie_title);
            movie_description = view.findViewById(R.id.movie_description);
            movie_image = view.findViewById(R.id.movie_image);
            movie = view.findViewById(R.id.movie);
        }
    }

    @NonNull
    @Override
    public FavoriteMovieAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_row_movie, viewGroup, false);
        return new FavoriteMovieAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final FavoriteMovieAdapter.ViewHolder holder, int position) {
        MovieModel movie = this.movies.get(position);
        Glide.with(holder.itemView.getContext())
                .load(context.getString(R.string.image)+movie.getPoster_path())
                .apply(new RequestOptions().override(55, 55))
                .into(holder.movie_image);
        holder.movie_title.setText(movie.getTitle());
        holder.movie_description.setText(movie.getOverview());
        holder.movie.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent moveWithObjectIntent = new Intent(context, DetailMovie.class);
                moveWithObjectIntent.putExtra(DetailMovie.EXTRA_MOVIE, movies.get(holder.getAdapterPosition()));
                context.startActivity(moveWithObjectIntent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return this.movies.size();
    }
}
