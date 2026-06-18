package fiados.service.mapper;

import fiados.controller.dto.cliente.ClienteResponse;
import fiados.repository.entity.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA)
public interface ClienteMapper {

    List<ClienteResponse> toClienteResponseList(List<Cliente> clientes);

    ClienteResponse toClienteResponse(Cliente cliente);
}
