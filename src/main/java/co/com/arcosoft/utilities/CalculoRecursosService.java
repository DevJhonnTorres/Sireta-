package co.com.arcosoft.utilities;

import co.com.arcosoft.modelo.dto.TarifasProyectosDetDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;

import java.math.BigDecimal;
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
}
