package dev.lucasmartins.CadastroDeNinjas.Ninjas;

import dev.lucasmartins.CadastroDeNinjas.Missoes.MissaoModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NinjaDTO {

    private Long id;
    private String nome;
    private String email;
    private Integer idade;
    private String rank;
    private MissaoModel missao;

}
