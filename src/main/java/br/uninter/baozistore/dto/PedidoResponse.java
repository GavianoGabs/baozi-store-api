package br.uninter.baozistore.dto;

import br.uninter.baozistore.model.Pedido;

import java.math.BigDecimal;

public record PedidoResponse(
        Long id,
        Integer quantidade,
        BigDecimal valorTotal,
        ClienteResponse cliente,
        ProdutoResponse produto
) {

    public static PedidoResponse de(Pedido pedido) {
        BigDecimal total = pedido.getProduto().getPreco()
                .multiply(BigDecimal.valueOf(pedido.getQuantidade()))
                .setScale(2);
        return new PedidoResponse(
                pedido.getId(),
                pedido.getQuantidade(),
                total,
                ClienteResponse.de(pedido.getCliente()),
                ProdutoResponse.de(pedido.getProduto())
        );
    }
}
