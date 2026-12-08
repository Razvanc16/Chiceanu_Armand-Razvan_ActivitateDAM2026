package ro.ase.lab4;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Cafea.class}, version = 1, exportSchema = false)

public abstract class CafeaDataBase extends RoomDatabase {
    public abstract CafeaDao cafeaDao();
    private static volatile CafeaDataBase instance;
    public static CafeaDataBase getInstance(Context context) {
        if (instance == null) {
            synchronized (CafeaDataBase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(context.getApplicationContext(),
                                    CafeaDataBase.class, "cafele.db")
                            .fallbackToDestructiveMigration(true)
                            .build();
                }
            }
        }
        return instance;
    }
}
