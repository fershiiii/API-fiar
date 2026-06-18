package fiados.controller;

import fiados.controller.dto.prestamo.PrestamoResponse;
import fiados.service.PrestamoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/prestamos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PrestamoController {

    private final PrestamoService prestamoService;

    @Inject
    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @GET
    public List<PrestamoResponse> obtenerPrestamos(){
        return prestamoService.obtenerPrestamos();
    }
}
