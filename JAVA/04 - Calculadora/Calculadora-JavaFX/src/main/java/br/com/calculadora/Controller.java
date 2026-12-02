package br.com.calculadora;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.scene.input.KeyEvent;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.Modality;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

public class Controller {


    @FXML
    private Label visor;

    @FXML
    private Label historico;

    @FXML
    private VBox painelCientifico;

    @FXML
    private Button btnModo;



    private final Operacoes calculo = new Operacoes();
    private final Historico registroHistorico = new Historico();

    private double primeiroNumero;
    private String operador = "";

    private boolean novoNumero = true;
    private boolean substituirEntrada = false;
    private boolean modoCientifico = false;


    @FXML
    private void digitarNumero(ActionEvent event) {

        Button botao = (Button) event.getSource();

        inserirNumero(botao.getText());
    }

    private void inserirNumero(String numero) {

        String texto = visor.getText();

        if (novoNumero || substituirEntrada
                || texto.equals("0")
                || texto.equals("Erro")) {

            visor.setText(numero);

            novoNumero = false;
            substituirEntrada = false;

        } else {

            // Limitar a quantidade de caracteres
            if (texto.length() < 18) {
                visor.setText(texto + numero);
            }
        }
    }


    @FXML
    private void digitarDecimal() {

        if (novoNumero || substituirEntrada
                || visor.getText().equals("Erro")) {

            visor.setText("0.");

            novoNumero = false;
            substituirEntrada = false;

        } else if (!visor.getText().contains(".")
                && visor.getText().length() < 18) {

            visor.setText(visor.getText() + ".");
        }
    }

    @FXML
    private void selecionarOperacao(ActionEvent event) {

        Button botao = (Button) event.getSource();

        definirOperacao(botao.getText());
    }

    private void definirOperacao(String simbolo) {

        if (visor.getText().equals("Erro")) {
            return;
        }

        try {

            if (!operador.isEmpty() && !novoNumero) {

                calcular();

                if (visor.getText().equals("Erro")) {
                    return;
                }
            }

            primeiroNumero = Double.parseDouble(
                visor.getText()
            );

            operador = simbolo;

            historico.setText(
                formatar(primeiroNumero) + " " + operador
            );

            novoNumero = true;
            substituirEntrada = false;

        } catch (ArithmeticException | NumberFormatException e) {

            exibirErro(e.getMessage());
        }
    }


    @FXML
    private void calcular() {

        if (operador.isEmpty() || novoNumero) {
            return;
        }

        try {

            double segundoNumero = Double.parseDouble(
                visor.getText()
            );

            double resultado;

            switch (operador) {

                case "+":
                    resultado = calculo.somar(
                        primeiroNumero, segundoNumero
                    );
                    break;

                case "−":
                    resultado = calculo.subtrair(
                        primeiroNumero, segundoNumero
                    );
                    break;

                case "×":
                    resultado = calculo.multiplicar(
                        primeiroNumero, segundoNumero
                    );
                    break;

                case "÷":
                    resultado = calculo.dividir(
                        primeiroNumero, segundoNumero
                    );
                    break;

                case "^":
                    resultado = calculo.potencia(
                        primeiroNumero, segundoNumero
                    );
                    break;

                default:
                    throw new ArithmeticException(
                        "Operação inválida"
                    );
            }

            String expressao =
                formatar(primeiroNumero) + " " +
                operador + " " +
                formatar(segundoNumero);

            String valor = formatar(resultado);

            historico.setText(expressao + " =");
            visor.setText(valor);

            salvarHistorico(expressao, valor);

            operador = "";
            novoNumero = true;
            substituirEntrada = false;

        } catch (ArithmeticException | NumberFormatException e) {

            exibirErro(e.getMessage());
        }
    }


    @FXML
    private void limpar() {

        visor.setText("0");
        historico.setText("");

        primeiroNumero = 0;
        operador = "";

        novoNumero = true;
        substituirEntrada = false;
    }


    @FXML
    private void apagar() {

        if (novoNumero || substituirEntrada
                || visor.getText().equals("Erro")) {
            return;
        }

        String texto = visor.getText();

        if (texto.length() > 1) {

            texto = texto.substring(
                0, texto.length() - 1
            );

            if (texto.equals("-")) {
                texto = "0";
            }

            visor.setText(texto);

        } else {

            visor.setText("0");
        }
    }

    @FXML
    private void porcentagem() {

        if (visor.getText().equals("Erro")) {
            return;
        }

        try {

            double numero = Double.parseDouble(
                visor.getText()
            );

            double resultado = calculo.porcentagem(numero);

            visor.setText(formatar(resultado));

            novoNumero = false;
            substituirEntrada = true;

        } catch (ArithmeticException | NumberFormatException e) {

            exibirErro(e.getMessage());
        }
    }


    @FXML
    private void inverterSinal() {

        if (visor.getText().equals("Erro")) {
            return;
        }

        try {

            double numero = Double.parseDouble(
                visor.getText()
            );

            double resultado = calculo.inverterSinal(numero);

            String valor = formatar(resultado);

            visor.setText(valor);

            novoNumero = false;
            substituirEntrada = valor.contains("E");

        } catch (ArithmeticException | NumberFormatException e) {

            exibirErro(e.getMessage());
        }
    }


    private String formatar(double numero) {

        if (!Double.isFinite(numero)) {

            throw new ArithmeticException(
                "Resultado inválido"
            );
        }

        if (numero == 0) {
            return "0";
        }

        BigDecimal valor = BigDecimal.valueOf(numero)
            .round(
                new MathContext(15, RoundingMode.HALF_UP)
            )
            .stripTrailingZeros();

        if (Math.abs(numero) >= 1e15
                || Math.abs(numero) < 1e-9) {

            return valor.toString();
        }

        return valor.toPlainString();
    }




    private void exibirErro(String mensagem) {

        visor.setText("Erro");

        historico.setText(
            mensagem == null ? "Operação inválida" : mensagem
        );

        primeiroNumero = 0;
        operador = "";

        novoNumero = true;
        substituirEntrada = false;
    }




    public void teclado(KeyEvent event) {

        // Preservar atalhos do sistema
        if (event.isControlDown()
                || event.isAltDown()
                || event.isMetaDown()) {
            return;
        }

        String tecla = event.getText();

        switch (event.getCode()) {

            case ENTER:
                calcular();
                break;

            case BACK_SPACE:
                apagar();
                break;

            case ESCAPE:
            case DELETE:
                limpar();
                break;

            default:

                if (tecla.matches("[0-9]")) {

                    inserirNumero(tecla);

                } else {

                    switch (tecla) {

                        case "+":
                            definirOperacao("+");
                            break;

                        case "-":
                            definirOperacao("−");
                            break;

                        case "*":
                            definirOperacao("×");
                            break;

                        case "/":
                            definirOperacao("÷");
                            break;

                        case "^":
                            definirOperacao("^");
                            break;

                        case ".":
                        case ",":
                            digitarDecimal();
                            break;

                        case "=":
                            calcular();
                            break;

                        case "%":
                            porcentagem();
                            break;

                        default:
                            return;
                    }
                }
        }

        event.consume();
    }




    private void salvarHistorico(
            String expressao, String resultado) {

        try {

            registroHistorico.adicionar(
                expressao, resultado
            );

        } catch (IOException e) {

            System.err.println(
                "Erro ao salvar histórico: " +
                e.getMessage()
            );
        }
    }




    @FXML
    private void abrirHistorico() {

        try {

            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/historico.fxml")
            );

            Scene scene = new Scene(
                loader.load(), 460, 500
            );

            scene.getStylesheets().add(
                getClass()
                    .getResource("/historico.css")
                    .toExternalForm()
            );

            Stage janela = new Stage();

            janela.setTitle("Histórico de Operações");
            janela.setScene(scene);

            // Permitir redimensionar o histórico
            janela.setResizable(true);

            janela.setMinWidth(460);
            janela.setMinHeight(450);

            janela.getIcons().add(
                new Image(
                    getClass()
                        .getResource("/icone.png")
                        .toExternalForm()
                )
            );

            janela.initOwner(
                visor.getScene().getWindow()
            );

            janela.initModality(Modality.WINDOW_MODAL);

            janela.show();

        } catch (IOException e) {

            Alert alerta = new Alert(
                Alert.AlertType.ERROR
            );

            alerta.setTitle("Erro");

            alerta.setHeaderText(
                "Falha ao abrir o histórico"
            );

            alerta.setContentText(e.getMessage());

            alerta.showAndWait();
        }
    }




    @FXML
    private void alternarModo() {

        modoCientifico = !modoCientifico;

        painelCientifico.setVisible(modoCientifico);
        painelCientifico.setManaged(modoCientifico);

        btnModo.setText(
            modoCientifico
                ? "MODO PADRÃO"
                : "MODO CIENTÍFICO"
        );

        atualizarTamanhoMinimo();
    }




    private void atualizarTamanhoMinimo() {

        Scene scene = visor.getScene();

        Stage janela = (Stage) scene.getWindow();

        Parent raiz = scene.getRoot();


        raiz.applyCss();
        raiz.layout();


        double bordaHorizontal = Math.max(
            0, janela.getWidth() - scene.getWidth()
        );

        double bordaVertical = Math.max(
            0, janela.getHeight() - scene.getHeight()
        );


        double larguraMinima =
            raiz.minWidth(-1) + bordaHorizontal;

        double alturaMinima =
            raiz.minHeight(scene.getWidth())
                + bordaVertical;

        janela.setMinWidth(
            Math.max(300, larguraMinima)
        );

        janela.setMinHeight(
            Math.max(450, alturaMinima)
        );


        if (janela.isMaximized()
                || janela.isFullScreen()) {
            return;
        }


        if (janela.getWidth() < janela.getMinWidth()) {

            janela.setWidth(janela.getMinWidth());
        }

        if (janela.getHeight() < janela.getMinHeight()) {

            janela.setHeight(janela.getMinHeight());
        }


    }




    @FXML
    private void operacaoCientifica(ActionEvent event) {

        Button botao = (Button) event.getSource();

        String funcao = botao.getText();

        try {

            // Constantes matemáticas
            if (funcao.equals("π")) {

                visor.setText(formatar(calculo.pi()));

                novoNumero = false;
                substituirEntrada = true;

                return;
            }

            if (funcao.equals("e")) {

                visor.setText(formatar(calculo.euler()));

                novoNumero = false;
                substituirEntrada = true;

                return;
            }

            if (visor.getText().equals("Erro")) {
                return;
            }

            double numero = Double.parseDouble(
                visor.getText()
            );

            double resultado;

            String expressao;

            switch (funcao) {

                case "sin":

                    resultado = calculo.seno(numero);

                    expressao =
                        "sin(" + formatar(numero) + "°)";

                    break;

                case "cos":

                    resultado = calculo.cosseno(numero);

                    expressao =
                        "cos(" + formatar(numero) + "°)";

                    break;

                case "tan":

                    resultado = calculo.tangente(numero);

                    expressao =
                        "tan(" + formatar(numero) + "°)";

                    break;

                case "log":

                    resultado = calculo.logaritmo(numero);

                    expressao =
                        "log(" + formatar(numero) + ")";

                    break;

                case "ln":

                    resultado = calculo.logaritmoNatural(
                        numero
                    );

                    expressao =
                        "ln(" + formatar(numero) + ")";

                    break;

                case "√x":

                    resultado = calculo.raizQuadrada(
                        numero
                    );

                    expressao =
                        "sqrt(" + formatar(numero) + ")";

                    break;

                case "x²":

                    resultado = calculo.quadrado(numero);

                    expressao = formatar(numero) + "^2";

                    break;

                case "x!":

                    resultado = calculo.fatorial(numero);

                    expressao = formatar(numero) + "!";

                    break;

                case "1/x":

                    resultado = calculo.inverso(numero);

                    expressao = "1 / " + formatar(numero);

                    break;

                default:

                    return;
            }


            if (funcao.equals("sin")
                    || funcao.equals("cos")
                    || funcao.equals("tan")) {

                if (Math.abs(resultado) < 1e-15) {
                    resultado = 0;
                }
            }

            String valor = formatar(resultado);

            visor.setText(valor);

            historico.setText(expressao + " =");

            salvarHistorico(expressao, valor);

            novoNumero = operador.isEmpty();

            substituirEntrada = true;

        } catch (ArithmeticException | NumberFormatException e) {

            exibirErro(e.getMessage());
        }
    }
}
