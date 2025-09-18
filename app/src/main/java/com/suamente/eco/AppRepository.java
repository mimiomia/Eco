package com.suamente.eco;

import android.content.Context;
import java.util.List;

public class AppRepository {

    private final MidiasDao midiasDao;
    private final TrechosDao trechosDao;
    private final TagsDao tagsDao;

    public AppRepository(Context context) {
        AppDatabase db = AppDatabase.getDatabase(context);
        this.midiasDao = db.midiasDao();
        this.trechosDao = db.trechosDao();
        this.tagsDao = db.tagsDao();
    }

    // Métodos para Mídias
    public void insertMidia(Midias midia) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            midiasDao.insert(midia);
        });
    }

    public List<Midias> getAllMidias() {
        return midiasDao.getAllMidias();
    }

    // Métodos para Trechos
    public void insertTrecho(Trechos trecho) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            trechosDao.insert(trecho);
        });
    }

    public List<Trechos> getAllTrechos() {
        return trechosDao.getAllTrechos();
    }

    // Métodos para Tags
    public void insertTag(Tags tag) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            tagsDao.insert(tag);
        });
    }

    public List<Tags> getAllTags() {
        return tagsDao.getAllTags();
    }
}
