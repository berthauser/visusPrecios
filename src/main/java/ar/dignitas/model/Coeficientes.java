package ar.dignitas.model;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class Coeficientes {
	
	private final DoubleProperty coeficiente;
	private final IntegerProperty cuotas;
	
	public Coeficientes() {
		this.coeficiente = new SimpleDoubleProperty();
		this.cuotas = new SimpleIntegerProperty();
	}
	
	public Coeficientes(Double coeficiente, Integer cuotas) {
		this();
		this.coeficiente.set(coeficiente);
		this.cuotas.set(cuotas);
	}

	public DoubleProperty getCoeficiente() {
		return coeficiente;
	}

	public IntegerProperty getCuotas() {
		return cuotas;
	}

	@Override
	public String toString() {
		return "Coeficientes [coeficiente=" + coeficiente + ", cuotas=" + cuotas + ", getCoeficiente()="
				+ getCoeficiente() + ", getCuotas()=" + getCuotas() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

}
