package mocha.yusuf.film4.Database;

import android.arch.lifecycle.LiveData;
import android.arch.persistence.room.Delete;
import android.arch.persistence.room.Insert;
import android.arch.persistence.room.OnConflictStrategy;
import android.arch.persistence.room.Query;

import java.util.List;

import mocha.yusuf.film4.Model.TVModel;

public interface TVDao {
    @Query("SELECT * from TVs ORDER BY name ASC")
    LiveData<List<TVModel>> getMovies();

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertMovie(TVModel tvModel);

    @Delete
    void deleteMovie(TVModel tvModel);

    @Query("DELETE FROM TVs")
    void deleteAllMovie();
}
