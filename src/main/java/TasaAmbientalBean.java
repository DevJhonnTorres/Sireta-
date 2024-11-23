import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.io.Serializable;

@ManagedBean(name = "tasaAmbientalBean")
@ViewScoped
public class TasaAmbientalBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private double dbo = 0; // Inicializado en 0
    private double sst = 0; // Inicializado en 0
    private double consumo = 0; // Inicializado en 0
    private double subTotalCostosTasasAmbiental;

    // Constructor sin argumentos
    public TasaAmbientalBean() {
        // No se calcula nada en el constructor, depende de los valores digitados.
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
        calcularTasaAmbiental();
    }

    public double getSubTotalCostosTasasAmbiental() {
        return subTotalCostosTasasAmbiental;
    }

    public void calcularTasaAmbiental() {
        if (consumo > 0) { // Verifica que el consumo sea positivo
            subTotalCostosTasasAmbiental = ((dbo * 205.17) + (sst * 87.73)) / consumo;
        } else {
            subTotalCostosTasasAmbiental = 0; // Si no hay consumo, no hay tasa ambiental
        }
    }
}
