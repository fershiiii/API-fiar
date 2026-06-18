package fiados.controller.dto.prestamo;

import java.time.LocalDateTime;

public class PrestamoResponse {
    private Long id;

    private LocalDateTime fechaPrestamo;

    private Double monto;

    private String cliente;

    public PrestamoResponse(Long id, LocalDateTime fechaPrestamo, Double monto, String cliente) {
        this.id = id;
        this.fechaPrestamo = fechaPrestamo;
        this.monto = monto;
        this.cliente = cliente;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDateTime fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
}
