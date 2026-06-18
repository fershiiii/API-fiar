package fiados.service;

import fiados.controller.dto.cliente.ClienteRequest;
import fiados.controller.dto.cliente.ClienteResponse;
import fiados.repository.ClienteRepository;
import fiados.repository.entity.Cliente;
import fiados.service.mapper.ClienteMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class ClienteService {
    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    @Inject
    public ClienteService(ClienteRepository clienteRepository, ClienteMapper clienteMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }

    public List<ClienteResponse> obtenerClientes(){
        List<Cliente> clientes = clienteRepository.listAll();

        return clienteMapper.toClienteResponseList(clientes);
    }

    @Transactional
    public ClienteResponse guardarCliente(ClienteRequest clienteRequest){
        Cliente cliente = clienteMapper.toCliente(clienteRequest);

        cliente.setActivo(true);

        clienteRepository.persist(cliente);

        ClienteResponse clienteResponse = clienteMapper.toClienteResponse(cliente);
        return  clienteResponse;
    }
}
