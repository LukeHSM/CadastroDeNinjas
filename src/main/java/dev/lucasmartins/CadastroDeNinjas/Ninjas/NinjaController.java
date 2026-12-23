package dev.lucasmartins.CadastroDeNinjas.Ninjas;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/ninjas")
public class NinjaController {

    private final NinjaService ninjaService;

    public NinjaController(NinjaService ninjaService) {
        this.ninjaService = ninjaService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<NinjaDTO>> listarNinjas(){
        List<NinjaDTO> listaDTO = ninjaService.listarNinjas();
        return ResponseEntity.ok(listaDTO);
    }

    @GetMapping("/listar/{id}")
    public ResponseEntity<?> buscarPorID(@PathVariable Long id){

        NinjaDTO ninjaID = ninjaService.buscarNinjaPorID(id);

        if (ninjaID != null){
            return ResponseEntity.status(HttpStatus.FOUND)
                    .body(ninjaID);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Ninja (id: " + id + ") não encontrado(a)!");
        }
    }

    @PostMapping("/criar")
    public ResponseEntity<String> criarNinja(@RequestBody NinjaDTO ninja){
        NinjaDTO novoNinja = ninjaService.criarNinja(ninja);
        return ResponseEntity.status(HttpStatus.CREATED).body("Ninja criado(a) com sucesso: " + novoNinja.getNome() + ", ID: " + novoNinja.getId() + "!");
    }

    @PutMapping("/alterar/{id}")
    public ResponseEntity<?> alterarNinja(@PathVariable Long id, @RequestBody NinjaDTO ninjaAtualizado){
        NinjaDTO ninjaID = ninjaService.alterarNinja(id, ninjaAtualizado);

        if (ninjaID != null){
            return ResponseEntity.ok("Ninja criado(a) com sucesso: " + ninjaID.getNome() + ", ID: " + ninjaID.getId() + "!");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Ninja (id: " + id + ") não encontrado(a)!");
        }
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<String> deletarNinja(@PathVariable Long id){

        NinjaDTO ninjaID = ninjaService.buscarNinjaPorID(id);

        if (ninjaID != null){
            String ninja = ninjaService.buscarNinjaPorID(id).getNome();
            ninjaService.deletarNinja(id);
            return ResponseEntity.ok("Ninja " + ninja + " deletado(a) com sucesso!");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Ninja (id: " + id + ") não encontrado(a)!");
        }
    }

}
