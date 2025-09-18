package com.suamente.eco;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import android.content.Context;
import androidx.room.Room;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Midias.class, Trechos.class, Tags.class, TrechoTags.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    public abstract MidiasDao midiasDao();
    public abstract TrechosDao trechosDao();
    public abstract TagsDao tagsDao();
    private static volatile AppDatabase INSTANCE;


    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);


    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "app_database")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}