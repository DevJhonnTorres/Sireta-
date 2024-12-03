import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.io.Serializable;

@ManagedBean(name = "tasaAmbientalBean")
@ViewScoped
public class TasaAmbientalBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private double dbo = 0;
    private double sst = 0; 
    private double consumo = 0; 
    private double subTotalCostosTasasAmbiental;

    private double costoInversion = 0; // Valor ingresado
    private double costoOperacionMantenimiento = 0; // Valor ingresado
    private double costoInversionMedio;
    private double costoOperacionMantenimientoMedio;

    private double subTotalCostosAdministrativos = 0; // Nuevo atributo
    private double totalCostosTarifa; // Atributo para el total

    public TasaAmbientalBean() {
    }

    // Getters y Setters
    public double getDbo() {
        return dbo;
    }

    public void setDbo(double dbo) {
        this.dbo = dbo;
        calcularTasaAmbiental();
        calcularTotalCostosTarifa();
    }

    public double getSst() {
        return sst;
    }

    public void setSst(double sst) {
        this.sst = sst;
        calcularTasaAmbiental();
        calcularTotalCostosTarifa();
    }

    public double getConsumo() {
        return consumo;
    }

    public void setConsumo(double consumo) {
        this.consumo = consumo;
        calcularTasaAmbiental();
        calcularCostoInversionMedio();
        calcularCostoOperacionMantenimientoMedio();
        calcularTotalCostosTarifa();
    }

    public double getCostoInversion() {
        return costoInversion;
    }

    public void setCostoInversion(double costoInversion) {
        this.costoInversion = costoInversion;
        calcularCostoInversionMedio();
        calcularTotalCostosTarifa();
    }

    public double getCostoOperacionMantenimiento() {
        return costoOperacionMantenimiento;
    }

    public void setCostoOperacionMantenimiento(double costoOperacionMantenimiento) {
        this.costoOperacionMantenimiento = costoOperacionMantenimiento;
        calcularCostoOperacionMantenimientoMedio();
        calcularTotalCostosTarifa();
    }

    public double getSubTotalCostosTasasAmbiental() {
        return subTotalCostosTasasAmbiental;
    }

    public double getCostoInversionMedio() {
        return costoInversionMedio;
    }

    public double getCostoOperacionMantenimientoMedio() {
        return costoOperacionMantenimientoMedio;
    }

    public double getSubTotalCostosAdministrativos() {
        return subTotalCostosAdministrativos;
    }

    public void setSubTotalCostosAdministrativos(double subTotalCostosAdministrativos) {
        this.subTotalCostosAdministrativos = subTotalCostosAdministrativos;
        calcularTotalCostosTarifa();
    }

    public double getTotalCostosTarifa() {
        return totalCostosTarifa;
    }

    // Métodos de cálculo

    // Cálculo de la Tasa Ambiental
    public void calcularTasaAmbiental() {
        if (consumo > 0) {
            subTotalCostosTasasAmbiental = ((dbo * 205.17) + (sst * 87.73)) / consumo;
        } else {
            subTotalCostosTasasAmbiental = 0;
        }
    }

    // Cálculo del Costo Medio de Inversión
    public void calcularCostoInversionMedio() {
        if (consumo > 0) {
            costoInversionMedio = costoInversion / consumo;
        } else {
            costoInversionMedio = 0;
        }
    }

    // Cálculo del Costo Medio de Operación y Mantenimiento
    public void calcularCostoOperacionMantenimientoMedio() {
        if (consumo > 0) {
            costoOperacionMantenimientoMedio = costoOperacionMantenimiento / consumo;
        } else {
            costoOperacionMantenimientoMedio = 0;
        }
    }

    // Cálculo del Total de Tarifas
    public void calcularTotalCostosTarifa() {
        totalCostosTarifa = subTotalCostosTasasAmbiental 
                + costoOperacionMantenimientoMedio 
                + costoInversionMedio 
                + subTotalCostosAdministrativos;
    }
}
