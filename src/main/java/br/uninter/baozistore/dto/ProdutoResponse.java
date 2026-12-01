package br.uninter.baozistore.dto;

import br.uninter.baozistore.model.Produto;

import java.math.BigDecimal;

public record ProdutoResponse(Long id, String nome, BigDecimal preco, Boolean estoque) {

    public static ProdutoResponse de(Produto produto) {
        return new ProdutoResponse(
                produto.getId(),
                produto.getNome(),
                produto.getPreco().setScale(2),
                produto.getEstoque()
        );
    }
}
