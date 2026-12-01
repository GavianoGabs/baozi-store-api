package br.uninter.baozistore.dto;

import br.uninter.baozistore.model.Cliente;

import java.time.LocalDate;

public record ClienteResponse(Long id, String nome, LocalDate clienteDesde) {

    public static ClienteResponse de(Cliente cliente) {
        return new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getClienteDesde());
    }
}
