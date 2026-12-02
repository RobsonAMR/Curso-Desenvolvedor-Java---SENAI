package br.com.calculadora;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class SplashController {

    @FXML
    private VBox painelSplash;

    @FXML
    private ProgressBar barraProgresso;

    @FXML
    private Label lblStatus;

    @FXML
    private Label lblPorcentagem;


    @FXML
    public void initialize() {

        barraProgresso.setProgress(0);
        lblPorcentagem.setText("0%");
        lblStatus.setText("Inicializando sistema...");

        painelSplash.setOpacity(0);
    }


    public void iniciar(Runnable aoFinalizar) {

        // Animação suave de entrada
        FadeTransition entrada = new FadeTransition(
            Duration.millis(600),
            painelSplash
        );

        entrada.setFromValue(0);
        entrada.setToValue(1);
        entrada.play();



        barraProgresso.progressProperty().addListener(
            (observable, valorAnterior, valorAtual) -> {

                int porcentagem = (int) Math.round(
                    valorAtual.doubleValue() * 100
                );

                lblPorcentagem.setText(
                    porcentagem + "%"
                );
            }
        );



        Timeline carregamento = new Timeline(

            new KeyFrame(
                Duration.ZERO,

                new KeyValue(
                    barraProgresso.progressProperty(), 0
                )
            ),

            new KeyFrame(
                Duration.millis(750),

                evento -> lblStatus.setText(
                    "Preparando funções matemáticas..."
                ),

                new KeyValue(
                    barraProgresso.progressProperty(), 0.25
                )
            ),

            new KeyFrame(
                Duration.millis(1500),

                evento -> lblStatus.setText(
                    "Preparando histórico de operações..."
                ),

                new KeyValue(
                    barraProgresso.progressProperty(), 0.50
                )
            ),

            new KeyFrame(
                Duration.millis(2250),

                evento -> lblStatus.setText(
                    "Preparando interface gráfica..."
                ),

                new KeyValue(
                    barraProgresso.progressProperty(), 0.75
                )
            ),

            new KeyFrame(
                Duration.millis(3000),

                evento -> lblStatus.setText(
                    "Sistema pronto!"
                ),

                new KeyValue(
                    barraProgresso.progressProperty(), 1.0
                )
            )
        );



        carregamento.setOnFinished(evento -> {

            finalizar(aoFinalizar);

        });

        carregamento.play();
    }




    private void finalizar(Runnable aoFinalizar) {

        FadeTransition saida = new FadeTransition(
            Duration.millis(400),
            painelSplash
        );

        saida.setDelay(Duration.millis(300));

        saida.setFromValue(1);
        saida.setToValue(0);

        saida.setOnFinished(evento -> {

            aoFinalizar.run();

        });

        saida.play();
    }
}
