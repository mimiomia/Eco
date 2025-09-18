package com.suamente.eco;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tags")
public class Tags {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String nomeTag;

    public Tags(String nomeTag) {
        this.nomeTag = nomeTag;
    }
}
