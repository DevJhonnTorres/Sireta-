package co.com.arcosoft.dataaccess.dao;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
 
import co.com.arcosoft.modelo.informes.dto.CatalogProductoDTO;
import co.com.arcosoft.modelo.informes.dto.CatalogoEquiposDTO;
import co.com.arcosoft.modelo.informes.dto.CatalogoPlanRevisionDTO;
import co.com.arcosoft.modelo.informes.dto.CierreCostosTotalesDTO;
import co.com.arcosoft.modelo.informes.dto.CompraMaderaDTO;
import co.com.arcosoft.modelo.informes.dto.ConsolidadoNominaDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaCajaMenorDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaCompraMateriaPrimaDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaCompraProductosDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaComprobantePagoDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaCostosDiferidosDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaDiferidosDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaInventarioMaderaDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaOtrosMovimientosInventarioDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaServiciosRealizadosMaquinariaDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaStockMaquinariaDTO;
import co.com.arcosoft.modelo.informes.dto.CosechasLoteDTO;
import co.com.arcosoft.modelo.informes.dto.CostosIndirectosEquipoDTO;
import co.com.arcosoft.modelo.informes.dto.CostosTecnologiaPorAlternativaTtaguaDTO;
import co.com.arcosoft.modelo.informes.dto.CostosTotalesDTO;
import co.com.arcosoft.modelo.informes.dto.CotizacionesMaderaDTO;
import co.com.arcosoft.modelo.informes.dto.CuadroPrecipitacionDiariaDTO;
import co.com.arcosoft.modelo.informes.dto.FacturaServiciosConsolidadosDTO;
import co.com.arcosoft.modelo.informes.dto.GrosorCompraMaderaNormalDTO;
import co.com.arcosoft.modelo.informes.dto.InventarioMesMaderaDTO;
import co.com.arcosoft.modelo.informes.dto.ListaAbonosDTO;
import co.com.arcosoft.modelo.informes.dto.ListaProduccionDTO;
import co.com.arcosoft.modelo.informes.dto.ListaRecursosTtaguaDTO;
import co.com.arcosoft.modelo.informes.dto.ListadoGuiaDespachoMercanciaPTDTO;
import co.com.arcosoft.modelo.informes.dto.ListadoPalletDTO;
import co.com.arcosoft.modelo.informes.dto.ListadoPedidosPTDTO;
import co.com.arcosoft.modelo.informes.dto.ListaEquiposCategoriaDTO;
import co.com.arcosoft.modelo.informes.dto.ListaMaderaDTO;
import co.com.arcosoft.modelo.informes.dto.ListaNivel2ClientesmqDTO;
import co.com.arcosoft.modelo.informes.dto.ListaNivel4ClientesmqDTO;
import co.com.arcosoft.modelo.informes.dto.ListaNivel4DTO;
import co.com.arcosoft.modelo.informes.dto.ListaPlanillaNominaDTO;
import co.com.arcosoft.modelo.informes.dto.ListaPlanillaNominaDetalladoDTO;
import co.com.arcosoft.modelo.informes.dto.ListadoPinesMaquinariaDTO;
import co.com.arcosoft.modelo.informes.dto.ListadoProduccionPTDTO;
import co.com.arcosoft.modelo.informes.dto.ListadoProximosMttoEquiposDTO;
import co.com.arcosoft.modelo.informes.dto.NominaDetalladaDTO;
import co.com.arcosoft.modelo.informes.dto.PagosNotasClientesDTO;
import co.com.arcosoft.modelo.informes.dto.ProduccionAcumFincaDTO;
import co.com.arcosoft.modelo.informes.dto.ProgMttoPreventivosMaqDTO;
import co.com.arcosoft.modelo.informes.dto.ProgramacionLaboresMaqDTO;
import co.com.arcosoft.modelo.informes.dto.ProntuarioLotesDTO;
import co.com.arcosoft.modelo.informes.dto.ReporteCheckListDTO;
import co.com.arcosoft.modelo.informes.dto.SolicitudesMttoEquipoDTO;
import co.com.arcosoft.modelo.informes.dto.TipoSubCuartonDTO;
import co.com.arcosoft.modelo.informes.dto.TipoSubTablaDTO;
import co.com.arcosoft.modelo.informes.dto.TiquetesBasculaDespachosInformeDTO;
import co.com.arcosoft.modelo.informes.dto.logServiciosMaqDTO;

public interface IInformes2DAO {

	public List<ListaNivel2ClientesmqDTO> listaNivel2Clientesmq(Long compania, Long clienteId) throws Exception;

	public BigDecimal consultarAdicionalManoObra(Long idCompania, Long idLabor, Long idUdadMed, Date fecha,
			Double cantidad) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> consultaServRealizadosMq(Long compania, Date fechaInicial,
			Date fechaFinal, String equipo, Long flagEquipo) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> consultaServRealizadosEquipoDet(Long compania,
			String estadoServicio, Date fechaInicial, Date fechaFinal, String cliente, Long flagCliente, String finca,
			Long flagFinca, String operador, Long flagOperador, String labor, Long flagLabor, String unidadMedida,
			Long flagUnidadMedida, String grupoLabor, Long flagGrupoLabor, String equipo, Long flagEquipo, Long pinId)
			throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> consultaLiqServRealizadosEquipoOperario(Long compania,
			Date fechaInicial, Date fechaFinal, String operador, Long flagOperador, String equipo, Long flagEquipo)
			throws Exception;

	public List<ListaNivel4ClientesmqDTO> listaNivel4Clientesmq(Long compania, Long hdaId) throws Exception;

	public long consultarConsecutivoConsolidadoNominamq(Long compania) throws Exception;

	public Long borrarLiqServRealizadosOperario(Long compania, Date fechaInicial, Date fechaFinal) throws Exception;

	public Long interfazLiqServRealizadosEquipoOperario(Long compania, Date fechaInicial, Date fechaFinal,
			String trabajador, Long flagTrabajador, String equipo, Long flagEquipo) throws Exception;

	public String preFecturarServicios(String datservrealizadosequipodetid) throws Exception;

	public String facturarServicios(String datservrealizadosequipodetid) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_reporte_serv_prefacturados(
			String datservrealizadosequipodetid) throws Exception;

	public Long actualizarConsecPrefacturaCompania(Long compania);

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_consulta_prefacturas_por_cliente(Long clienteId)
			throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_cargar_serv_prefact_cliente(Long clienteId,
			Long prefactura) throws Exception;

	public long consec_facturacion_servicios(Long compania) throws Exception;

	public Long actualizarNumFacturaEnDatServRDet(String datservrealizadosequipodetid, Long numfactura)
			throws Exception;

	public Long anularNumFacturaEnDatServRDet(String datservrealizadosequipodetid, Long numfactura) throws Exception;

	public long consultarConsecutivoDatHerramientas(Long compania) throws Exception;

	public long consultarConsecutivoPagoNotasClientes(Long compania) throws Exception;

	public long consultarConsecutivoCajaMenor(Long compania) throws Exception;

	public long consultarConsecutivoDatDiferidos(Long compania) throws Exception;

	public long consultarConsecutivoDatCompraProductos(Long compania) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_consulta_factura_serv_consolidada_detal(Long factura)
			throws Exception;

	public Long pr_borrar_factura_servicio_consolidada(Long numfactura) throws Exception;

	public Long pr_reversar_factura_servicio_consolidada_detal(Long numfactura) throws Exception;

	public List<FacturaServiciosConsolidadosDTO> pr_facturas_consolidadas(Long compania, String estadoFactura,
			Date fechaInicial, Date fechaFinal, String cliente, Long flagCliente, Long numFactura) throws Exception;

	public List<ListadoPinesMaquinariaDTO> pr_listado_pines_equipo(Long compania, String equipo, Long flagEquipo)
			throws Exception;

	public List<FacturaServiciosConsolidadosDTO> pr_factura_vs_pago_realizados(Long compania, String estadoFactura,
			Date fechaInicial, Date fechaFinal, String cliente, Long flagCliente, Long numFactura) throws Exception;

	public List<FacturaServiciosConsolidadosDTO> pr_saldo_cartera_clientes(Long compania, String estadoFactura,
			Date fechaInicial, Date fechaFinal, String cliente, Long flagCliente, Long numFactura) throws Exception;

	public Long pr_borrar_equipos_otros_costosmq(Long idOtrosCostosmq) throws Exception;

	public List<ListaEquiposCategoriaDTO> pr_lista_equipo(Long categoriaid) throws Exception;

	public List<CostosIndirectosEquipoDTO> pr_otros_costos_maquinaria_saz(Long compania, Date fechaInicial,
			Date fechaFinal, String labor, Long flagLabor, Long documento, String equipo, Long flagEquipo)
			throws Exception;

	public List<ConsultaCajaMenorDTO> pr_caja_menor(Long compania, Date fechaInicial, Date fechaFinal, String caja,
			Long flagCaja, String equipo, Long flagEquipo, String labor, Long flagLabor, Long consecutivo)
			throws Exception;

	public List<ConsultaCompraProductosDTO> pr_compra_productos(Long compania, Date fechaInicial, Date fechaFinal,
			String contratista, Long flagContratista, Long documento) throws Exception;

	public List<ConsultaCompraProductosDTO> pr_inventario_detalle(Long compania, Date fechaInicial, Date fechaFinal,
			String contratista, Long flagContratista, String producto, Long flagProducto, String almacen,
			Long flagAlmacen, String conceptokardex, Long flagConceptokardex, Long conseckardex, Long factura)
			throws Exception;

	public List<ConsultaCostosDiferidosDTO> pr_dat_diferidos(Long compania, Date fechaInicial, Date fechaFinal)
			throws Exception;

	public String busquedaNivel2Clientes(String codNivel2C, Long idpersempr) throws Exception;

	public String busquedaNivel4Clientes(String codNivel4C, Long idnivel2C) throws Exception;

	public List<FacturaServiciosConsolidadosDTO> pr_saldo_facturas_cliente(Long numFactura) throws Exception;

	public long consec_otros_mov_inventario(Long compania, String tipoRegistro) throws Exception;

	public Long pr_reversar_prefactura_servicio(Long clienteId, Long numPrefactura) throws Exception;

	public List<ProntuarioLotesDTO> pr_prontuario_lotes_maquinaria(Long compania, String finca, Long flagFinca,
			String lote, Long flagLote, String proveedor, Long flagProveedor) throws Exception;

	public Double pr_saldo_prom_producto(Long idProducto, Long idAlmacen, Long idCompania) throws Exception;

	public List<ConsultaStockMaquinariaDTO> pr_suministros_para_reposicion(Long compania, String tipoProducto,
			Long flagTipoProducto, String producto, Long flagProducto) throws Exception;

	public Long pr_borrar_maq_otros_costosmq(Long idOtrosCostos) throws Exception;

	public long pr_max_id_unico_dat_compras(Long compania) throws Exception;

	public long pr_max_id_unico_dat_otros_costos_mq(Long compania) throws Exception;

	public long pr_max_id_unico_dat_omov_inventario(Long compania) throws Exception;

	public Long pr_borrar_suministros_taller(Long id) throws Exception;

	public Long pr_recalcular_otros_costosmq(Long id_ocostosmq) throws Exception;

	public Long pr_recalcular_costo_productos(Long id_compras) throws Exception;

	public Long pr_distri_suministros_taller(Long id_otros_mov_inventario) throws Exception;

	public long consec_req_productos(Long compania) throws Exception;

	public Long pr_busqueda_maq_ctrpin(Long idEquipo) throws Exception;

	public Long pr_actualiza_maq_ctrpin_consecutivo(Long idmaq, Long consecutivoPin) throws Exception;

	public Long pr_actualiza_edicion_dat_serv_realizados(Long idmaq, Long consecutivoPin) throws Exception;

	public BigDecimal pr_saldo_total_producto(Long idProducto, Long idCompania) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> consultaServRealizadosEquipoDetPendientesFact(Long compania,
			String estadoServicio, Date fechaInicial, Date fechaFinal, String cliente, Long flagCliente, String finca,
			Long flagFinca, String operador, Long flagOperador, String labor, Long flagLabor, String unidadMedida,
			Long flagUnidadMedida, String grupoLabor, Long flagGrupoLabor, String equipo, Long flagEquipo, Long pinId)
			throws Exception;

	public List<FacturaServiciosConsolidadosDTO> pr_facturas_consolidadas_servdetal(Long cliente, Long numFactura)
			throws Exception;

	public long consec_plan_serv_mq(Long compania) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_distribuccion_factura(Long compania, String estadoServicio,
			Date fechaInicial, Date fechaFinal, String cliente, Long flagCliente, String finca, Long flagFinca,
			String operador, Long flagOperador, String labor, Long flagLabor, String unidadMedida,
			Long flagUnidadMedida, String grupoLabor, Long flagGrupoLabor, String equipo, Long flagEquipo, Long pinId,
			Long factura) throws Exception;

	public List<ConsultaStockMaquinariaDTO> pr_inventario_saldo_bodega(Long compania, Date fechaInicial,
			Date fechaFinal, String almacen, Long flagAlmacen) throws Exception;

	public List<ConsultaCompraProductosDTO> pr_inventario_detalle_salidas(Long compania, Date fechaInicial,
			Date fechaFinal, String contratista, Long flagContratista, String producto, Long flagProducto,
			String almacen, Long flagAlmacen, String conceptokardex, Long flagConceptokardex, Long conseckardex)
			throws Exception;

	public List<ProgramacionLaboresMaqDTO> pr_consulta_prog_labormq(Long compania, Date fechaInicial, Date fechaFinal,
			String cliente, Long flagCliente, String finca, Long flagFinca, String operador, Long flagOperador,
			String labor, Long flagLabor, String unidadMedida, Long flagUnidadMedida, String grupoLabor,
			Long flagGrupoLabor, String equipo, Long flagEquipo, String zonageografica, Long flagZonaGeografica)
			throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_consulta_servrea_det(Long compania, String estadoServicio,
			Date fechaInicial, Date fechaFinal, String cliente, Long flagCliente, String finca, Long flagFinca,
			String labor, Long flagLabor, String lote, Long flagLote, Long pinId) throws Exception;

	public List<ConsultaCompraProductosDTO> pr_lista_compra_productos(Long compania, Date fechaInicial, Date fechaFinal,
			String contratista, Long flagContratista, Long documento) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_labores_implemento(Long compania, Date fechaInicial,
			Date fechaFinal, String equipo, Long flagEquipo, Long pinId) throws Exception;

	public List<ConsultaStockMaquinariaDTO> pr_inventario_saldo_producto(Long compania, Date fechaInicial,
			Date fechaFinal, String almacen, Long flagAlmacen, String producto, Long flagProducto) throws Exception;

	public List<ConsultaOtrosMovimientosInventarioDTO> pr_lista_otros_mov_productos(Long compania, Date fechaInicial,
			Date fechaFinal, Long documento, String origenDatos, String tipoRegistro) throws Exception;

	public List<ProntuarioLotesDTO> pr_prontuario_haciendas_maquinaria(Long compania, String finca, Long flagFinca,
			String proveedor, Long flagProveedor) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_liq_auxilio_productividad(Long compania, Date fechaInicial,
			Date fechaFinal, String operador, Long flagOperador) throws Exception;

	public Long pr_actualiza_consec_factura_compania(Long compania, Long numfactura) throws Exception;

	public List<FacturaServiciosConsolidadosDTO> pr_listar_factura_servicios(Long compania, Date fechaInicial,
			Date fechaFinal, Long numFactura) throws Exception;

	public List<ConsultaCajaMenorDTO> pr_listar_cajamenor(Long compania, Date fechaInicial, Date fechaFinal)
			throws Exception;

	public List<CostosIndirectosEquipoDTO> pr_listar_otrosmq(Long compania, Date fechaInicial, Date fechaFinal,
			String tipogasto) throws Exception;

	public List<PagosNotasClientesDTO> pr_listar_notas_clientes(Long compania, Date fechaInicial, Date fechaFinal)
			throws Exception;

	public List<CatalogProductoDTO> pr_listar_productos_tipop(Long compania, Long tipoproductoid) throws Exception;

	public List<ProgramacionLaboresMaqDTO> pr_listar_planesmq(Long compania, Date fechaInicial, Date fechaFinal,
			String supervisor, Long flagSupervisor, String zona, Long flagZona, String tipoProy) throws Exception;

	public List<ConsultaComprobantePagoDTO> pr_comprobante_pago_nomina(Long compania, Date fechaInicial,
			Date fechaFinal, String operador, Long flagOperador) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_servre_maq_interface_ssatelital(Long compania,
			Date fechaInicial, Date fechaFinal, String equipo, Long flagEquipo) throws Exception;

	public List<CatalogProductoDTO> pr_list_productos_inventario(Long compania, String producto, Long flagProducto,
			String tipoProducto, Long flagTipoProducto) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_consulta_servrea_estus(Long compania, Date fechaInicial,
			Date fechaFinal, String cliente, Long flagCliente, String finca, Long flagFinca, String labor,
			Long flagLabor, String equipo, Long flagEquipo) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_numero_pines_por_maquina(Long compania, Date fechaInicial,
			Date fechaFinal, String equipo, Long flagEquipo) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_liq_aux_transporte_operario(Long compania,
			Date fechaInicial, Date fechaFinal, String operador, Long flagOperador, String equipo, Long flagEquipo)
			throws Exception;

	public Long pr_interfaz_liq_transporte_operario(Long compania, Date fechaInicial, Date fechaFinal,
			String trabajador, Long flagTrabajador, String equipo, Long flagEquipo) throws Exception;

	public Long pr_borrar_liq_transporte_operario(Long compania, Date fechaInicial, Date fechaFinal) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_control_productividad_operario(Long compania,
			Date fechaInicial, Date fechaFinal, String operador, Long flagOperador) throws Exception;

	public Long pr_borrar_compra(Long idCompra) throws Exception;

	public Long pr_borrar_dat_compra_detalle(Long idCompra) throws Exception;

	public List<CatalogoPlanRevisionDTO> pr_lista_plan_revision_equipo(Long equipoid) throws Exception;

	public List<CatalogoEquiposDTO> pr_listar_eventos_equipos(Long compania, String equipo, Long flagEquipo,
			String evento, Long flagEvento) throws Exception;

	public Long pr_borrar_dat_otros_movimientos(Long id) throws Exception;

	public Long pr_borrar_dat_otros_movimientos_detalle(Long id) throws Exception;

	public Long pr_borrar_dat_otros_costos_mq(Long id) throws Exception;

	public Long pr_borrar_dat_otros_costos_mq_detalle(Long id) throws Exception;

	public Long pr_borrar_dat_caja_menor(Long id) throws Exception;

	public Long pr_borrar_dat_caja_menor_detalle(Long id) throws Exception;

	public Long pr_borrar_dat_pagos_notas_clientes(Long id) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_pyg_equipo(Long compania, Date fechaInicial,
			Date fechaFinal, String equipo, Long flagEquipo, String categoriaEquipo, Long flagCategoriaEquipo,
			String estatusRegistro, Long modeloequipo) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_pyg_equipo_conceptogasto(Long compania, Date fechaInicial,
			Date fechaFinal, String equipo, Long flagEquipo, String categoriaEquipo, Long flagCategoriaEquipo,
			String estatusRegistro) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_rendimiento_costo_labor_maquina(Long compania,
			Date fechaInicial, Date fechaFinal, String equipo, Long flagEquipo, String categoriaEquipo,
			Long flagCategoriaEquipo, String estatusRegistro) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_rendimiento_maquina(Long compania, Date fechaInicial,
			Date fechaFinal, String equipo, Long flagEquipo, String categoriaEquipo, Long flagCategoriaEquipo,
			String estatusRegistro) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_rendimiento_maquina_consolidados(Long compania,
			Date fechaInicial, Date fechaFinal, String equipo, Long flagEquipo, String categoriaEquipo,
			Long flagCategoriaEquipo, String estatusRegistro) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_ingresos_vs_costos_maquina(Long compania,
			Date fechaInicial, Date fechaFinal, String equipo, Long flagEquipo, String categoriaEquipo,
			Long flagCategoriaEquipo, String estatusRegistro, String tipoMovimiento) throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_operarios_maquina_periodo(Long compania, Date fechaInicial,
			Date fechaFinal, String cargo, Long flagCargo, String trabajador, Long flagTrabajador, String equipo,
			Long flagEquipo) throws Exception;

	public List<ConsultaCostosDiferidosDTO> pr_listar_dat_diferidos(Long compania, Date fechaInicial, Date fechaFinal)
			throws Exception;

	public Long pr_borrar_dat_diferidos(Long id) throws Exception;

	public Long pr_borrar_dat_diferidos_det(Long id) throws Exception;

	public Long pr_borrar_dat_diferidos_cuotas(Long id) throws Exception;

	public Long pr_borrar_equipos_otros_costosmqdistr(Long id) throws Exception;

	public Long pr_borrar_dat_caja_menor_det_distr(Long id) throws Exception;

	public Long pr_borrar_precio_prom_prod_distribuccionmaq(Long id) throws Exception;

	public List<ProgramacionLaboresMaqDTO> pr_consulta_estatus_plan_maquinas(Long id_plan_mqdet) throws Exception;

	public Double pr_consulta_estatus_area_plan_maquinas(Long id_plan_mqdet) throws Exception;

	public Long pr_borrar_dat_plan_servicios_mqdet_ejec(Long id) throws Exception;

	public List<logServiciosMaqDTO> pr_log_dat_serv_realizados_equipo(Long compania, Long equipoid, Long documento)
			throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_consulta_serv_ingresos_cero(Long compania,
			String estadoServicio, Date fechaInicial, Date fechaFinal, String cliente, Long flagCliente, String finca,
			Long flagFinca, String operador, Long flagOperador, String labor, Long flagLabor, String unidadMedida,
			Long flagUnidadMedida, String grupoLabor, Long flagGrupoLabor, String equipo, Long flagEquipo, Long pinId)
			throws Exception;

	public List<ConsultaServiciosRealizadosMaquinariaDTO> pr_consulta_serv_limite_cantidad(Long compania,
			String estadoServicio, Date fechaInicial, Date fechaFinal, String cliente, Long flagCliente, String finca,
			Long flagFinca, String operador, Long flagOperador, String labor, Long flagLabor, String unidadMedida,
			Long flagUnidadMedida, String grupoLabor, Long flagGrupoLabor, String equipo, Long flagEquipo, Long pinId,
			Double cantidadmax) throws Exception;

	public List<CostosIndirectosEquipoDTO> pr_val_existencia_otros_costosmq(String idRegistro) throws Exception;

	public List<ListaPlanillaNominaDTO> consultarListaPlanillaNomina(Long compania, Date fechaInicial, Date fechaFinal,
			Long planilla, String origen, String estadoplanilla) throws Exception;

	public List<ListaPlanillaNominaDetalladoDTO> reporteLaboresManualesDetalladoRD(Long compania, Date fechaInicial,
			Date fechaFinal, Long planilla, String origen, String estadoplanilla) throws Exception;

	public Long pr_borrar_analisis_lab_detalle(Long id) throws Exception;

	public Long pr_borrar_analisis_lab(Long id) throws Exception;

	public List<ConsultaCostosDiferidosDTO> pr_listar_dat_diferidos_agricola(Long compania, Date fechaInicial,
			Date fechaFinal) throws Exception;

	public long consultarConsecutivoDatDiferidosAgricola(Long compania) throws Exception;

	public Long pr_borrar_dat_diferidos_agricola(Long id) throws Exception;

	public Long pr_borrar_dat_diferidos_agricola_det(Long id) throws Exception;

	public Long pr_borrar_dat_diferidos_cuotas_agricola(Long id) throws Exception;

 
	public List<ListaNivel4DTO> pr_lista_nivel4_filtro_nivel3(String nivel3Id) throws Exception;

	public List<ListaNivel4DTO> listaCodigosErp(String nivel3Id) throws Exception;

	public Long pr_liquidar_planilla_nomina_periodo(Long compania, Date fechaInicial, Date fechaFinal, Long usuarioId);

	public Long pr_re_liquidar_planilla_nomina_periodo(Long compania, Date fechaInicial, Date fechaFinal,
			Long usuarioId);

	public List<NominaDetalladaDTO> pr_desprendible_pago_agricola(Long compania, Date fechaInicial, Date fechaFinal,
			String trabajadorId, Long flagTrabajador) throws Exception;

	public List<ConsultaDiferidosDTO> pr_dat_diferidos_agricolas(Long compania, Date fechaInicial, Date fechaFinal,
			String hacienda, Long flagHacienda, String lote, Long flagLote) throws Exception;

	public List<ListaProduccionDTO> pr_listar_reg_produccion(Long compania, Date fechaInicial, Date fechaFinal,
			Long planilla, String hacienda, Long flagHacienda, String lote, Long flagLote) throws Exception;

	public List<CostosTotalesDTO> pr_costos_ingresos_compania_detallado(Long compania, Date fechaInicial,
			Date fechaFinal, String zona, Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque,
			String lote, Long flagLote, String labor, Long flagLabor, Long flagNumeroCosechas, String origenDatos1)
			throws Exception;

	public List<CostosTotalesDTO> pr_costos_detallado(Long compania, Date fechaInicial, Date fechaFinal, String zona,
			Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque, String lote, Long flagLote,
			String labor, Long flagLabor, Long flagNumeroCosechas, String origenDatos1) throws Exception;

	public List<CostosTotalesDTO> pr_costos_ingresos_lotes_cosechados_periodo_det(Long compania, Date fechaInicial,
			Date fechaFinal, String zona, Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque,
			String lote, Long flagLote, String labor, Long flagLabor, Long flagNumeroCosechas, String origenDatos1,
			String grpLabor, Long flagGrpLabor) throws Exception;

	public List<CostosTotalesDTO> pr_costos_resumen_labor_grupo(Long compania, Date fechaInicial, Date fechaFinal,
			String zona, Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque, String lote,
			Long flagLote, String labor, Long flagLabor, Long flagNumeroCosechas, String origenDatos1) throws Exception;

	public List<CostosTotalesDTO> pr_costos_resumen_labor_grupo_lotes_cosechados(Long compania, Date fechaInicial,
			Date fechaFinal, String zona, Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque,
			String lote, Long flagLote, String labor, Long flagLabor, Long flagNumeroCosechas, String origenDatos1,
			String grpLabor, Long flagGrpLabor) throws Exception;

	public List<CosechasLoteDTO> pr_pyg_lotes_cosechados(Long compania, Date fechaInicial, Date fechaFinal, String zona,
			Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque, String lote, Long flagLote,
			String labor, Long flagLabor, Long flagNumeroCosechas, String origenDatos1) throws Exception;

	public Long pr_borrar_cierre_costos_agricolas(Long compania, Date fechaInicial, Date fechaFinal) throws Exception;

	public Long pr_interfaz_cierre_costos_agricolas(Long compania, Date fechaInicial, Date fechaFinal) throws Exception;

	public List<CostosTotalesDTO> pr_costo_parcial_detallado(Long compania, Date fechaInicial, Date fechaFinal,
			String zona, Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque, String lote,
			Long flagLote, String labor, Long flagLabor, Long flagNumeroCosechas, String grpLabor, Long flagGrpLabor,
			Long diaslabor) throws Exception;

	public List<CostosTotalesDTO> pr_costo_parcial_resumen(Long compania, Date fechaInicial, Date fechaFinal,
			String zona, Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque, String lote,
			Long flagLote, String labor, Long flagLabor, Long flagNumeroCosechas, String grpLabor, Long flagGrpLabor)
			throws Exception;

	public List<CostosTotalesDTO> pr_costo_lotes_cerrados(Long compania, Date fechaInicial, Date fechaFinal,
			String zona, Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque, String lote,
			Long flagLote, String labor, Long flagLabor, Long flagNumeroCosechas, String grpLabor, Long flagGrpLabor)
			throws Exception;

	public List<CostosTotalesDTO> pr_costos_produccion_lote_cerrado(Long compania, Date fechaInicial, Date fechaFinal,
			String zona, Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque, String lote,
			Long flagLote, Long flagNumeroCosechas) throws Exception;

	public List<ProduccionAcumFincaDTO> pr_produccion_lote_cerrado(Long compania, Date fecha_inicial, Date fecha_final,
			String zona, Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque, String lote,
			Long flagLote, Long flagNumeroCosechas) throws Exception;

	public List<CostosTotalesDTO> pr_costos_produccion_lote_cerrado_corte(Long compania, Date fechaInicial,
			Date fechaFinal, String zona, Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque,
			String lote, Long flagLote, Long flagNumeroCosechas) throws Exception;

	public List<CostosTotalesDTO> pr_costo_parcial_resumen_labor(Long compania, Date fechaInicial, Date fechaFinal,
			String zona, Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque, String lote,
			Long flagLote, String labor, Long flagLabor, Long flagNumeroCosechas, String grpLabor, Long flagGrpLabor)
			throws Exception;

	public List<CostosTotalesDTO> pr_costo_parcial_resumen_lote(Long compania, Date fechaInicial, Date fechaFinal,
			String zona, Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque, String lote,
			Long flagLote, String labor, Long flagLabor, Long flagNumeroCosechas, String grpLabor, Long flagGrpLabor,
			Long diaslabor) throws Exception;

	public List<ConsolidadoNominaDTO> pr_mo_desprendible_pago(Long compania, Date fechaInicial, Date fechaFinal,
			String trabajador, Long flagTrabajador);

	public List<CuadroPrecipitacionDiariaDTO> pr_comportamiento_lluvias(Long compania, Date fechaInicial,
			Date fechaFinal, String estPluvio, Long flagEstPluvio) throws Exception;

	public List<ListaNivel4DTO> pr_lista_etapas_lotes_cosechados(Long compania, Long idnivel4) throws Exception;

	public Long pr_asociar_reg_produccion_costos(Long idLote, Long idEtapa, Long reg_produccion_id, Long idCiclo,
			Date fechaCosecha, Long idVariedad) throws Exception;

	public Long pr_reabrir_cosecha_costos(Long idLote, Long idEtapa, Long reg_produccion_id, Long idCiclo,
			Date fechaCosecha) throws Exception;

	public Double pr_ultimo_valor_compra_producto(Long idProducto) throws Exception;

	public Long pr_recalculo_vr_hora_maquina(Long companiaid, Date fechaInicial, Date fechaFinal) throws Exception;

	public List<CostosTotalesDTO> pr_proceso_cierre_liq_lote(Long compania, Long flagFinca, Long flagLote,
			Long flagNumeroCosechas) throws Exception;

	public Long pr_borrar_costos_agricolas_novasoft(Long compania, Date fechaInicial, Date fechaFinal) throws Exception;

	public Long pr_borrar_costos_agricolas_det_novasoft(Long compania, Date fechaInicial, Date fechaFinal)
			throws Exception;

	public Long pr_borrar_costos_agricolas_nivel4_novasoft(Long compania, Date fechaInicial, Date fechaFinal)
			throws Exception;

	public Long pr_recalcular_labores_manuales_agricolas(Long compania, Date fechaInicial, Date fechaFinal)
			throws Exception;

	public List<CostosTotalesDTO> pr_costo_parcial_detallado_insumos(Long compania, Date fechaInicial, Date fechaFinal,
			String zona, Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque, String lote,
			Long flagLote, String labor, Long flagLabor, Long flagNumeroCosechas, String grpLabor, Long flagGrpLabor,
			Long diaslabor) throws Exception;

	public Long actualizar_mo_corte_variedad_nivel4(Long idlote, Long idvariedad, Long idetapa, Date fechaCosecha)
			throws Exception;

	public Long actualizar_promp_corte_variedad_nivel4(Long idlote, Long idvariedad, Long idetapa, Date fechaCosecha)
			throws Exception;

	public Long actualizar_ocostos_corte_variedad_nivel4(Long idlote, Long idvariedad, Long idetapa, Date fechaCosecha)
			throws Exception;

	public Long actualizar_cierre_costos_corte_variedad_nivel4(Long idlote, Long idvariedad, Long idetapa,
			Date fechaCosecha, Long ciclo) throws Exception;

	public List<CierreCostosTotalesDTO> pr_gestion_costos_cerrados(Long compania, Date fechaInicial, Date fechaFinal,
			String zona, Long flagZona, String finca, Long flagFinca, String bloque, Long flagBloque, String lote,
			Long flagLote, String labor, Long flagLabor) throws Exception;

	public Long pr_distr_costos_lotes_genericos(Long compania, Date fechaInicial, Date fechaFinal) throws Exception;

	public Long pr_borrar_distr_costos_lotes_genericos(Long compania, Date fechaInicial, Date fechaFinal)
			throws Exception;

	public Long pr_borrar_otros_costos(Long id) throws Exception;

	public Long pr_borrar_detalle_otros_costos(Long id) throws Exception;
	
	public long consec_dat_ingreso_adicional(Long compania) throws Exception;




	public List<ConsultaStockMaquinariaDTO> pr_inventario_saldo_producto_ubicacion(Long compania, Date fechaInicial,
			Date fechaFinal, String almacen, Long flagAlmacen, String producto, Long flagProducto) throws Exception;
	
	public List<ReporteCheckListDTO> pr_check_list_equipo(Long compania, Date fechaInicial, Date fechaFinal,
			String propietarioEquipo, Long flagPropietarioEquipo, String equipo, Long flagEquipo) throws Exception;
	
	public List<CostosTotalesDTO> pr_estado_mes_cierre_costos(Long compania, Date fechaInicial,
			Date fechaFinal) throws Exception;
	
	public long pr_consec_producto_tipo(Long compania, Long tipoProd) throws Exception;

	public long consec_dat_compra_madera(Long compania) throws Exception;
	
	public List<CompraMaderaDTO> pr_lista_compra_maderas(Long compania, Date fechaInicial, Date fechaFinal,
			String contratista, Long flagcontratista, Long documento, String numFactura) throws Exception;
	
	public List<ListaMaderaDTO> pr_list_maderas(Long compania, String maderaId, Long flagMadera, String tipoMadera)
			throws Exception;
	
	public Long pr_borrar_dat_compra_madera(Long id) throws Exception;
	
	public Long pr_borrar_dat_compra_madera_detalle(Long id) throws Exception;
	
	public long consec_abonos(Long compania) throws Exception;
	
	public List<CompraMaderaDTO> pr_lista_compra_maderas_abonos(Long compania, Date fechaInicial, Date fechaFinal,
			String contratista, Long flagcontratista, Long documento, String numFactura) throws Exception;
	
	public List<ListaAbonosDTO> pr_lista_abonos(Long compania, Date fechaInicio, Date fechaFinal, Long documento, 
			String numFactura) throws Exception;	
	
	public long consec_cotizacion_madera(Long compania) throws Exception;
	
	public List<TipoSubTablaDTO> pr_tipo_tabla_sub(Long compania) throws Exception;	
	
	public List<TipoSubCuartonDTO> pr_tipo_cuarton_sub(Long compania) throws Exception;	
	
	public List<CotizacionesMaderaDTO> pr_lista_cotizacion_madera(Long compania, Date fechaInicial, Date fechaFinal, Long cotId,
			Long documento, String cliente, Long flagCliente) throws Exception;
	
	public long consec_dat_inventario_madera(Long compania) throws Exception;
	public List<CompraMaderaDTO> pr_lista_compra_maderas_detalle(Long compania, Date fechaInicial, Date fechaFinal,
			String contratista, Long flagcontratista, Long documento, String numFactura, String madera, Long flagMadera) throws Exception;
	
	public List<CompraMaderaDTO> pr_liquidacion_compra_maderas(Long compania, Date fechaInicial, Date fechaFinal,
			String contratista, Long flagcontratista, Long documento, String numFactura, Long idCompra) throws Exception;
	
	public List<ConsultaInventarioMaderaDTO> pr_lista_inventario_madera(Long compania, Date fechaInicial, Date fechaFinal,
			Long documento, String tipoInventario, String origenDatos) throws Exception;
		
		public List<ConsultaInventarioMaderaDTO> pr_lista_inventario_madera_detalle(Long compania, Date fechaInicial, Date fechaFinal,
				Long documento, String tipoInventario, String origenDatos) throws Exception;
		public List<InventarioMesMaderaDTO> pr_saldo_inventario_madera_mensual(Long compania, Long anio, Long mes,
				 String diamesanio) ;
		
		public List<InventarioMesMaderaDTO> pr_resumen_diario_produccion(Long compania, Date fechaInicial, Date fechaFinal,String tipoRegistro)throws Exception;
		 
		public List<ListadoProximosMttoEquiposDTO> consultarListaProximosMttoEquiposPorVencer(Long compania, String equipo,
				Long flagEquipo, String planRevision, Long flagPlanRevision, String origenDatos,  String estadoplan) throws Exception;

		
		public Long pr_actualizar_plan_revision_det(Long idequipo, Date fecha_ult_serv, Double horas, Double km,
				String planes, String estadoPlan, Double dia) throws Exception;


		

		public List<SolicitudesMttoEquipoDTO> pr_formato_impresion_ot(Long compania, Date fechaInicial, Date fechaFinal,
				String propietario, Long flagPropietario, String equipo, Long flagEquipo, String tipoMtto,
				Long flagTipoMtto, Long idMtto) throws Exception;

		public List<ProgMttoPreventivosMaqDTO> pr_ordenes_trabajao_mtto_maq_detalle(Long compania, Date fechaInicial,
				Date fechaFinal, String equipo, Long flagEquipo, String responsableMtto, Long flagResponsable,
				Long consecutivoOt) throws Exception;
		
		
		public List<ProgMttoPreventivosMaqDTO>  pr_ordenes_trabajao_mtto_maq(Long compania, Date fechaInicial, Date fechaFinal, 
				String equipo, Long flagEquipo,
				String responsableMtto, Long flagResponsable, Long consecutivoOt , String estado_ot) throws Exception;
		
		public List<SolicitudesMttoEquipoDTO> pr_ot_plan_revision(Long compania, Date fechaInicial,
				Date fechaFinal, String equipo, Long flagEquipo,  Long idMtto) throws Exception;
		
		public List<SolicitudesMttoEquipoDTO> pr_hoja_vida_maquina(Long compania, Date fechaInicial, Date fechaFinal,
				String equipo, Long flagEquipo) throws Exception;
		
		public List<InventarioMesMaderaDTO> pr_estado_despachos_prod(Long compania, Date fechaInicial, Date fechaFinal,
				Long cliente, String producto, Long flagProducto, Long conseckardex, String remision)  throws Exception;
		
		public List<GrosorCompraMaderaNormalDTO> pr_items_grosor_compra_madera(Long compania, Long tablaAnalitica) throws Exception;
		
		public List<ConsultaCompraMateriaPrimaDTO> pr_lista_compra_materia_prima(Long compania, Date fechaInicial,
				Date fechaFinal, String contratista, Long flagContratista, Long documento) throws Exception;

		public long consultarConsecutivoDatCompraMateriaPrima(Long compania) throws Exception;

		public List<ConsultaCompraMateriaPrimaDTO> pr_inventario_detalle_materia_prima(Long compania, Date fechaInicial,
				Date fechaFinal, String contratista, Long flagContratista, String producto, Long flagProducto,
				String almacen, Long flagAlmacen, String conceptokardex, Long flagConceptokardex, Long conseckardex,
				Long factura, String finca, Long flagfinca, String lote, Long flagLote, String tipomovimiento,
				Long ordenProduccion) throws Exception;

		public long consec_orden_pedido_pt(Long compania, String origenDatos) throws Exception;

		public long consec_orden_produccion_pt(Long compania) throws Exception;

		public List<ListadoProduccionPTDTO> pr_listar_ordenes_produccion_pt(Long compania, Date fechaInicial,
				Date fechaFinal, String estado, Long documento);

		public List<ListadoPedidosPTDTO> pr_listar_ordenes_pedido_pt(Long compania, Date fechaInicial, Date fechaFinal,
				String estado, Long documento, String ingresoProduccion);

		public List<ListadoPedidosPTDTO> pr_consultar_orden_pedido_pt_id(Long compania, Long iddetalle);

		public List<ListadoGuiaDespachoMercanciaPTDTO> pr_listar_guia_descargue_mercancia(Long compania, Date fechaInicial,
				Date fechaFinal, String estado, Long documento, Long id) throws Exception;

		public List<ListadoPedidosPTDTO> pr_consultar_orden_pedido_pt_guia_id(Long compania, Long iddetalle)
				throws Exception;

		public long consec_guia_cargue_pt(Long compania) throws Exception;

		public List<ListadoProduccionPTDTO> pr_consultar_orden_produccion_pt_id(Long compania, Long iddetalle)
				throws Exception;

		public List<ConsultaCompraMateriaPrimaDTO> pr_inventario_detalle_materia_prima_oproduccion(Long compania,
				Date fechaInicial, Date fechaFinal, String contratista, Long flagContratista, String producto,
				Long flagProducto, String almacen, Long flagAlmacen, String conceptokardex, Long flagConceptokardex,
				Long conseckardex, Long factura, String finca, Long flagfinca, String lote, Long flagLote,
				String tipomovimiento, Long ordenProduccion) throws Exception;

		public List<ConsultaCompraMateriaPrimaDTO> pr_inventario_detalle_materia_prima_oproduccion_subprod(Long compania,
				Date fechaInicial, Date fechaFinal, String contratista, Long flagContratista, String producto,
				Long flagProducto, String almacen, Long flagAlmacen, String conceptokardex, Long flagConceptokardex,
				Long conseckardex, Long factura, String finca, Long flagfinca, String lote, Long flagLote,
				String tipomovimiento, Long ordenProduccion) throws Exception;

		public List<ListadoPedidosPTDTO> pr_imprimir_orden_pedido_pt_det_id(Long compania, Long iddetalle,
				Date fechaInicial, Date fechaFinal, Long documento, String ingreso_produccion) throws Exception;

		public List<ListadoProduccionPTDTO> pr_imprimir_orden_produccion_pt_det_id(Long compania, Long iddetalle,
				Date fechaInicial, Date fechaFinal, Long documento, Date fechaIniPedido, Date fechaFinPedido, Long idpedidodet) throws Exception;

		public Long pr_insert_dat_transaccion_pallet(Long compania, String tipoentrega, String postcosecha,
				Long organizacion, Long numeroetiquetas, Long usuario) throws Exception;

		public List<ListadoPalletDTO> pr_consultar_dat_transaccion_pallet(Long compania, Long numeroetiquetas,
				Date fechaInicial, Date fechaFinal, Long idRegistro) throws Exception;

		public List<ListadoPalletDTO> pr_consultar_resumen_dat_transaccion_pallet(Long compania, Long numeroetiquetas,
				Date fechaInicial, Date fechaFinal, Long idRegistro) throws Exception;
		
		
		public List<TiquetesBasculaDespachosInformeDTO> pr_remision_despacho(Long compania1,
				Date fechaInicial, Date fechaFinal, String equipo1, Long flagEquipo, Long documento, Long idRegistro,
				String contratista, Long flagContratista)throws Exception;
				
	public List<TiquetesBasculaDespachosInformeDTO> pr_remision_despacho_pallet(Long compania1,
				Date fechaInicial, Date fechaFinal, String equipo1, Long flagEquipo, Long documento, Long idRegistro,
				String contratista, Long flagContratista) throws Exception;
	
	public long consec_guia_cargue_pt_no_despachos_dia(Long compania, Date fecha)throws Exception;	
	
	public BigDecimal validar_limite_compra_madera_proveedor(Long idCompania, Long  anio, Long contratista)  throws Exception;
	public Long aumentarConexionesServidor() throws Exception;
	
	public List<CatalogProductoDTO> pr_list_productos_inventario_bobinas(Long compania, String producto, Long flagProducto,
			String tipoProducto, Long flagTipoProducto)throws Exception;
	
	public List<ListaRecursosTtaguaDTO>  pr_lista_recursos(Long compania, String tipotecnologia) throws Exception;
	public List<CostosTecnologiaPorAlternativaTtaguaDTO>  pr_comparativa_costos_tecnologia_tratamiento_agua(Long alternativa) throws Exception;
}