package com.suamente.eco;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;

@Entity(tableName = "trecho_tags",
        primaryKeys = {"trechoId", "tagId"},
        foreignKeys = {
                @ForeignKey(
                        entity = Trechos.class,
                        parentColumns = "id",
                        childColumns = "trechoId"
                ),
                @ForeignKey(
                        entity = Tags.class,
                        parentColumns = "id",
                        childColumns = "tagId"
                )
        },
        indices = {
                @Index(value = {"trechoId"}),
                @Index(value = {"tagId"})
        })
public class TrechoTags {
    public int trechoId;
    public int tagId;
}
