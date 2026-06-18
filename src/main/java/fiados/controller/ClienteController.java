package fiados.controller;

import fiados.controller.dto.cliente.ClienteRequest;
import fiados.controller.dto.cliente.ClienteResponse;
import fiados.service.ClienteService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteController {
    private final ClienteService clienteService;

    @Inject
    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GET
    public List<ClienteResponse> obtenerClientes(){
        return clienteService.obtenerClientes();
    }

    @POST
    public ClienteResponse crearCliente(ClienteRequest clienteRequest){
        return clienteService.guardarCliente(clienteRequest);
    }
}
