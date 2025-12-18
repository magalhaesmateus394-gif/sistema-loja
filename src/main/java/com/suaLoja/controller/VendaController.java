package com.sualoja.controller;

import com.sualoja.model.Venda;
import com.sualoja.service.VendaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendas")
public class VendaController {

    private final VendaService vendaService;

    public VendaController(VendaService vendaService) {
        this.vendaService = vendaService;
    }

    @PostMapping
    public Venda criarVenda(@RequestBody Venda venda) {
        return vendaService.salvar(venda);
    }

    @GetMapping
    public List<Venda> listarVendas() {
        return vendaService.listarTodos();
    }

    @GetMapping("/{id}")
    public Venda buscarPorId(@PathVariable Long id) {
        return vendaService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletarVenda(@PathVariable Long id) {
        vendaService.deletar(id);
    }
}
