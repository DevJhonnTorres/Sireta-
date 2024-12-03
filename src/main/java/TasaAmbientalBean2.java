@ManagedBean
@ViewScoped
public class TasaAmbientalBean2 {
    private BigDecimal subTotalCostosTasasAmbiental;
    private BigDecimal costoOperacionMantenimientoMedio;
    private BigDecimal costoInversionMedio;
    private BigDecimal subTotalCostosAdministrativos;
    private BigDecimal totalCostosTarifa;

    // Método para calcular el total de los costos
    public void calcularTotalCostosTarifa() {
        totalCostosTarifa = (subTotalCostosTasasAmbiental != null ? subTotalCostosTasasAmbiental : BigDecimal.ZERO)
                .add(costoOperacionMantenimientoMedio != null ? costoOperacionMantenimientoMedio : BigDecimal.ZERO)
                .add(costoInversionMedio != null ? costoInversionMedio : BigDecimal.ZERO)
                .add(subTotalCostosAdministrativos != null ? subTotalCostosAdministrativos : BigDecimal.ZERO);
    }

    // Getters y setters
    public BigDecimal getSubTotalCostosTasasAmbiental() {
        return subTotalCostosTasasAmbiental;
    }

    public void setSubTotalCostosTasasAmbiental(BigDecimal subTotalCostosTasasAmbiental) {
        this.subTotalCostosTasasAmbiental = subTotalCostosTasasAmbiental;
    }

    public BigDecimal getCostoOperacionMantenimientoMedio() {
        return costoOperacionMantenimientoMedio;
    }

    public void setCostoOperacionMantenimientoMedio(BigDecimal costoOperacionMantenimientoMedio) {
        this.costoOperacionMantenimientoMedio = costoOperacionMantenimientoMedio;
    }

    public BigDecimal getCostoInversionMedio() {
        return costoInversionMedio;
    }

    public void setCostoInversionMedio(BigDecimal costoInversionMedio) {
        this.costoInversionMedio = costoInversionMedio;
    }

    public BigDecimal getSubTotalCostosAdministrativos() {
        return subTotalCostosAdministrativos;
    }

    public void setSubTotalCostosAdministrativos(BigDecimal subTotalCostosAdministrativos) {
        this.subTotalCostosAdministrativos = subTotalCostosAdministrativos;
    }

    public BigDecimal getTotalCostosTarifa() {
        return totalCostosTarifa;
    }

    public void setTotalCostosTarifa(BigDecimal totalCostosTarifa) {
        this.totalCostosTarifa = totalCostosTarifa;
    }
}
