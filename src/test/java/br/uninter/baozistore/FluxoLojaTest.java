package br.uninter.baozistore;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class FluxoLojaTest {

    @Autowired
    private TestRestTemplate http;

    @Test
    void cadastraClienteProdutoEPedidoComOsDadosDoEstudoDeCaso() {
        ResponseEntity<Map> cliente = http.postForEntity("/api/clientes", Map.of(
                "nome", "GabriellaGaviano4665125",
                "clienteDesde", "2025-09-02"
        ), Map.class);
        assertThat(cliente.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(cliente.getBody()).containsEntry("nome", "GabriellaGaviano4665125");

        ResponseEntity<Map> produto = http.postForEntity("/api/produtos", Map.of(
                "nome", "Baozi de Camarão com Cebolinha",
                "preco", 19.90,
                "estoque", true
        ), Map.class);
        assertThat(produto.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(produto.getBody()).containsEntry("nome", "Baozi de Camarão com Cebolinha");

        ResponseEntity<Map> pedido = http.postForEntity("/api/pedidos", Map.of(
                "clienteId", cliente.getBody().get("id"),
                "produtoId", produto.getBody().get("id"),
                "quantidade", 4
        ), Map.class);
        assertThat(pedido.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(pedido.getBody()).containsEntry("quantidade", 4);
        assertThat(new BigDecimal(pedido.getBody().get("valorTotal").toString())).isEqualByComparingTo("79.60");

        ResponseEntity<Void> exclusao = http.exchange(
                "/api/pedidos/" + pedido.getBody().get("id"),
                org.springframework.http.HttpMethod.DELETE,
                null,
                Void.class
        );
        assertThat(exclusao.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
    }
}
