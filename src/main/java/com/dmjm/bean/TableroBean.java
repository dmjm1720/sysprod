package com.dmjm.bean;

import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
import javax.inject.Named;

import com.dmjm.dao.ILavadorasDao;
import com.dmjm.impl.LavadorasDaoImpl;
import com.dmjm.model.Lavadoras;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("tableroBean")
@ViewScoped
public class TableroBean implements Serializable {

	private static final long serialVersionUID = 1L;

	public TableroBean() {
		// TODO Auto-generated constructor stub
	}

	private List<Lavadoras> lavadoras;
	private String filtro;
	private String nombreSeleccionado;

	@PostConstruct
	public void init() {
		cargarLavadoras();
	}

	public String getFiltro() {
		return filtro;
	}

	public void setFiltro(String filtro) {
		this.filtro = filtro;
	}

	public String getNombreSeleccionado() {
		return nombreSeleccionado;
	}

	public void setNombreSeleccionado(String nombreSeleccionado) {
		this.nombreSeleccionado = nombreSeleccionado;
	}

	
//	public List<Lavadoras> getLavadorasFiltradas() {
//	    if (lavadoras == null) {
//	        return java.util.Collections.emptyList();
//	    }
//
//	    String nombre = nombreSeleccionado == null
//	        ? ""
//	        : nombreSeleccionado.trim();
//
//	    String texto = filtro == null
//	        ? ""
//	        : filtro.trim().toLowerCase(java.util.Locale.ROOT);
//
//	    return lavadoras.stream()
//	        // El menú filtra por nombre exacto
//	        .filter(l -> nombre.isEmpty()
//	            || (l.getNombre() != null
//	                && l.getNombre().trim().equalsIgnoreCase(nombre)))
//
//	        // El campo de texto busca por nombre o descripción
//	        .filter(l -> texto.isEmpty()
//	            || (l.getNombre() != null
//	                && l.getNombre().toLowerCase(java.util.Locale.ROOT).contains(texto))
//	            || (l.getDescripcion() != null
//	                && l.getDescripcion().toLowerCase(java.util.Locale.ROOT).contains(texto)))
//	        .collect(java.util.stream.Collectors.toList());
//	}
	
	
	public List<Lavadoras> getLavadorasFiltradas() {
		if (lavadoras == null) {
			return List.of();
		}

		String texto = filtro == null ? "" : filtro.trim().toLowerCase();
		String nombre = nombreSeleccionado == null ? "" : nombreSeleccionado.trim();

		return lavadoras.stream()
				.filter(l -> nombre.isEmpty() || (l.getNombre() != null && l.getNombre().equalsIgnoreCase(nombre)))
				.filter(l -> texto.isEmpty() || (l.getNombre() != null && l.getNombre().toLowerCase().contains(texto))
						|| (l.getDescripcion() != null && l.getDescripcion().toLowerCase().contains(texto)))
				.toList();
	}
//    public List<Lavadoras> getLavadorasFiltradas() {
//        if (filtro == null || filtro.isBlank()) {
//            return lavadoras;
//        }
//
//        String texto = filtro.trim().toLowerCase();
//
//        return lavadoras.stream()
//            .filter(l -> l.getDescripcion() != null
//                && l.getDescripcion().toLowerCase().contains(texto))
//            .toList();
//    }

	public void cargarLavadoras() {
		ILavadorasDao lavadorasImpl = new LavadorasDaoImpl();
		lavadoras = lavadorasImpl.listaLavadoras();

		if (lavadoras == null) {
			lavadoras = new ArrayList<>();
		}
	}

	public List<Lavadoras> getLavadoras() {
		return lavadoras;
	}

	public String obtenerEstadoCss(Integer estado) {
		if (estado == null) {
			return "proceso";
		}

		return switch (estado) {
		case 1 -> "lista";
		case 2 -> "proceso";
		case 3 -> "retraso";
		default -> "proceso";
		};
	}

	public String obtenerEstadoTexto(Integer estado) {
		if (estado == null) {
			return "Sin estado";
		}

		return switch (estado) {
		case 1 -> "Lista";
		case 2 -> "En proceso";
		case 3 -> "Retraso";
		default -> "Estado " + estado;
		};
	}

}
