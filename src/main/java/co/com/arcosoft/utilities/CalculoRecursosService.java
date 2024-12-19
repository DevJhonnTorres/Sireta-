package co.com.arcosoft.utilities;

import co.com.arcosoft.modelo.dto.TarifasProyectosDetDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class CalculoRecursosService {

    private static final List<String> EXCEPCIONES = Arrays.asList(
            "Papelería", "Servicio de agua", "Servicio de energía eléctrica",
            "Análisis de laboratorio/año", "Compra de insumos de aseo"
    );

    public void calcularValores(TarifasProyectosDetDTO dto) {
        calcularDedicacion(dto);
        calcularCantidad(dto);
        calcularVrMesVrAnio(dto);
    }

    public List<TarifasProyectosDetDTO> calcularRecursos(List<TecnologiaTratamientoAguaDetalleDTO> recursos, String tecnologia, Integer numeroSuscriptores) {
        List<TarifasProyectosDetDTO> recursosCalculados = new ArrayList<>();

        if (recursos != null && !recursos.isEmpty() && tecnologia != null) {
            for (TecnologiaTratamientoAguaDetalleDTO recurso : recursos) {
                TarifasProyectosDetDTO recursoCalculado = new TarifasProyectosDetDTO(
                        recurso.getNombreRecurso(),
                        recurso.getValorUnitario(),
                        tecnologia,
                        1,
                        1.00,
                        numeroSuscriptores
                );
                calcularValores(recursoCalculado);

                recursosCalculados.add(recursoCalculado);
            }
        }
        return recursosCalculados;
    }

    private double getDedicacionByCaudal(double caudalValor, String tipoRecurso, String nombreRecurso) {
        if ("uasb_circular".equals(tipoRecurso)) {
            if (caudalValor < 0.01) return 0.125;
            if (caudalValor < 0.09) return 0.25;
            if (caudalValor < 0.7) return 0.5;
            return 0.5;
        }
        else if ("sedimentador_pri".equals(tipoRecurso)) {
            if (nombreRecurso.equals("Personal admin. calif. 1 administrador"))
            {
                if (caudalValor < 0.01) return 0.125;
                if (caudalValor < 0.09) return 0.25;
                if (caudalValor < 0.7) return 0.25;
                return 0.25;
            }

            if (caudalValor < 0.01) return 0.125;
            if (caudalValor < 0.09) return 0.25;
            return 0.5;

        }
        else if ("laguna_altat".equals(tipoRecurso)) {
            if (caudalValor < 0.01) return 0.125;
            if (caudalValor < 0.09) return 0.25;
            return 0.5;
        } else if ("tanque_sep".equals(tipoRecurso)) {
            if (caudalValor < 0.01) return 0.25;
            if (caudalValor < 0.09) return 0.5;
            if (caudalValor < 0.7) return 0.75;
            return 1.0;
        }else if ("Biodigestor".equals(tipoRecurso)) {
            if (nombreRecurso.equals("Personal admin. calif. 1 administrador"))
            {
                if (caudalValor < 0.01) return 0.125;
                if (caudalValor < 0.09) return 0.25;
                if (caudalValor < 0.7) return 0.25;
                return 0.25;
            }
            if (caudalValor < 0.01) return 0.125;
            if (caudalValor < 0.09) return 0.25;
            if (caudalValor < 0.7) return 0.25;
            return 0.5;

        } else if ("facultiva_Bafles".equals(tipoRecurso)) {
            if (nombreRecurso.equals("Personal admin. calif. 1 administrador")) {
                if (caudalValor < 0.01) return 0.25;
                if (caudalValor < 0.09) return 0.5;
                if (caudalValor < 0.7) return 1.0;
                    return 0.5;
            } else if (nombreRecurso.equals("Personal de vigilancia")) {
                if (caudalValor < 0.01) return 0.0;
                if (caudalValor < 0.09) return 0.125;
                if (caudalValor < 0.7) return 0.125;
                    return 0.25;
            } else if (nombreRecurso.equals("Personal admin. no calif. 1 secretaria")) {
                if (caudalValor < 0.01) return 0.125;
                if (caudalValor < 0.09) return 0.25;
                if (caudalValor < 0.7) return 0.25;
                    return 0.5;
            }
        }
        else if ("filtro_anaero".equals(tipoRecurso)) {
            if (nombreRecurso.equals("Personal admin. calif. 1 administrador")) {
                if (caudalValor < 0.01) return 0.0;
                if (caudalValor < 0.09) return 0.125;
                if (caudalValor < 0.7) return 0.25;
                return 0.5;
            } else if (nombreRecurso.equals("Personal de vigilancia")) {
                if (caudalValor < 0.01) return 0.0;
                if (caudalValor < 0.09) return 0.125;
                if (caudalValor < 0.7) return 0.125;
                return 0.125;
            } else if (nombreRecurso.equals("Personal admin. no calif. 1 secretaria")) {
                if (caudalValor < 0.01) return 0.125;
                if (caudalValor < 0.09) return 0.25;
                if (caudalValor < 0.7) return 0.25;
                return 0.5;
            }
        }
        else if  ("humedal".equals(tipoRecurso)) {
            if (nombreRecurso.equals("Personal admin. calif. 1 administrador")) {
                if (caudalValor < 0.01) return 0.0;
                if (caudalValor < 0.09) return 0.125;
                if (caudalValor < 0.7) return 0.25;
                return 0.5;
            } else if (nombreRecurso.equals("Personal de vigilancia")) {
                if (caudalValor < 0.01) return 0.0;
                if (caudalValor < 0.09) return 0.125;
                if (caudalValor < 0.7) return 0.125;
                return 0.25;
            } else if (nombreRecurso.equals("Personal admin. no calif. 1 secretaria")) {
                if (caudalValor < 0.01) return 0.125;
                if (caudalValor < 0.09) return 0.25;
                if (caudalValor < 0.7) return 0.25;
                return 0.5;
            }
        }
        else if ("Fpercolador".equals(tipoRecurso)) {
            if (nombreRecurso.equals("Personal admin. calif. 1 administrador")) {
                if (caudalValor < 0.01) return 0.0;
                if (caudalValor < 0.09) return 0.125;
                if (caudalValor < 0.7) return 0.25;
                return 0.5;
            } else if (nombreRecurso.equals("Personal de vigilancia")) {
                if (caudalValor < 0.01) return 0.125;
                if (caudalValor < 0.09) return 0.25;
                if (caudalValor < 0.7) return 0.5;
                return 0.5;
            } else if (nombreRecurso.equals("Personal admin. no calif. 1 secretaria")) {
                if (caudalValor < 0.01) return 0.125;
                if (caudalValor < 0.09) return 0.25;
                if (caudalValor < 0.7) return 0.5;
                return 0.5;
            }
        }
        else if ("lodos_lactivados".equals(tipoRecurso)) {
            if (nombreRecurso.equals("Personal admin. calif. 1 administrador")) {
                if (caudalValor < 0.01) return 0.125;
                if (caudalValor < 0.09) return 0.25;
                if (caudalValor < 0.7) return 0.5;
                return 0.75;
            } else if (nombreRecurso.equals("Personal de vigilancia")) {
                if (caudalValor < 0.01) return 0.125;
                if (caudalValor < 0.09) return 0.25;
                if (caudalValor < 0.7) return 0.5;
                return 0.5;
            } else if (nombreRecurso.equals("Personal admin. no calif. 1 secretaria")) {
                if (caudalValor < 0.01) return 0.125;
                if (caudalValor < 0.09) return 0.25;
                if (caudalValor < 0.7) return 0.5;
                return 0.5;
            }
        }
        else if ("Colectores_Secun".equals(tipoRecurso)) {
            if (nombreRecurso.equals("Personal admin. calif. 1 administrador")) {
                if (caudalValor < 0.01) return 0.25;
                if (caudalValor < 0.09) return 0.5;
                if (caudalValor < 0.7) return 0.75;
                return 1.0;
            } else if (nombreRecurso.equals("Personal de vigilancia")) {
                if (caudalValor < 0.01) return 0.25;
                if (caudalValor < 0.09) return 0.5;
                if (caudalValor < 0.7) return 0.75;
                return 1.0;
            } else if (nombreRecurso.equals("Personal admin. no calif. 1 secretaria")) {
                if (caudalValor < 0.01) return 0.25;
                if (caudalValor < 0.09) return 0.5;
                if (caudalValor < 0.7) return 0.75;
                return 1.0;
            }
        }


        return 0.0;
    }

    // =SI(caudalValor <0,01;0,125;SI(caudalValor <0,09;0,25;SI(caudalValor <0,7;0,5;SI(caudalValor >0,7;0,5))))
    private void calcularDedicacion(TarifasProyectosDetDTO dto) {
        String tipoRecurso = dto.getTipoRecurso();
        double caudalValor = dto.getCaudalValor();
        String nombreRecurso = dto.getNombreRecurso();

        if (EXCEPCIONES.contains(nombreRecurso)) {
            dto.setDedicacion(0.0);
            return;
        }

        double dedicacion = getDedicacionByCaudal(caudalValor, tipoRecurso, nombreRecurso);
        dto.setDedicacion(dedicacion);
    }

    private double getCantidadForService(double caudalValor) {
        if (caudalValor < 0.01) return 0.15 * caudalValor * 86400;
        if (caudalValor < 0.09) return 0.03 * caudalValor * 86400;
        if (caudalValor < 0.7) return 0.01 * caudalValor * 86400;
        return 0.02 * caudalValor * 86400;
    }

    private double getCantidadForLabAnalysis(double caudalValor) {
        if (caudalValor < 0.01) return 1.0 / 12;
        if (caudalValor < 0.09) return 2.0 / 12;
        return 3.0 / 12;
    }

    private double getCantidadDefault(double caudalValor, String tipoRecurso, String nombreRecurso) {
        if ("uasb_circular".equals(tipoRecurso)) {
            if (caudalValor < 0.01) return 0.125;
            if (caudalValor < 0.09) return 0.25;
            if (caudalValor < 0.7) return 0.5;
            return 1.0;
        } else if ("sedimentador_pri".equals(tipoRecurso)) {
            if (caudalValor < 0.01) return 0.125;
            if (caudalValor < 0.09) return 0.25;
            if (caudalValor < 0.7) return 0.5;
            return 1.0;
        } else if ("laguna_altat".equals(tipoRecurso)) {
            if (caudalValor < 0.01) return 0.125;
            if (caudalValor < 0.09) return 0.25;
            if (caudalValor < 0.7) return 0.5;
            return 1.0;
        } else if ("tanque_sep".equals(tipoRecurso)) {
            if (caudalValor < 0.01) return 0.25;
            if (caudalValor < 0.09) return 0.5;
            if (caudalValor < 0.7) return 0.75;
            return 1.0;
        } else if ("facultiva_Bafles".equals(tipoRecurso)) {
            double valorFinal;

            if (caudalValor < 0.01) {
                valorFinal = 0.25;
            } else if (caudalValor < 0.09) {
                valorFinal = 0.5;
            } else if (caudalValor < 0.7) {
                valorFinal = 1;
            } else {
                valorFinal = nombreRecurso.equals("Personal de vigilancia") ? 2 : 1;
            }

            if (nombreRecurso.equals("Personal admin. calif. 1 administrador") ||
                    nombreRecurso.equals("Personal de vigilancia") ||
                    nombreRecurso.equals("Personal admin. no calif. 1 secretaria")) {
                return valorFinal;
            }
        }

        else if ("humedal".equals(tipoRecurso)) {
            double valorFinal;
            if (caudalValor < 0.01) {
                valorFinal = 0.25;
            } else if (caudalValor < 0.09) {
                valorFinal = 0.5;
            } else if (caudalValor < 0.7) {
                valorFinal = 1;
            } else { // caudalValor >= 0.7
                valorFinal = nombreRecurso.equals("Personal de vigilancia") ? 2 : 1;
            }

            if (nombreRecurso.equals("Personal admin. calif. 1 administrador") ||
                    nombreRecurso.equals("Personal de vigilancia") ||
                    nombreRecurso.equals("Personal admin. no calif. 1 secretaria")) {
                return valorFinal;
            }

        } else if ("filtro_anaero".equals(tipoRecurso)) {
            double valorFinal;
            if (caudalValor < 0.01) {
                valorFinal = 0.25;
            } else if (caudalValor < 0.09) {
                valorFinal = 0.5;
            } else if (caudalValor < 0.7) {
                valorFinal = 1;
            } else { // caudalValor >= 0.7
                valorFinal = nombreRecurso.equals("Personal de vigilancia") ? 2 : 1;
            }

            if (nombreRecurso.equals("Personal admin. calif. 1 administrador") ||
                    nombreRecurso.equals("Personal de vigilancia") ||
                    nombreRecurso.equals("Personal admin. no calif. 1 secretaria")) {
                return valorFinal;
            }
        }
        else if ("Biodigestor".equals(tipoRecurso)) {
            if ("Personal admin. calif. 1 administrador".equals(nombreRecurso)) {
                if (caudalValor < 0.01) return 0.0;
                if (caudalValor < 0.09) return 0.125;
                if (caudalValor < 0.7) return 0.25;
                return 0.5;
            } else if ("Personal de vigilancia".equals(nombreRecurso)) {
                if (caudalValor < 0.01) return 0.125;
                if (caudalValor < 0.09) return 0.25;
                if (caudalValor < 0.7) return 0.5;
                return 1.0;
            } else if ("Personal admin. no calif. 1 secretaria".equals(nombreRecurso)) {
                if (caudalValor < 0.01) return 0.125;
                if (caudalValor < 0.09) return 0.25;
                if (caudalValor < 0.7) return 0.5;
                return 1.0;
            }
        }

        else if ("Colectores_Secun".equals(tipoRecurso)) {
            if (nombreRecurso.equals("Personal admin. calif. 1 administrador")) {
                if (caudalValor < 0.01) return 0.125;
                if (caudalValor < 0.09) return 0.25;
                if (caudalValor < 0.7) return 0.5;
                return 1;
            } else if (nombreRecurso.equals("Personal de vigilancia")) {
                if (caudalValor < 0.01) return 0.25;
                if (caudalValor < 0.09) return 0.5;
                if (caudalValor < 0.7) return 1;
                return 2;
            } else if (nombreRecurso.equals("Personal admin. no calif. 1 secretaria")) {
                if (caudalValor < 0.01) return 0.125;
                if (caudalValor < 0.09) return 0.25;
                if (caudalValor < 0.7) return 0.5;
                return 1;
            }
        }

        else if ("Fpercolador".equals(tipoRecurso)){
            double valorFinal;
            if (caudalValor < 0.01) {
                valorFinal = 0.25;
            } else if (caudalValor < 0.09) {
                valorFinal = 0.5;
            } else if (caudalValor < 0.7) {
                valorFinal = 1;
            } else { // caudalValor > 0.7
                valorFinal = nombreRecurso.equals("Personal de vigilancia") ? 2 : 1;
            }

            if (nombreRecurso.equals("Personal admin. calif. 1 administrador") ||
                    nombreRecurso.equals("Personal de vigilancia") ||
                    nombreRecurso.equals("Personal admin. no calif. 1 secretaria")) {
                return valorFinal;
            }
        }
        else if ("sedi_secundario".equals(tipoRecurso)){
        }
        else if ("lodos_lactivados".equals(tipoRecurso)){
            double valorFinal;
            if (caudalValor < 0.01) {
                valorFinal = 0.25;
            } else if (caudalValor < 0.09) {
                valorFinal = 0.5;
            } else if (caudalValor <= 0.7) {
                valorFinal = nombreRecurso.equals("Personal admin. calif. 1 administrador") ? 0.75 : 1;
            } else { // caudalValor > 0.7
                valorFinal = nombreRecurso.equals("Personal de vigilancia") ? 2 : 1;
            }
            if (nombreRecurso.equals("Personal admin. calif. 1 administrador") ||
                    nombreRecurso.equals("Personal de vigilancia") ||
                    nombreRecurso.equals("Personal admin. no calif. 1 secretaria")) {
                return valorFinal;
            }
        }
        return 0.0;
    }

    //=SI(caudalValor<0,01;0,125;SI(caudalValor<0,09;0,25;SI(caudalValor<0,7;0,5;SI(caudalValor>0,7;1))))
    private void calcularCantidad(TarifasProyectosDetDTO dto) {
        String tipoRecurso = dto.getTipoRecurso();
        String nombreRecurso = dto.getNombreRecurso();
        double caudalValor = dto.getCaudalValor();
        int numeroSuscriptores = dto.getNumeroSuscriptores();

        if ("Papelería".equalsIgnoreCase(nombreRecurso)) {
            if ("humedal".equals(tipoRecurso) || "Colectores_Secun".equals(tipoRecurso)|| "filtro_anaero".equals(tipoRecurso) || "Biodigestor".equals(tipoRecurso) ||"facultiva_Bafles".equals(tipoRecurso) ||"Fpercolador".equals(tipoRecurso) ||"lodos_lactivados".equals(tipoRecurso)) {
                dto.setCantidad(0.0);
            }else {
                dto.setCantidad((double) numeroSuscriptores);
            }
        } else if ("Servicio de agua".equalsIgnoreCase(nombreRecurso) || "Servicio de energía eléctrica".equalsIgnoreCase(nombreRecurso)) {
            dto.setCantidad(getCantidadForService(caudalValor));
        } else if ("Análisis de laboratorio/año".equalsIgnoreCase(nombreRecurso)) {
            dto.setCantidad(getCantidadForLabAnalysis(caudalValor));
        } else {
            dto.setCantidad(getCantidadDefault(caudalValor, tipoRecurso, nombreRecurso));
        }
    }

    private void calcularVrMesVrAnio(TarifasProyectosDetDTO dto) {
        if (EXCEPCIONES.contains(dto.getNombreRecurso())) {
            dto.setVrMes(dto.getValorUnitario() * dto.getCantidad());
        } else {
            dto.setVrMes(dto.getValorUnitario() * dto.getCantidad() * dto.getDedicacion());
        }
        BigDecimal valorAnual = BigDecimal.valueOf(dto.getVrMes()).multiply(BigDecimal.valueOf(12));
        dto.setVrAnio(valorAnual.doubleValue());
    }

    // =Poblacion*(1+tasaGeometrica)^anio
    public Integer calcularPoblacion(Integer poblacion, Integer anioBase, Double tasaGeometrica) {
        if (anioBase == 0)
        {
            return poblacion;
        }

        Double result = poblacion * Math.pow(1 + tasaGeometrica, anioBase);
        return result.intValue();
    }

    public Double calcularNumeroSuscriptoresPoblacion(Integer poblacion, Double porcentajeSuscriptores) {
        return (double) Math.round(poblacion / porcentajeSuscriptores);
    }

    public Double calcularDemandaAgua(Double poblacion, Double consumoPerCapita) {
        return Math.ceil(consumoPerCapita * poblacion);
    }

//    public Double calcularProduccionAguaResidualAnio(Double demandaAgua, Double coeficienteRetorno) {
//        return (demandaAgua * coeficienteRetorno) * 12; // 12 meses en un año
//    }

    public Double calcularProduccionAguaResidualAnio(Double demandaAgua, Double coeficienteRetorno) {
        double resultado = (demandaAgua * coeficienteRetorno) * 12; // 12 meses en un año
        BigDecimal resultadoRedondeado = BigDecimal.valueOf(resultado).setScale(1, RoundingMode.HALF_UP);
        return resultadoRedondeado.doubleValue();
    }
    /**
     * Calcula el Valor Neto Actual (VNA) dado una tasa de descuento y flujos de efectivo.
     *
     * @param tasaDescuento Tasa de descuento (en porcentaje, ej. 12.76 se pasa como 0.1276)
     * @param flujos Flujo de efectivo por periodo (arreglo de doubles)
     * @return El Valor Neto Actual
     */
    public double calcularVNA(double tasaDescuento, double[] flujos) {
        double vna = 0.0;

        for (int t = 0; t < flujos.length; t++) {
            // Sumatoria de C_t / (1 + r)^t
            vna += flujos[t] / Math.pow(1 + tasaDescuento, t + 1);
        }
        BigDecimal vnaRedondeado = new BigDecimal(vna).setScale(2, RoundingMode.HALF_UP);
        return vnaRedondeado.doubleValue();
    }

    public BigDecimal calcularVNABigDecimal(BigDecimal tasaDescuento, BigDecimal[] flujos, BigDecimal inversionTotalBD) {
        BigDecimal vna = BigDecimal.ZERO;

        for (int t = 0; t < flujos.length; t++) {
            // (1 + tasaDescuento) elevado a t+1
            BigDecimal divisor = tasaDescuento.add(BigDecimal.ONE).pow(t + 1);
            // Flujo / divisor
            vna = vna.add(flujos[t].divide(divisor, 10, RoundingMode.HALF_UP));
        }

        // Sumar inversionTotalBD al VNA calculado
        vna = vna.add(inversionTotalBD);

        // Redondear a 2 decimales
        return vna.setScale(2, RoundingMode.HALF_UP);
    }


    public boolean calcularCostoInversion(String tecnologia) {
        switch (tecnologia) {
            case "sedimentador_pri":
            case "sedi_secundario":
            case "Fpercolador":
            case "Biodigestor":
            case "lodos_lactivados":
                return true;
            default:
                return false;
        }
    }
}
