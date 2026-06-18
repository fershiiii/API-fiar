package fiados.service;

import fiados.controller.dto.prestamo.PrestamoResponse;
import fiados.repository.PrestamoRepository;
import fiados.repository.entity.Prestamo;

import fiados.service.mapper.PrestamoMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class PrestamoService {
    private final PrestamoRepository prestamoRepository;
    private final PrestamoMapper prestamoMapper;

    @Inject
    public PrestamoService( PrestamoRepository prestamoRepository, PrestamoMapper prestamoMapper) {
        this.prestamoRepository = prestamoRepository;
        this.prestamoMapper = prestamoMapper;
    }

    public List<PrestamoResponse> obtenerPrestamos(){
        List<Prestamo> prestamos = prestamoRepository.listAll();

        return prestamoMapper.toPrestamoResponseList(prestamos);
    }


}
