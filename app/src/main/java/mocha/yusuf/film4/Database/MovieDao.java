package mocha.yusuf.film4.Database;

import android.arch.lifecycle.LiveData;
import android.arch.persistence.room.Dao;
import android.arch.persistence.room.Delete;
import android.arch.persistence.room.Insert;
import android.arch.persistence.room.OnConflictStrategy;
import android.arch.persistence.room.Query;

import java.util.List;

import mocha.yusuf.film4.Model.MovieModel;

@Dao
public interface MovieDao {
    @Query("SELECT * from Movies ORDER BY title ASC")
    LiveData<List<MovieModel>> getMovies();

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertMovie(MovieModel movieModel);

    @Delete
    void deleteMovie(MovieModel movieModel);

    @Query("DELETE FROM Movies")
    void deleteAllMovie();
}
