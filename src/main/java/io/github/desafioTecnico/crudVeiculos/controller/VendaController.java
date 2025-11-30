package io.github.desafioTecnico.crudVeiculos.controller;

import io.github.desafioTecnico.crudVeiculos.dto.VendaRequestDTO;
import io.github.desafioTecnico.crudVeiculos.dto.VendaResponseDTO;
import io.github.desafioTecnico.crudVeiculos.service.VendasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendas")
public class VendaController {
    @Autowired
    private VendasService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('CLIENTE','ADMIN')")
    public ResponseEntity<VendaResponseDTO> criarVenda(@RequestBody VendaRequestDTO request){
        VendaResponseDTO response = service.registrarVenda(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<VendaResponseDTO>> getAll(){
        List<VendaResponseDTO> response = service.listarVendas();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VendaResponseDTO> getVendaById(@PathVariable Long id){
        VendaResponseDTO response = service.getVendaById(id);
        return ResponseEntity.ok(response);
    }

}
