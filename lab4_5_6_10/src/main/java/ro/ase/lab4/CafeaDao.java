package ro.ase.lab4;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CafeaDao {
    @Insert
    long insert (Cafea cafea);

    @Query("SELECT * FROM cafele")
    List<Cafea> getAll();

    @Query("SELECT * FROM cafele WHERE tip = :tip")
    List<Cafea> getByTip(String tip);

    @Update
    int update (Cafea cafea);

    @Delete
    int delete(Cafea cafea);

    @Query("SELECT COUNT(*) FROM cafele")
    int count();


}
