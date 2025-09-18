package com.suamente.eco;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface MidiasDao {
    @Insert
    void insert(Midias midia);

    @Query("SELECT * FROM midias")
    List<Midias> getAllMidias();

    @Query("SELECT * FROM midias WHERE id = :id")
    Midias getMidiaById(int id);
}
