package com.sualoja.service;

import com.sualoja.model.Venda;
import com.sualoja.model.VendaItem;
import com.sualoja.repository.VendaRepository;
import com.sualoja.repository.VendaItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendaService {

    private final VendaRepository vendaRepository;
    private final VendaItemRepository vendaItemRepository;

    public VendaService(VendaRepository vendaRepository, VendaItemRepository vendaItemRepository) {
        this.vendaRepository = vendaRepository;
        this.vendaItemRepository = vendaItemRepository;
    }

    // Salvar venda e seus itens
    public Venda salvar(Venda venda) {
        // Calcula valor total
        double total = 0;
        for (VendaItem item : venda.getItens()) {
            item.setPrecoUnitario(item.getProduto().getPreco());
            total += item.getPrecoUnitario() * item.getQuantidade();
        }
        venda.setValorTotal(total);

        // Salva venda (cascade salva itens também)
        return vendaRepository.save(venda);
    }

    public List<Venda> listarTodos() {
        return vendaRepository.findAll();
    }

    public Venda buscarPorId(Long id) {
        return vendaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venda não encontrada"));
    }

    public void deletar(Long id) {
        vendaRepository.deleteById(id);
    }
}
