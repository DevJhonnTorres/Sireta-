package co.com.arcosoft.modelo;



import java.io.Serializable;


public class TarifasProyectosDet implements Serializable {
    private String nombreRecurso;
    private Double vrMes;
    private Double vrAnio;
    private Double caudalValor = 0.25;
    private Double dedicacion;
    private Integer numeroSuscriptores = 1500;
    //    private Integer idTarifa;
    private Double cantidadOriginal;
    private Tarifas idTarifa;
    private Double costoPorKgDBO = 205.17;
    private Double costoPorKgSST = 87.73;
    private Double valorUnitario;
    private Double cantidad;
    private String tipoRecurso;

    public Double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(Double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }


    public Double getCostoPorKgSST() {
        return costoPorKgSST;
    }

    public void setCostoPorKgSST(Double costoPorKgSST) {
        this.costoPorKgSST = costoPorKgSST;
    }

    public Double getCostoPorKgDBO() {
        return costoPorKgDBO;
    }

    public void setCostoPorKgDBO(Double costoPorKgDBO) {
        this.costoPorKgDBO = costoPorKgDBO;
    }

    public Tarifas getIdTarifa() {
        return idTarifa;
    }

    public void setIdTarifa(Tarifas idTarifa) {
        this.idTarifa = idTarifa;
    }

    public Double getCantidadOriginal() {
        return cantidadOriginal;
    }

    public void setCantidadOriginal(Double cantidadOriginal) {
        this.cantidadOriginal = cantidadOriginal;
    }

    public Integer getNumeroSuscriptores() {
        return numeroSuscriptores;
    }

    public void setNumeroSuscriptores(Integer numeroSuscriptores) {
        this.numeroSuscriptores = numeroSuscriptores;
    }

    public Double getDedicacion() {
        return dedicacion;
    }

    public void setDedicacion(Double dedicacion) {
        this.dedicacion = dedicacion;
    }

    public Double getCaudalValor() {
        return caudalValor;
    }

    public void setCaudalValor(Double caudalValor) {
        this.caudalValor = caudalValor;
    }

    public Double getVrAnio() {
        return vrAnio;
    }

    public void setVrAnio(Double vrAnio) {
        this.vrAnio = vrAnio;
    }

    public Double getVrMes() {
        return vrMes;
    }

    public void setVrMes(Double vrMes) {
        this.vrMes = vrMes;
    }

    public String getTipoRecurso() {
        return tipoRecurso;
    }

    public void setTipoRecurso(String tipoRecurso) {
        this.tipoRecurso = tipoRecurso;
    }

    public Double getCantidad() {
        return cantidad;
    }

    public void setCantidad(Double cantidad) {
        this.cantidad = cantidad;
    }

    public String getNombreRecurso() {
        return nombreRecurso;
    }

    public void setNombreRecurso(String nombreRecurso) {
        this.nombreRecurso = nombreRecurso;
    }


}