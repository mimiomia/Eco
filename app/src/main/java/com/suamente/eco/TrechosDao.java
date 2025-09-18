package com.suamente.eco;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;

import java.util.List;

@Dao
public interface TrechosDao {
    @Insert
    void insert(Trechos trecho);

    @Query("SELECT * FROM trechos")
    List<Trechos> getAllTrechos();

    // Outros métodos de busca para filtros q vou criar
    @Query("SELECT * FROM trechos WHERE midiaId = :midiaId")
    List<Trechos> getTrechosByMidia(int midiaId);

    @Query("SELECT T.* FROM trechos AS T INNER JOIN trecho_tags AS TT ON T.id = TT.trechoId WHERE TT.tagId = :tagId")
    List<Trechos> getTrechosByTagId(int tagId);

    @Query("UPDATE trechos SET anotacoesPessoais = :anotacoes WHERE id = :trechoId")
    void updateAnotacoesPessoais(int trechoId, String anotacoes);
}
