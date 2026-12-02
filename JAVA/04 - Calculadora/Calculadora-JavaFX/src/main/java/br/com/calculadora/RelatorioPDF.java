package br.com.calculadora;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.awt.Color;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

public class RelatorioPDF {


    private static final Color AZUL = new Color(20, 39, 67);
    private static final Color DOURADO = new Color(244, 196, 48);
    private static final Color CINZA = new Color(237, 241, 246);

    // Fontes
    private final PDType1Font normal = new PDType1Font(
        Standard14Fonts.FontName.HELVETICA
    );

    private final PDType1Font negrito = new PDType1Font(
        Standard14Fonts.FontName.HELVETICA_BOLD
    );

    public void gerar(File arquivo, List<String> registros)
            throws IOException {

        try (PDDocument documento = new PDDocument()) {

            documento.getDocumentInformation()
                .setTitle("Relatório de Operações");

            documento.getDocumentInformation()
                .setAuthor("Robson Almeida");

            int registrosPorPagina = 25;

            int totalPaginas = Math.max(1,
                (int) Math.ceil(
                    registros.size() / (double) registrosPorPagina
                )
            );

            for (int pagina = 0; pagina < totalPaginas; pagina++) {

                PDPage folha = new PDPage(PDRectangle.A4);
                documento.addPage(folha);

                try (PDPageContentStream conteudo =
                        new PDPageContentStream(documento, folha)) {

                    // Cabeçalho
                    retangulo(conteudo, 40, 730, 515, 70, AZUL);

                    texto(conteudo, "CALCULADORA OPERACIONAL",
                        65, 770, 20, negrito, DOURADO);

                    texto(conteudo, "RELATÓRIO DE OPERAÇÕES",
                        65, 747, 12, negrito, Color.WHITE);

                    retangulo(conteudo, 40, 725, 515, 4, DOURADO);

                    String data = LocalDateTime.now().format(
                        DateTimeFormatter.ofPattern(
                            "dd/MM/yyyy HH:mm:ss"
                        )
                    );

                    texto(conteudo, "Data de emissão: " + data,
                        40, 700, 11, normal, AZUL);

                    texto(conteudo,
                        "Total de operações: " + registros.size(),
                        40, 680, 11, normal, AZUL);

                    // Cabeçalho da tabela
                    retangulo(conteudo, 40, 640, 515, 25, AZUL);

                    texto(conteudo, "DATA E HORÁRIO",
                        50, 648, 10, negrito, Color.WHITE);

                    texto(conteudo, "OPERAÇÃO E RESULTADO",
                        220, 648, 10, negrito, Color.WHITE);

                    int inicio = pagina * registrosPorPagina;

                    int fim = Math.min(
                        inicio + registrosPorPagina,
                        registros.size()
                    );

                    float y = 618;


                    for (int i = inicio; i < fim; i++) {

                        String[] partes = registros.get(i)
                            .split("\\|", 2);

                        String dataOperacao = partes[0].trim();

                        String operacao = partes.length > 1
                            ? partes[1].trim() : "";

                        operacao = operacao.replace("−", "-");

                        if (i % 2 == 0) {
                            retangulo(conteudo,
                                40, y - 6, 515, 22, CINZA);
                        }

                        texto(conteudo, dataOperacao,
                            50, y, 10, normal, AZUL);

                        // Reduzir a fonte em operações longas
                        float tamanho = 10;

                        while (normal.getStringWidth(operacao)
                                / 1000 * tamanho > 325
                                && tamanho > 1) {
                            tamanho -= 0.5f;
                        }

                        texto(conteudo, operacao,
                            220, y, tamanho, normal, AZUL);

                        y -= 22;
                    }

                    if (registros.isEmpty()) {
                        texto(conteudo,
                            "Nenhuma operação registrada.",
                            50, 618, 11, normal, AZUL);
                    }


                    retangulo(conteudo, 40, 65, 515, 2, DOURADO);

                    texto(conteudo,
                        "SEGURANÇA - PRECISÃO - TECNOLOGIA",
                        165, 48, 9, negrito, AZUL);

                    texto(conteudo,
                        "Desenvolvido por Robson Almeida",
                        40, 30, 9, normal, AZUL);

                    texto(conteudo,
                        "Página " + (pagina + 1)
                            + " de " + totalPaginas,
                        470, 30, 9, normal, AZUL);
                }
            }


            documento.save(arquivo);
        }
    }


    private void texto(PDPageContentStream conteudo,
                       String mensagem,
                       float x, float y,
                       float tamanho,
                       PDType1Font fonte,
                       Color cor) throws IOException {

        conteudo.beginText();
        conteudo.setFont(fonte, tamanho);
        conteudo.setNonStrokingColor(cor);
        conteudo.newLineAtOffset(x, y);
        conteudo.showText(mensagem);
        conteudo.endText();
    }

    private void retangulo(PDPageContentStream conteudo,
                           float x, float y,
                           float largura, float altura,
                           Color cor) throws IOException {

        conteudo.setNonStrokingColor(cor);
        conteudo.addRect(x, y, largura, altura);
        conteudo.fill();
    }
}
