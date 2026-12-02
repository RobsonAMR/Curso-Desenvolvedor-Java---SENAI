package br.com.calculadora;

import java.io.IOException;
import java.io.File;
import javafx.stage.FileChooser;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;

public class HistoricoController {

    @FXML
    private ListView<String> listaHistorico;

    private final Historico historico = new Historico();


    @FXML
    public void initialize() {
        carregarHistorico();
    }


    @FXML
    private void carregarHistorico() {

        try {

            listaHistorico.getItems().setAll(
                historico.listar()
            );

        } catch (IOException e) {

            mostrarMensagem(
                "Erro",
                "Não foi possível carregar o histórico."
            );
        }
    }


    @FXML
    private void copiar() {

        String registro = listaHistorico
            .getSelectionModel()
            .getSelectedItem();

        if (registro == null) {

            mostrarMensagem(
                "Atenção",
                "Selecione uma operação para copiar."
            );

            return;
        }

        ClipboardContent conteudo = new ClipboardContent();
        conteudo.putString(registro);

        Clipboard.getSystemClipboard().setContent(conteudo);
    }


    @FXML
    private void limparHistorico() {

        Alert confirmacao = new Alert(
            Alert.AlertType.CONFIRMATION
        );

        confirmacao.setTitle("Limpar histórico");
        confirmacao.setHeaderText("Excluir todos os registros?");
        confirmacao.setContentText(
            "Esta operação não poderá ser desfeita."
        );

        if (confirmacao.showAndWait()
                .orElse(ButtonType.CANCEL) == ButtonType.OK) {

            try {

                historico.limpar();
                carregarHistorico();

            } catch (IOException e) {

                mostrarMensagem(
                    "Erro",
                    "Não foi possível excluir o histórico."
                );
            }
        }
    }

    private void mostrarMensagem(String titulo, String mensagem) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }

// Exportar histórico para PDF
@FXML
private void exportarPDF() {

    if (listaHistorico.getItems().isEmpty()) {
        mostrarMensagem(
            "Atenção",
            "Não existem operações para exportar."
        );
        return;
    }

    // Janela para escolher onde salvar
    FileChooser seletor = new FileChooser();

    seletor.setTitle("Salvar relatório de operações");

    seletor.getExtensionFilters().add(
        new FileChooser.ExtensionFilter(
            "Documento PDF", "*.pdf"
        )
    );


    String data = LocalDateTime.now().format(
        DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss")
    );

    seletor.setInitialFileName(
        "Historico_Calculadora_" + data + ".pdf"
    );

    File arquivo = seletor.showSaveDialog(
        listaHistorico.getScene().getWindow()
    );


    if (arquivo == null) {
        return;
    }


    if (!arquivo.getName().toLowerCase().endsWith(".pdf")) {
        arquivo = new File(arquivo.getAbsolutePath() + ".pdf");
    }

    try {

        RelatorioPDF relatorio = new RelatorioPDF();

        relatorio.gerar(arquivo, historico.listar());

        mostrarMensagem(
            "Exportação concluída",
            "Relatório salvo com sucesso!\n\n"
                + arquivo.getAbsolutePath()
        );

    } catch (IOException | IllegalArgumentException e) {

        mostrarMensagem(
            "Erro",
            "Não foi possível gerar o PDF.\n"
                + e.getMessage()
        );
    }
}

}
