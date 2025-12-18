package com.sualoja.service;

import com.sualoja.repository.VendaRepository;
import com.sualoja.repository.ProdutoRepository;
import com.sualoja.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class RelatorioService {

    private final VendaRepository vendaRepository;
    private final ProdutoRepository produtoRepository;
    private final FuncionarioRepository funcionarioRepository;

    public RelatorioService(VendaRepository vendaRepository, ProdutoRepository produtoRepository,
                            FuncionarioRepository funcionarioRepository) {
        this.vendaRepository = vendaRepository;
        this.produtoRepository = produtoRepository;
        this.funcionarioRepository = funcionarioRepository;
    }

    public Map<String, Object> relatorioVendas() {
        Map<String, Object> rel = new HashMap<>();
        rel.put("totalVendas", vendaRepository.count());
        rel.put("valorTotal", vendaRepository.findAll().stream()
                .mapToDouble(v -> v.getValorTotal())
                .sum());
        return rel;
    }

    public Map<String, Object> relatorioEstoque() {
        Map<String, Object> rel = new HashMap<>();
        rel.put("totalProdutos", produtoRepository.count());
        rel.put("produtos", produtoRepository.findAll());
        return rel;
    }

    public Map<String, Object> relatorioSalarios() {
        Map<String, Object> rel = new HashMap<>();
        rel.put("totalFuncionarios", funcionarioRepository.count());
        rel.put("totalSalarios", funcionarioRepository.findAll().stream()
                .mapToDouble(f -> f.getSalario())
                .sum());
        return rel;
    }
}
