package com.suamente.eco;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "midias")
public class Midias {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String titulo;
    public String tipoMidia; // "livro", "filme", "música"
    public String autorDiretorArtista;
    public int ano;

    public Midias(String titulo, String tipoMidia, String autorDiretorArtista, int ano) {
        this.titulo = titulo;
        this.tipoMidia = tipoMidia;
        this.autorDiretorArtista = autorDiretorArtista;
        this.ano = ano;
    }
}