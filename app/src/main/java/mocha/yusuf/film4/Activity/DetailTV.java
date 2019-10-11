package mocha.yusuf.film4.Activity;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import mocha.yusuf.film4.Model.TVModel;
import mocha.yusuf.film4.R;

public class DetailTV extends AppCompatActivity {

    public static final String EXTRA_TV = "extra_tv";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_tv);

        TVModel tv_model = getIntent().getParcelableExtra(EXTRA_TV);
        TextView tv_title = findViewById(R.id.tv_title);
        ImageView tv_image = findViewById(R.id.tv_image);
        TextView tv_first_air_date = findViewById(R.id.tv_first_air_date);
        TextView tv_score = findViewById(R.id.tv_score);
        TextView tv_overview = findViewById(R.id.tv_overview);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        tv_title.setText(tv_model.getName());
        Glide.with(this)
                .load(this.getString(R.string.image)+tv_model.getPoster_path())
                .into(tv_image);
        tv_first_air_date.setText(tv_model.getFirst_air_date());
        tv_score.setText(String.valueOf((int)tv_model.getVote_average()*10));
        tv_overview.setText(tv_model.getOverview());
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
