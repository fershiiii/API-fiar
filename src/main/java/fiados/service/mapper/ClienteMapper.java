package fiados.service.mapper;

import fiados.controller.dto.cliente.ClienteRequest;
import fiados.controller.dto.cliente.ClienteResponse;
import fiados.repository.entity.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = "jakarta")
public interface ClienteMapper {

    List<ClienteResponse> toClienteResponseList(List<Cliente> clientes);

    ClienteResponse toClienteResponse(Cliente cliente);

    Cliente toCliente(ClienteRequest clienteRequest);
}
