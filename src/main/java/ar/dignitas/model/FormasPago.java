package ar.dignitas.model;

import java.time.LocalDate;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class FormasPago {

	private StringProperty descripcion;
	private IntegerProperty idCoeficiente;
	private SimpleObjectProperty<LocalDate> primerFechaVto;
	private StringProperty observaciones;
	
	public FormasPago() {
		descripcion = new SimpleStringProperty();
		idCoeficiente = new SimpleIntegerProperty();
		primerFechaVto = new SimpleObjectProperty<>();
		observaciones = new SimpleStringProperty();
	}
	
	public FormasPago(String descripcion, Integer idCoeficiente, LocalDate primerFechaVto, String observaciones) {
		this.descripcion = new SimpleStringProperty(descripcion);
		this.idCoeficiente = new SimpleIntegerProperty(idCoeficiente);
		this.primerFechaVto = new SimpleObjectProperty<>(primerFechaVto);
		this.descripcion = new SimpleStringProperty(observaciones);
	}

	public StringProperty descripcionProperty() {
		return this.descripcion;
	}
	

	public String getDescripcion() {
		return this.descripcionProperty().get();
	}
	

	public void setDescripcion(final String descripcion) {
		this.descripcionProperty().set(descripcion);
	}
	

	public IntegerProperty idCoeficienteProperty() {
		return this.idCoeficiente;
	}
	

	public int getIdCoeficiente() {
		return this.idCoeficienteProperty().get();
	}
	

	public void setIdCoeficiente(final int idCoeficiente) {
		this.idCoeficienteProperty().set(idCoeficiente);
	}
	

	public SimpleObjectProperty<LocalDate> primerFechaVtoProperty() {
		return this.primerFechaVto;
	}
	

	public LocalDate getPrimerFechaVto() {
		return this.primerFechaVtoProperty().get();
	}
	

	public void setPrimerFechaVto(final LocalDate primerFechaVto) {
		this.primerFechaVtoProperty().set(primerFechaVto);
	}
	

	public StringProperty observacionesProperty() {
		return this.observaciones;
	}
	

	public String getObservaciones() {
		return this.observacionesProperty().get();
	}
	

	public void setObservaciones(final String observaciones) {
		this.observacionesProperty().set(observaciones);
	}
	

	
	
}
