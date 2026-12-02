package br.com.calculadora;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.input.KeyEvent;
import javafx.scene.image.Image;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        exibirSplash(stage);
    }


    private void exibirSplash(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/splash.fxml")
        );

        Scene scene = new Scene(
            loader.load(), 500, 400
        );

        scene.getStylesheets().add(
            getClass()
                .getResource("/splash.css")
                .toExternalForm()
        );


        Stage splash = new Stage();

        splash.initStyle(StageStyle.UNDECORATED);

        splash.setTitle("Calculadora Operacional");
        splash.setScene(scene);
        splash.setResizable(false);


        splash.getIcons().add(carregarIcone());

        splash.show();
        splash.centerOnScreen();

        SplashController controller = loader.getController();

        controller.iniciar(() -> {

            try {


                abrirCalculadora(stage);


                splash.close();

            } catch (Exception e) {

                exibirErro(e);

                splash.close();

                Platform.exit();
            }
        });
    }


    private void abrirCalculadora(Stage stage)
            throws Exception {

        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/calculadora.fxml")
        );


        Rectangle2D tela =
            Screen.getPrimary().getVisualBounds();


        double largura = Math.min(
            380, tela.getWidth()
        );

        double altura = Math.min(
            540, tela.getHeight() - 40
        );

        Scene scene = new Scene(
            loader.load(), largura, altura
        );

        scene.getStylesheets().add(
            getClass()
                .getResource("/style.css")
                .toExternalForm()
        );

        Controller controller = loader.getController();

        scene.addEventFilter(
            KeyEvent.KEY_PRESSED,
            controller::teclado
        );


        stage.setTitle("Calculadora Operacional");

        stage.setScene(scene);


        stage.setResizable(true);


        stage.getIcons().add(carregarIcone());

        stage.show();


        scene.getRoot().applyCss();
        scene.getRoot().layout();


        double bordaHorizontal =
            stage.getWidth() - scene.getWidth();

        double bordaVertical =
            stage.getHeight() - scene.getHeight();

        double larguraMinima =
            scene.getRoot().minWidth(-1)
                + bordaHorizontal;

        double alturaMinima =
            scene.getRoot().minHeight(scene.getWidth())
                + bordaVertical;

        stage.setMinWidth(
            Math.max(300, larguraMinima)
        );

        stage.setMinHeight(
            Math.max(450, alturaMinima)
        );


        stage.setWidth(
            Math.max(
                stage.getWidth(),
                stage.getMinWidth()
            )
        );

        stage.setHeight(
            Math.max(
                stage.getHeight(),
                stage.getMinHeight()
            )
        );

        stage.centerOnScreen();
    }


    private Image carregarIcone() {

        return new Image(
            getClass()
                .getResource("/icone.png")
                .toExternalForm()
        );
    }


    private void exibirErro(Exception e) {

        e.printStackTrace();

        Alert alerta = new Alert(
            Alert.AlertType.ERROR
        );

        alerta.setTitle("Erro de inicialização");

        alerta.setHeaderText(
            "Não foi possível iniciar a calculadora"
        );

        alerta.setContentText(e.getMessage());

        alerta.showAndWait();
    }


    public static void main(String[] args) {

        launch(args);
    }
}
