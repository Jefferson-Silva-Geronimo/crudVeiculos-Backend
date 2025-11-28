package io.github.desafioTecnico.crudVeiculos.controller;

import io.github.desafioTecnico.crudVeiculos.dto.VeiculoRequestDTO;
import io.github.desafioTecnico.crudVeiculos.dto.VeiculoResponseDTO;
import io.github.desafioTecnico.crudVeiculos.service.VeiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/veiculos")
@CrossOrigin(origins = "*")
public class VeiculoController {
    @Autowired
    private VeiculoService service;

    @PostMapping()
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<VeiculoResponseDTO> save(@RequestBody VeiculoRequestDTO request){
        VeiculoResponseDTO response = service.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<VeiculoResponseDTO> update(@PathVariable Long id, @RequestBody VeiculoRequestDTO request){
        VeiculoResponseDTO response = service.update(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VeiculoResponseDTO> getVeiculo(@PathVariable long id){
        VeiculoResponseDTO response = service.getById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping()
    public ResponseEntity<List<VeiculoResponseDTO>> getAll(){
        List<VeiculoResponseDTO> response = service.getAll();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
