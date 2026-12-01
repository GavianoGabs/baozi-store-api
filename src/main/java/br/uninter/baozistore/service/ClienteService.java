package br.uninter.baozistore.service;

import br.uninter.baozistore.dto.ClienteRequest;
import br.uninter.baozistore.dto.ClienteResponse;
import br.uninter.baozistore.erro.RecursoNaoEncontradoException;
import br.uninter.baozistore.model.Cliente;
import br.uninter.baozistore.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clientes;

    public ClienteService(ClienteRepository clientes) {
        this.clientes = clientes;
    }

    @Transactional
    public ClienteResponse criar(ClienteRequest request) {
        Cliente salvo = clientes.save(new Cliente(request.nome().trim(), request.clienteDesde()));
        return ClienteResponse.de(salvo);
    }

    @Transactional(readOnly = true)
    public List<ClienteResponse> listar() {
        return clientes.findAll().stream().map(ClienteResponse::de).toList();
    }

    @Transactional(readOnly = true)
    public ClienteResponse buscar(Long id) {
        return ClienteResponse.de(carregar(id));
    }

    @Transactional
    public void excluir(Long id) {
        clientes.delete(carregar(id));
    }

    Cliente carregar(Long id) {
        return clientes.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Cliente", id));
    }
}
