
package com.promad.recursoasignado.service;

import com.promad.recursoasignado.dto.ResponseMovimientosRecursoDto;
import com.promad.recursoasignado.form.FormGetCatTiposRazonamiento;
import com.promad.recursoasignado.form.FormGetListaDetenidosLesionadosRecurso;
import com.promad.recursoasignado.form.FormGetListaDetenidosLesionadosTodos;
import com.promad.recursoasignado.form.FormInsertDetalleLesionadoDetenido;
import com.promad.recursoasignado.form.FormInsertDetalleMuerto;
import com.promad.recursoasignado.form.FormInsertDetenidosEvento;
import com.promad.recursoasignado.form.FormInsertLesionadosEvento;
import com.promad.recursoasignado.form.FormInsertMuertosEvento;
import com.promad.recursoasignado.form.FormInsertRazonamientoRecurso;
import com.promad.recursoasignado.form.FormQuitaDetalleLesionadoDetenido;
import com.promad.recursoasignado.form.FormQuitaDetenidosEvento;
import com.promad.recursoasignado.form.FormQuitaLesionadosEvento;
import com.promad.recursoasignado.form.FormQuitaMuertosEvent;
import com.promad.recursoasignado.form.aaaForm;

import reactor.core.publisher.Mono;

public interface RecursosAsignadosRetiroEventoService {

	public Mono<String> sumaLesionadosEvento(FormInsertLesionadosEvento parametrosDataDto);

	public Mono<String> sumaDetenidosEvento(FormInsertDetenidosEvento parametrosDataDto);

	public Mono<String> sumaMuertosEvento(FormInsertMuertosEvento parametrosDataDto);

	public Mono<String> quitaLesionadosEvento(FormQuitaLesionadosEvento parametrosDataDto);

	public Mono<String> quitaDetenidosEvento(FormQuitaDetenidosEvento parametrosDataDto);

	public Mono<String> quitaMuertosEvento(FormQuitaMuertosEvent parametrosDataDto);

	public Mono<String> razonamientoRecurso(FormInsertRazonamientoRecurso parametrosDataDto);

	public Mono<String> saveDetenidosDetalle(FormInsertDetalleLesionadoDetenido parametrosDataDto);

	public Mono<String> saveLesionadosDetalle(FormInsertDetalleLesionadoDetenido parametrosDataDto);

	public Mono<String> saveMuertosDetalle(FormInsertDetalleMuerto parametrosDataDto);

	public Mono<String> getListaDetenidos(FormGetListaDetenidosLesionadosRecurso parametrosDataDto);

	public Mono<String> getListaLesionados(FormGetListaDetenidosLesionadosRecurso parametrosDataDto);

	public Mono<String> getListaMuertos(FormGetListaDetenidosLesionadosRecurso parametrosDataDto);

	public Mono<String> deleteLesionadosDetenidosDetalle(FormQuitaDetalleLesionadoDetenido parametrosDataDto);

	public Mono<String> getCatTiposRazonamiento(FormGetCatTiposRazonamiento parametrosDataDto);

	public Mono<String> getListaDetenidosLesionadosDeTodosRecursos(
			FormGetListaDetenidosLesionadosTodos parametrosDataDto);

	public Mono<String> getCatTiposAtencion(FormGetCatTiposRazonamiento parametrosDataDto);

	public Mono<String> getCatTiposPaciente(FormGetCatTiposRazonamiento parametrosDataDto);

	public Mono<String> getCatTiposLesionado(FormGetCatTiposRazonamiento parametrosDataDto);

	public Mono<String> getCatTiposInvolucrado(FormGetCatTiposRazonamiento parametrosDataDto);

	public Mono<String> getCatRolPersona(FormGetCatTiposRazonamiento parametrosDataDto);

	public Mono<String> getCatEstatusDetenidoLesionado(FormGetCatTiposRazonamiento parametrosDataDto);

	public Mono<String> test(aaaForm parametrosDataDto);

	Mono<String> enviaMensajeWS(String mensaje, ResponseMovimientosRecursoDto resp);

}
