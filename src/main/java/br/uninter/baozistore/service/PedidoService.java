package br.uninter.baozistore.service;

import br.uninter.baozistore.dto.PedidoRequest;
import br.uninter.baozistore.dto.PedidoResponse;
import br.uninter.baozistore.erro.RecursoNaoEncontradoException;
import br.uninter.baozistore.model.Cliente;
import br.uninter.baozistore.model.Pedido;
import br.uninter.baozistore.model.Produto;
import br.uninter.baozistore.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidos;
    private final ClienteService clientes;
    private final ProdutoService produtos;

    public PedidoService(PedidoRepository pedidos, ClienteService clientes, ProdutoService produtos) {
        this.pedidos = pedidos;
        this.clientes = clientes;
        this.produtos = produtos;
    }

    @Transactional
    public PedidoResponse criar(PedidoRequest request) {
        Cliente cliente = clientes.carregar(request.clienteId());
        Produto produto = produtos.carregar(request.produtoId());
        Pedido salvo = pedidos.save(new Pedido(cliente, produto, request.quantidade()));
        return PedidoResponse.de(salvo);
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> listar() {
        return pedidos.findAll().stream().map(PedidoResponse::de).toList();
    }

    @Transactional(readOnly = true)
    public PedidoResponse buscar(Long id) {
        return PedidoResponse.de(carregar(id));
    }

    @Transactional
    public void excluir(Long id) {
        pedidos.delete(carregar(id));
    }

    private Pedido carregar(Long id) {
        return pedidos.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Pedido", id));
    }
}
