package fiados.service.mapper;

import fiados.controller.dto.prestamo.PrestamoResponse;
import fiados.repository.entity.Prestamo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA)
public interface PrestamoMapper {
    List<PrestamoResponse> toPrestamoResponseList(List<Prestamo> prestamos);

    @Mapping(source = "cliente.nombre", target = "cliente")
    PrestamoResponse toPrestamoResponse(Prestamo prestamo);
}
