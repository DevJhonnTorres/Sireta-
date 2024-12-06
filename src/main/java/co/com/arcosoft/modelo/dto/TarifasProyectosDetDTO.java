package co.com.arcosoft.modelo.dto;

public class TarifasProyectosDetDTO {
    private String nombreRecurso;
    private Double valorUnitario;
    private Double cantidad;
    private String tipoRecurso;
    private Double vrMes;
    private Double vrAnio;
    private Double caudalValor;
    private Double dedicacion;
    private Integer numeroSuscriptores;
    private Double cantidadOriginal;
    private Double costoPorKgDBO;
    private Double costoPorKgSST;

    public TarifasProyectosDetDTO(String nombreRecurso, double valorUnitario, String tipoRecurso, double cantidadOriginal, double caudalValor, int numeroSuscriptores) {
        this.nombreRecurso = nombreRecurso;
        this.valorUnitario = valorUnitario;
        this.tipoRecurso = tipoRecurso;
        this.cantidadOriginal = cantidadOriginal;
        this.caudalValor = caudalValor;
        this.numeroSuscriptores = numeroSuscriptores;
        this.costoPorKgDBO = 205.17;
        this.costoPorKgSST = 87.73;
    }

    // Getters y Setters
    public String getNombreRecurso() {
        return nombreRecurso;
    }

    public void setNombreRecurso(String nombreRecurso) {
        this.nombreRecurso = nombreRecurso;
    }

    public Double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(Double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public Double getCantidad() {
        return cantidad;
    }

    public void setCantidad(Double cantidad) {
        this.cantidad = cantidad;
    }

    public String getTipoRecurso() {
        return tipoRecurso;
    }

    public void setTipoRecurso(String tipoRecurso) {
        this.tipoRecurso = tipoRecurso;
    }

    public Double getVrMes() {
        return vrMes != null ? vrMes : 0.0;
    }

    public void setVrMes(Double vrMes) {
        this.vrMes = vrMes;
    }

    public Double getVrAnio() {
        return vrAnio != null ? vrAnio : 0.0;
    }

    public void setVrAnio(Double vrAnio) {
        this.vrAnio = vrAnio;
    }

    public Double getCaudalValor() {
        return caudalValor;
    }

    public void setCaudalValor(Double caudalValor) {
        this.caudalValor = caudalValor;
    }

    public Double getDedicacion() {
        return dedicacion;
    }

    public void setDedicacion(Double dedicacion) {
        this.dedicacion = dedicacion;
    }

    public Integer getNumeroSuscriptores() {
        return numeroSuscriptores;
    }

    public void setNumeroSuscriptores(Integer numeroSuscriptores) {
        this.numeroSuscriptores = numeroSuscriptores;
    }

    public Double getCantidadOriginal() {
        return cantidadOriginal;
    }

    public void setCantidadOriginal(Double cantidadOriginal) {
        this.cantidadOriginal = cantidadOriginal;
    }

    public Double getCostoPorKgDBO() {
        return costoPorKgDBO;
    }

    public void setCostoPorKgDBO(Double costoPorKgDBO) {
        this.costoPorKgDBO = costoPorKgDBO;
    }

    public Double getCostoPorKgSST() {
        return costoPorKgSST;
    }

    public void setCostoPorKgSST(Double costoPorKgSST) {
        this.costoPorKgSST = costoPorKgSST;
    }
}
