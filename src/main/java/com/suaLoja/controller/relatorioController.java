package com.sualoja.controller;

import com.sualoja.service.RelatorioService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/relatorios")
public class RelatorioController {

    private final RelatorioService relatorioService;

    public RelatorioController(RelatorioService relatorioService) {
        this.relatorioService = relatorioService;
    }

    @GetMapping("/vendas")
    public Map<String, Object> relatorioVendas() {
        return relatorioService.relatorioVendas();
    }

    @GetMapping("/estoque")
    public Map<String, Object> relatorioEstoque() {
        return relatorioService.relatorioEstoque();
    }

    @GetMapping("/salarios")
    public Map<String, Object> relatorioSalarios() {
        return relatorioService.relatorioSalarios();
    }
}
