package com.suamente.eco;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Delete;

import java.util.List;

@Dao
public interface TagsDao {
    @Insert
    void insert(Tags tag);

    @Query("SELECT * FROM tags")
    List<Tags> getAllTags();

    @Query("SELECT id FROM tags WHERE nomeTag = :nome")
    int getTagIdByName(String nome);

    @Delete
    void delete(Tags tag);
}
