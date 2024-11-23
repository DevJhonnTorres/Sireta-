package co.com.arcosoft.modelo.dto;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class ListaRecursosCalculadosDTO {
    private String nombreRecurso;
    private Double valorUnitario;
    private Double cantidad;
    private String tipoRecurso;
    private Double vrMes;
    private String vrAnio;
    private Double caudalValor = 0.25;
    private Double dedicacion;
    private Integer numeroSuscriptores = 1500;
    private Double cantidadOriginal;
	private double valorUnidad;

    //Manejar esto de otra forma por categoria
    private static final List<String> EXCEPCIONES = Arrays.asList(
            "Papelería", "Servicio de agua", "Servicio de energía eléctrica",
            "Análisis de laboratorio/año", "Compra de insumos de aseo"
    );
    // Constructor
    public ListaRecursosCalculadosDTO(String nombreRecurso, double valorUnitario, String tipoRecurso, double cantidadOriginal) {
        this.nombreRecurso = nombreRecurso;
        this.valorUnitario = valorUnitario;
        this.tipoRecurso = tipoRecurso;
        this.cantidadOriginal = cantidadOriginal;
        calcularDedicacion();
        calcularCantidad();
        calcularPapeleria();
        calcularValores();
    }

    // Método para calcular Vr/mes y Vr/año
    private void calcularValores() {
        if(EXCEPCIONES.contains(nombreRecurso)) {
            this.vrMes = valorUnitario;
        }            else {
            this.vrMes = valorUnitario * cantidad * dedicacion;
        }
        BigDecimal valorAnual = BigDecimal.valueOf(vrMes).multiply(BigDecimal.valueOf(12));
        this.vrAnio = valorAnual.toPlainString();
    }

    // =SI(caudalValor <0,01;0,125;SI(caudalValor <0,09;0,25;SI(caudalValor <0,7;0,5;SI(caudalValor >0,7;0,5))))
    private void calcularDedicacion() {
        switch (tipoRecurso) {
            case "uasb_circular":
                if (caudalValor < 0.01) {
                    dedicacion = 0.125;
                } else if (caudalValor < 0.09) {
                    dedicacion = 0.25;
                } else if (caudalValor < 0.7) {
                    dedicacion = 0.5;
                } else {
                    dedicacion = 1.0;
                }
                break;
            case "sedimentador_pri":
                if (caudalValor < 0.01) {
                    dedicacion = 0.125;
                } else if (caudalValor < 0.09) {
                    dedicacion = 0.25;
                } else if (caudalValor < 0.7) {
                    dedicacion = 0.5;
                } else {
                    dedicacion = 0.5;
                }
                break;
            case "laguna_altat":
            case "tanque_sep":
                if (caudalValor < 0.01) {
                    dedicacion = 0.25;
                } else if (caudalValor < 0.09) {
                    dedicacion = 0.5;
                } else if (caudalValor < 0.7) {
                    dedicacion = 0.75;
                } else {
                    dedicacion = 1.0;
                }
                break;
            case "facultiva_Bafles":
            case "humedal":
            case "filtro_anaero":
            case "Biodigestor":
                if (caudalValor < 0.01) {
                    dedicacion = 0.125;
                } else if (caudalValor < 0.09) {
                    dedicacion = 0.25;
                } else if (caudalValor < 0.7) {
                    dedicacion = 0.25;
                } else {
                    dedicacion = 0.25;
                }
                break;
            case "Colectores_Secun":
            case "Fpercolador":
            case "sedi_secundario":
            case "lodos_lactivados":
            default:
                dedicacion = 0.0;
        }
    }


    //=SI(caudalValor<0,01;0,125;SI(caudalValor<0,09;0,25;SI(caudalValor<0,7;0,5;SI(caudalValor>0,7;1))))
    private void calcularCantidad() {
        if (caudalValor < 0.01) {
            cantidad = 0.125;
        } else if (caudalValor < 0.09) {
            cantidad = 0.25;
        } else if (caudalValor < 0.7) {
            cantidad = 0.5;
        } else {
            cantidad = 1.0;
        }
    }
    private void calcularPapeleria() {
        //  recursos específicos para los que se aplica
        List<String> recursosEspecificos = Arrays.asList("tanque sep", "laat", "uasb", "sed primario");
        
        if (recursosEspecificos.contains(nombreRecurso.toLowerCase())) {
            this.cantidad = numeroSuscriptores.doubleValue(); // Número de suscriptores
            this.valorUnidad = 50.0; // Valor unidad fijo
            this.vrMes = this.cantidad * this.valorUnidad; // Valor mensual
            this.vrAnio = String.valueOf(this.vrMes * 12); // Valor anual
        }
    }
   

    private static final long serialVersionUID = 1L;

    private double dbo = 50; // Valor inicial para DBO
    private double sst = 30; // Valor inicial para SST
    private double consumo = 100; // Valor inicial para Consumo
    private double subTotalCostosTasasAmbiental;

    
    public void init() {
        calcularTasaAmbiental();
    }

    public void calcularTasaAmbiental() {
        if (consumo != 0) {
            subTotalCostosTasasAmbiental = ((dbo * 205.17) + 1 + (sst * 87.73)) / consumo;
        } else {
            subTotalCostosTasasAmbiental = 0; // Evitar división por cero
        }
    }

    // Getters y Setters
    public double getDbo() {
        return dbo;
    }

    public void setDbo(double dbo) {
        this.dbo = dbo;
        calcularTasaAmbiental(); // Recalcular al cambiar el valor
    }

    public double getSst() {
        return sst;
    }

    public void setSst(double sst) {
        this.sst = sst;
        calcularTasaAmbiental(); // Recalcular al cambiar el valor
    }

    public double getConsumo() {
        return consumo;
    }

    public void setConsumo(double consumo) {
        this.consumo = consumo;
        calcularTasaAmbiental(); // Recalcular al cambiar el valor
    }

    public double getSubTotalCostosTasasAmbiental() {
        return subTotalCostosTasasAmbiental;
    }

    public void setSubTotalCostosTasasAmbiental(double subTotalCostosTasasAmbiental) {
        this.subTotalCostosTasasAmbiental = subTotalCostosTasasAmbiental;
    }


    // Getters y Setters
    public String getNombreRecurso() {
        return nombreRecurso;
    }

    public double getVrMes() {
        return vrMes;
    }

    public String getVrAnio() {
        return vrAnio;
    }

    public double getDedicacion() {
        return dedicacion;
    }

    public double getCantidad() {
        return cantidad;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public int getNumeroSuscriptores() {
        return numeroSuscriptores;
    }

    public double getCantidadOriginal() {
        return cantidadOriginal;
    }
    
}


