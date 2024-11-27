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

    public TasaAmbientalBean() {
    }

    // Getters y Setters
    public double getDbo() {
        return dbo;
    }

    public void setDbo(double dbo) {
        this.dbo = dbo;
        calcularTasaAmbiental();
    }

    public double getSst() {
        return sst;
    }

    public void setSst(double sst) {
        this.sst = sst;
        calcularTasaAmbiental();
    }

    public double getConsumo() {
        return consumo;
    }

    public void setConsumo(double consumo) {
        this.consumo = consumo;
    }

    public double getCostoInversion() {
        return costoInversion;
    }

    public void setCostoInversion(double costoInversion) {
        this.costoInversion = costoInversion;
    }

    public double getCostoOperacionMantenimiento() {
        return costoOperacionMantenimiento;
    }

    public void setCostoOperacionMantenimiento(double costoOperacionMantenimiento) {
        this.costoOperacionMantenimiento = costoOperacionMantenimiento;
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

    // Métodos de cálculo

    // Cálculo de la Tasa Ambiental
    public void calcularTasaAmbiental() {
        if (consumo > 0) { // Verifica que el consumo sea positivo
            subTotalCostosTasasAmbiental = ((dbo * 205.17) + (sst * 87.73)) / consumo;
        } else {
            subTotalCostosTasasAmbiental = 0; // Si no hay consumo, no hay tasa ambiental
        }
    }

    // Cálculo del Costo Medio de Inversión
    public void calcularCostoInversionMedio() {
        if (consumo > 0) { // Verifica que el consumo sea positivo
            costoInversionMedio = costoInversion / consumo;
        } else {
            costoInversionMedio = 0; // Si no hay consumo, no hay costo medio
        }
    }

    // Cálculo del Costo Medio de Operación y Mantenimiento
    public void calcularCostoOperacionMantenimientoMedio() {
        if (consumo > 0) { // Verifica que el consumo sea positivo
            costoOperacionMantenimientoMedio = costoOperacionMantenimiento / consumo;
        } else {
            costoOperacionMantenimientoMedio = 0; // Si no hay consumo, no hay costo medio
        }
    }
}
