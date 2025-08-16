package ar.dignitas.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.Date;

import ar.dignitas.dao.ConsultaPreciosDAO;
import ar.dignitas.dao.DBUtil;
import ar.dignitas.model.Articulos;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

public class Abi {
	@FXML
	private TextField txtCodigo;
	@FXML
	private TextField txtDescripcion;
	@FXML
	private Button btnAbout;
	@FXML
	private Label lblFecha;
	@FXML
	private Label lblHora;
	@FXML
	private TextField txtPrecioContado;
	@FXML
	private TextField txtPrecioFinanciado;
	@FXML
	private ImageView imgLogo;
	
	private static double dragOffsetX = 0;
	private static double dragOffsetY = 0;
	
	private static final DateFormat sdf = new SimpleDateFormat("dd MMM yyyy");
	
	ObservableList<Articulos> listaPrecios = FXCollections.observableArrayList();
	
	/**
	 * Initializes the controller class. This method is automatically called
	 * after the fxml file has been loaded.
	 */
	@FXML
	public void initialize() throws FileNotFoundException, SQLException {
		
		Date date = new Date();
	    lblFecha.setText((sdf.format(date)));
	    
	    Timeline clock = new Timeline(new KeyFrame(Duration.ZERO, e -> {        
	    	LocalTime currentTime = LocalTime.now();
	    	lblHora.setText(currentTime.getHour() + ":" + currentTime.getMinute() + ":" + currentTime.getSecond());
	    }),
	         new KeyFrame(Duration.seconds(1))
	    );
	    clock.setCycleCount(Animation.INDEFINITE);
	    clock.play();
	    
	    imgLogo.setImage(new Image("/images/vitris.png"));
		imgLogo.setSmooth(true);
		
//		Platform.runLater(() -> {
//			try {
//				DBUtil.dbConnect();
//			} catch (SQLException e) {
//				e.printStackTrace();
//			}
//		});
		
		btnAbout.setOnAction(event -> {
			try {
				String fxmlFile = "/fxml/about.fxml";
				FXMLLoader loader = new FXMLLoader();
				Parent root = (Parent) loader.load(getClass().getResourceAsStream(fxmlFile));
				
				Stage stage = new Stage();
				stage.setAlwaysOnTop(true);
				stage.setResizable(false);
				stage.initStyle(StageStyle.UNDECORATED);
    			stage.initModality(Modality.APPLICATION_MODAL);
				
    			Scene scene = new Scene(root);
    			scene.getStylesheets().add("/styles/style2.css");
				
				scene.setOnMousePressed(e1 -> {
    				dragOffsetX = e1.getSceneX();
    				dragOffsetY = e1.getSceneY();
    			});

    			scene.setOnMouseDragged(e1 -> {
    				stage.setX(e1.getScreenX() - dragOffsetX);
    				stage.setY(e1.getScreenY() - dragOffsetY);
    			});

    			stage.addEventHandler(KeyEvent.KEY_PRESSED, (KeyEvent ev) -> {
    				if (KeyCode.ESCAPE == ev.getCode()) {
    					stage.close();
    				}
    			});

				stage.centerOnScreen();
				stage.setScene(scene);
				stage.show();

			} catch (IOException e1) {
				e1.printStackTrace();
			}

		});
		
		txtCodigo.setOnKeyPressed(event -> {
			
			if (event.getCode() == KeyCode.ENTER) {

				try {
					if (DBUtil.dbConnect()) {

						String[] parts = txtCodigo.getText().split("\\(");
						try {
							mostrarPrecios(parts[0].strip());
							txtCodigo.requestFocus();
							txtCodigo.selectAll();
						} catch (Exception e1) {
							e1.printStackTrace();
						}
						txtCodigo.requestFocus();
					}
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
		});

	}

	private Boolean mostrarPrecios(String articulo) throws Exception, IndexOutOfBoundsException {
		
		DecimalFormat df = new DecimalFormat("$###,###.##");
		
		double porcentualFinanciado = Double.valueOf("1.18");
		
		try {
			
			listaPrecios = ConsultaPreciosDAO.buscarPrecios(articulo);
			
			txtPrecioContado.setText(df.format(listaPrecios.get(0).getPrecioPublico()));
			
			double precioFinanciado = porcentualFinanciado * listaPrecios.get(0).getPrecioPublico();
			
//			txtPrecioFinanciado.setText(String.format("%.2f", precioFinanciado));
			txtPrecioFinanciado.setText(df.format(precioFinanciado));
			
			
			txtDescripcion.setText(listaPrecios.get(0).getDescripcion());
			
		} catch (SQLException | IndexOutOfBoundsException e) {
			Alert alert = new Alert(AlertType.ERROR);
			alert.setTitle("Error de SQL");
			alert.setHeaderText("Imposible Mostrar los Precios");
			alert.setContentText("Verifique Existencia en Stock\r\n");
			e.printStackTrace();
			alert.showAndWait()
			.filter(response -> response == ButtonType.OK)
			.ifPresent(response -> txtCodigo.requestFocus());    	
		}
		
		return listaPrecios.isEmpty();
	}
	
}
