package br.uninter.baozistore.service;

import br.uninter.baozistore.dto.ProdutoRequest;
import br.uninter.baozistore.dto.ProdutoResponse;
import br.uninter.baozistore.erro.RecursoNaoEncontradoException;
import br.uninter.baozistore.model.Produto;
import br.uninter.baozistore.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtos;

    public ProdutoService(ProdutoRepository produtos) {
        this.produtos = produtos;
    }

    @Transactional
    public ProdutoResponse criar(ProdutoRequest request) {
        Produto salvo = produtos.save(new Produto(
                request.nome().trim(),
                request.preco(),
                request.estoque()
        ));
        return ProdutoResponse.de(salvo);
    }

    @Transactional(readOnly = true)
    public List<ProdutoResponse> listar() {
        return produtos.findAll().stream().map(ProdutoResponse::de).toList();
    }

    @Transactional(readOnly = true)
    public ProdutoResponse buscar(Long id) {
        return ProdutoResponse.de(carregar(id));
    }

    @Transactional
    public void excluir(Long id) {
        produtos.delete(carregar(id));
    }

    Produto carregar(Long id) {
        return produtos.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Produto", id));
    }
}
