package com.dmjm.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class Lavadoras implements Serializable {

	private static final long serialVersionUID = 1L;
	private int idLavadora;
	private String nombre;
	private String descripcion;
	private Integer estado;
	private String etapa;
	private BigDecimal capacidadKilos;
	private Integer operacion;
	private String material;
	private String factura;
	private String proveedor;
	private Date fechaInicial;
	private Date horaInicial;
	private Integer kgCargados;
	private Date tiempoPreparacion;
	private Date tiempoRestante;
	private Date fechaFinal;
	private Date horaFinal;

	public Lavadoras() {
	}

	public Lavadoras(int idLavadora) {
		this.idLavadora = idLavadora;
	}

	public Lavadoras(int idLavadora, String nombre, String descripcion, Integer estado, String etapa,
			BigDecimal capacidadKilos, Integer operacion, String material, String factura, String proveedor,
			Date fechaInicial, Date horaInicial, Integer kgCargados, Date tiempoPreparacion, Date tiempoRestante,
			Date fechaFinal, Date horaFinal) {
		this.idLavadora = idLavadora;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.estado = estado;
		this.etapa = etapa;
		this.capacidadKilos = capacidadKilos;
		this.operacion = operacion;
		this.material = material;
		this.factura = factura;
		this.proveedor = proveedor;
		this.fechaInicial = fechaInicial;
		this.horaInicial = horaInicial;
		this.kgCargados = kgCargados;
		this.tiempoPreparacion = tiempoPreparacion;
		this.tiempoRestante = tiempoRestante;
		this.fechaFinal = fechaFinal;
		this.horaFinal = horaFinal;
	}

	public int getIdLavadora() {
		return this.idLavadora;
	}

	public void setIdLavadora(int idLavadora) {
		this.idLavadora = idLavadora;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Integer getEstado() {
		return this.estado;
	}

	public void setEstado(Integer estado) {
		this.estado = estado;
	}

	public String getEtapa() {
		return this.etapa;
	}

	public void setEtapa(String etapa) {
		this.etapa = etapa;
	}

	public BigDecimal getCapacidadKilos() {
		return capacidadKilos;
	}

	public void setCapacidadKilos(BigDecimal capacidadKilos) {
		this.capacidadKilos = capacidadKilos;
	}

	public Integer getOperacion() {
		return operacion;
	}

	public void setOperacion(Integer operacion) {
		this.operacion = operacion;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	public String getFactura() {
		return factura;
	}

	public void setFactura(String factura) {
		this.factura = factura;
	}

	public String getProveedor() {
		return proveedor;
	}

	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}

	public Date getFechaInicial() {
		return fechaInicial;
	}

	public void setFechaInicial(Date fechaInicial) {
		this.fechaInicial = fechaInicial;
	}

	public Date getHoraInicial() {
		return horaInicial;
	}

	public void setHoraInicial(Date horaInicial) {
		this.horaInicial = horaInicial;
	}

	public Integer getKgCargados() {
		return kgCargados;
	}

	public void setKgCargados(Integer kgCargados) {
		this.kgCargados = kgCargados;
	}

	public Date getTiempoPreparacion() {
		return tiempoPreparacion;
	}

	public void setTiempoPreparacion(Date tiempoPreparacion) {
		this.tiempoPreparacion = tiempoPreparacion;
	}

	public Date getTiempoRestante() {
		return tiempoRestante;
	}

	public void setTiempoRestante(Date tiempoRestante) {
		this.tiempoRestante = tiempoRestante;
	}

	public Date getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(Date fechaFinal) {
		this.fechaFinal = fechaFinal;
	}

	public Date getHoraFinal() {
		return horaFinal;
	}

	public void setHoraFinal(Date horaFinal) {
		this.horaFinal = horaFinal;
	}

}
