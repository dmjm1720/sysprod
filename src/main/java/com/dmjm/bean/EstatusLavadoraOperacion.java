package com.dmjm.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
import javax.inject.Named;

import com.dmjm.dao.ILavadorasDao;
import com.dmjm.dao.ILavadorasEstatusOperacionDao;
import com.dmjm.impl.LavadorasDaoImpl;
import com.dmjm.impl.LavadorasEstatusOperacionDaoImpl;
import com.dmjm.model.Lavadoras;
import com.dmjm.model.LavadorasEstatusOperacion;

@Named("lavBean")
@ViewScoped
public class EstatusLavadoraOperacion implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<LavadorasEstatusOperacion> listarLavadoras;
	private LavadorasEstatusOperacion estatusOperacion;
	private Map<String, Lavadoras> estadosPorDescripcion;	
	
	
	public EstatusLavadoraOperacion() {

	}

	@PostConstruct
	public void init() {
		listarLavadoras = new ArrayList<>();
		getListarLavadoras();

		estatusOperacion = new LavadorasEstatusOperacion();
	}

	public List<LavadorasEstatusOperacion> getListarLavadoras() {
		ILavadorasEstatusOperacionDao lDao = new LavadorasEstatusOperacionDaoImpl();
		ILavadorasDao dao = new LavadorasDaoImpl();
//		listarLavadoras = lDao.listarLavadorasEstatusOperacion();
//		return listarLavadoras;
		listarLavadoras = lDao.listarLavadorasEstatusOperacion();

	    estadosPorDescripcion = dao.listaLavadoras().stream()
	        .collect(Collectors.toMap(
	            Lavadoras::getDescripcion,
	            Function.identity(),
	            (anterior, duplicado) -> anterior
	        ));
		return listarLavadoras;
	}
	
	public Lavadoras estadoDe(String descripcion) {
	    return estadosPorDescripcion.get(descripcion);
	}
	

	public LavadorasEstatusOperacion getEstatusOperacion() {
		return estatusOperacion;
	}

	public void setEstatusOperacion(LavadorasEstatusOperacion estatusOperacion) {
		this.estatusOperacion = estatusOperacion;
	}

}
