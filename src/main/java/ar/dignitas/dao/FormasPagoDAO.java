package ar.dignitas.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

import ar.dignitas.model.FormasPago;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class FormasPagoDAO {
	
public static ObservableList<FormasPago> buscarFormasPago(Long examen1, Long examen2) throws SQLException, ClassNotFoundException {
		
		String selectStmt = "SELECT f.IDCOEFICIENTE,  f.DESCRIPCION, f.PRIMERFECHAVENCIM, f.OBSERVACIONES FROM FORMASPAGO f ";
		
		try {
			ResultSet rsExamenes = DBUtil.dbExecuteQuery(selectStmt);
			ObservableList<FormasPago> formasPagoList = getFormasPago(rsExamenes);
			return formasPagoList;
		} catch (SQLException e) {
			Alert alert2 = new Alert(AlertType.ERROR);
			alert2.setTitle("Error de SQL");
			alert2.setContentText("Imposible mostrar las Formas de Pago" + e);
			e.printStackTrace();
			alert2.showAndWait();
			throw e;
		}
	}

	private static ObservableList<FormasPago> getFormasPago(ResultSet rs)
			throws SQLException, ClassNotFoundException {
		// Declaro una lista Observable que comprende a los objetos FormasPago
		ObservableList<FormasPago> listaFormasPago = FXCollections.observableArrayList();
		while (rs.next()) {
			FormasPago formasPago = new FormasPago();
//			formasPago.setExamen(rs.getLong("numero_fld"));
//			formasPago.setAbreviatura(rs.getString("abrev_fld"));
//			formasPago.setResultado(rs.getString("result_fld"));
			listaFormasPago.add(formasPago);
		}
		return listaFormasPago;
	}


}
