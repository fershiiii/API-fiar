package fiados.repository;

import fiados.repository.entity.Prestamo;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.ApplicationScoped;

import java.lang.reflect.Parameter;
import java.util.List;
import java.util.Map;

@ApplicationScoped
public class PrestamoRepository implements PanacheRepository<Prestamo> {
    public List<Prestamo> obtenerPrestamosCliente(Long id){
        return find("cliente_id = :clienteId", Map.of("clienteId", id)).list();
    }
}
