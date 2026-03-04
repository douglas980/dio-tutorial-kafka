package dio.expertostech.tutorial.rest.kafka.controller;

import dio.expertostech.tutorial.rest.kafka.data.PedidoData;
import dio.expertostech.tutorial.rest.kafka.response.ApiResponse;
import dio.expertostech.tutorial.rest.kafka.services.RegistraEventoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor

public class PedidosController {

    private final RegistraEventoService eventoService;

    @PostMapping(path = "/api/salva-pedido")
    public ResponseEntity<ApiResponse> SalvarPedido(@RequestBody PedidoData pedido){
        eventoService.adicionarEvento("SalvarPedido", pedido);

        ApiResponse response = new ApiResponse(
                "Pedido enviado para processamento com sucesso",
                200,
                LocalDateTime.now()
        );

        return ResponseEntity.ok(response);
    }
}
