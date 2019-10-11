package mocha.yusuf.film4.Activity;

import android.content.Intent;
import android.provider.Settings;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import mocha.yusuf.film4.Model.MovieModel;
import mocha.yusuf.film4.R;

public class DetailMovie extends AppCompatActivity {

    public static final String EXTRA_MOVIE = "extra_movie";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_movie);

        MovieModel movie = getIntent().getParcelableExtra(EXTRA_MOVIE);
        TextView movie_title = findViewById(R.id.movie_title);
        ImageView movie_image = findViewById(R.id.movie_image);
        TextView movie_release_date = findViewById(R.id.movie_release_date);
        TextView movie_score = findViewById(R.id.movie_score);
        TextView movie_overview = findViewById(R.id.movie_overview);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        movie_title.setText(movie.getTitle());
        Glide.with(this)
                .load(this.getString(R.string.image)+movie.getPoster_path())
                .into(movie_image);
        movie_release_date.setText(movie.getRelease_date());
        movie_score.setText(String.valueOf((int)movie.getVote_average()*10));
        movie_overview.setText(movie.getOverview());
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.favorite, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_favorite) {

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
