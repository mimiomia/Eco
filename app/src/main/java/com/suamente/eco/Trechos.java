package com.suamente.eco;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;
import static androidx.room.ForeignKey.CASCADE;

@Entity(tableName = "trechos",
        foreignKeys = @ForeignKey(
                entity = Midias.class,
                parentColumns = "id",
                childColumns = "midiaId",
                onDelete = CASCADE
        ))
public class Trechos {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String textoTrecho;
    public String anotacoesPessoais;
    public String pagina;
    public int midiaId; // Chave estrangeira para a tabela Midias

    public Trechos(String textoTrecho, String anotacoesPessoais, String pagina, int midiaId) {
        this.textoTrecho = textoTrecho;
        this.anotacoesPessoais = anotacoesPessoais;
        this.pagina = pagina;
        this.midiaId = midiaId;
    }
}
