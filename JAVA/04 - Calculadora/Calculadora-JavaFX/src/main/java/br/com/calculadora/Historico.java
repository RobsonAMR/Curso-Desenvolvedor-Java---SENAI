package br.com.calculadora;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Historico {


    private static final Path PASTA = Path.of(
        System.getProperty("user.home"),
        "CalculadoraOperacional"
    );

    private static final Path ARQUIVO =
        PASTA.resolve("historico.txt");


    private static final DateTimeFormatter FORMATO =
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");


    public void adicionar(String operacao, String resultado)
            throws IOException {

        Files.createDirectories(PASTA);

        String dataHora = LocalDateTime.now().format(FORMATO);

        String registro = dataHora + " | " +
            operacao + " = " + resultado;

        Files.writeString(
            ARQUIVO,
            registro + System.lineSeparator(),
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
        );
    }


    public List<String> listar() throws IOException {

        if (!Files.exists(ARQUIVO)) {
            return new ArrayList<>();
        }

        List<String> registros =
            new ArrayList<>(Files.readAllLines(ARQUIVO));


        Collections.reverse(registros);

        return registros;
    }


    public void limpar() throws IOException {

        Files.deleteIfExists(ARQUIVO);
    }
}
