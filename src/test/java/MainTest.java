import org.example.ColaboradorComissionado;
import org.example.ColaboradorProducao;
import org.example.Main;
import org.example.colaborador;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void deveCadastrarColaboradorPadrao() {

        // Simula os dados digitados pelo usuário
        String entrada = "1001\nAna Souza\n3000,00\n";

        InputStream entradaOriginal = System.in;

        try {
            System.setIn(new ByteArrayInputStream(
                    entrada.getBytes()
            ));

            // Cria uma lista vazia de colaboradores
            List<colaborador> colaboradores = new ArrayList<>();

            // Executa o cadastro de colaborador padrão
            Main.CadastraColaborador(colaboradores, 1);

            // Verifica se o colaborador foi adicionado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.get(0);

            // Verifica os dados cadastrados
            assertEquals(1001, cadastrado.getMatricula());
            assertEquals("Ana Souza", cadastrado.getNome());
            assertEquals(3000.00, cadastrado.getSalarioBase(), 0.01);

        } finally {
            // Restaura a entrada original
            System.setIn(entradaOriginal);
        }
    }

    @Test
    void deveCadastrarColaboradorComissionado() {

        // Simula os dados digitados pelo usuário
        String entrada = "1002\nBruno Lima\n2000\n10000\n5\n";

        InputStream entradaOriginal = System.in;

        try {
            System.setIn(new ByteArrayInputStream(
                    entrada.getBytes()
            ));

            // Cria uma lista vazia de colaboradores
            List<colaborador> colaboradores = new ArrayList<>();

            // Executa o cadastro de colaborador comissionado
            Main.CadastraColaborador(colaboradores, 2);

            // Verifica se o colaborador foi adicionado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.get(0);

            // Verifica os dados cadastrados
            assertEquals(1002, cadastrado.getMatricula());
            assertEquals("Bruno Lima", cadastrado.getNome());
            assertEquals(2000.00, cadastrado.getSalarioBase(), 0.01);

            // Verifica se o colaborador é comissionado
            assertInstanceOf(ColaboradorComissionado.class, cadastrado);

            // Converte para colaborador comissionado
            ColaboradorComissionado comissionado =
                    (ColaboradorComissionado) cadastrado;

            // Verifica os dados específicos do comissionado
            assertEquals(10000.00, comissionado.getValorVendas(), 0.01);
            assertEquals(5.00, comissionado.getPercentualComissao(), 0.01);

        } finally {
            // Restaura a entrada original
            System.setIn(entradaOriginal);
        }
    }

    @Test
    void deveCadastrarColaboradorProducao() {

        // Simula os dados digitados pelo usuário
        String entrada = "1003\nCarla Dias\n1800\n200\n2,50\n";

        InputStream entradaOriginal = System.in;

        try {
            System.setIn(new ByteArrayInputStream(
                    entrada.getBytes()
            ));

            // Cria uma lista vazia de colaboradores
            List<colaborador> colaboradores = new ArrayList<>();

            // Executa o cadastro de colaborador por produção
            Main.CadastraColaborador(colaboradores, 3);

            // Verifica se o colaborador foi adicionado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.get(0);

            // Verifica os dados cadastrados
            assertEquals(1003, cadastrado.getMatricula());
            assertEquals("Carla Dias", cadastrado.getNome());
            assertEquals(1800.00, cadastrado.getSalarioBase(), 0.01);

            // Verifica se o colaborador é por produção
            assertInstanceOf(ColaboradorProducao.class, cadastrado);

            // Converte para colaborador por produção
            ColaboradorProducao producao =
                    (ColaboradorProducao) cadastrado;

            // Verifica os dados específicos da produção
            assertEquals(200, producao.getQuantidadePecas());
            assertEquals(2.50, producao.getValorPorPeca(), 0.01);

        } finally {
            // Restaura a entrada original
            System.setIn(entradaOriginal);
        }
    }
    @Test
    void naoDeveCadastrarColaboradorComNomeVazio() {

        // Simula os dados digitados pelo usuário
        String entrada = "1004\n   \nAna Souza\n1800,0\n";

        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;

        ByteArrayOutputStream saida =
                new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(
                    entrada.getBytes()
            ));

            System.setOut(new PrintStream(saida));

            // Cria uma lista vazia de colaboradores
            List<colaborador> colaboradores = new ArrayList<>();

            // Executa o cadastro de colaborador padrão
            Main.CadastraColaborador(colaboradores, 1);

            // Verifica se o colaborador foi adicionado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.get(0);

            // Verifica se o nome vazio foi recusado
            assertTrue(saida.toString().contains(
                    "Nome invalido. Por favor, digite um nome nao vazio."
            ));

            // Verifica se o nome válido foi aceito
            assertEquals("Ana Souza", cadastrado.getNome());

            // Verifica os demais dados
            assertEquals(1004, cadastrado.getMatricula());
            assertEquals(1800.00, cadastrado.getSalarioBase(), 0.01);

        } finally {
            // Restaura a entrada e saída originais
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
        }
    }
    @Test
    void naoDeveAceitarSalarioNegativo() {

        // Simula os dados digitados pelo usuário
        String entrada = "1005\nAna Souza\n-1.00\n2000.00\n";

        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;
        Locale localeOriginal = Locale.getDefault();

        ByteArrayOutputStream saida =
                new ByteArrayOutputStream();

        try {
            Locale.setDefault(Locale.US);
            System.setIn(new ByteArrayInputStream(
                    entrada.getBytes()
            ));

            System.setOut(new PrintStream(saida));

            // Cria uma lista vazia de colaboradores
            List<colaborador> colaboradores = new ArrayList<>();

            // Executa o cadastro de colaborador padrão
            Main.CadastraColaborador(colaboradores, 1);

            // Verifica se o cadastro foi realizado após corrigir o salário
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.get(0);

            // Verifica se a mensagem de salário inválido foi apresentada
            assertTrue(saida.toString().contains(
                    "Entrada invalida. Digite um salario nao negativo."
            ));

            // Verifica se o salário válido foi aceito
            assertEquals(2000.00, cadastrado.getSalarioBase(), 0.01);

            // Verifica os demais dados
            assertEquals(1005, cadastrado.getMatricula());
            assertEquals("Ana Souza", cadastrado.getNome());

        } finally {
            // Restaura as configurações originais
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
            Locale.setDefault(localeOriginal);
        }
    }
    @Test
    void deveAceitarSalarioBaseZero() {

        // Simula os dados digitados pelo usuário
        String entrada = "1006\nAna Souza\n0.00\n";

        InputStream entradaOriginal = System.in;
        Locale localeOriginal = Locale.getDefault();

        try {
            Locale.setDefault(Locale.US);

            System.setIn(new ByteArrayInputStream(
                    entrada.getBytes()
            ));

            // Cria uma lista vazia de colaboradores
            List<colaborador> colaboradores = new ArrayList<>();

            // Executa o cadastro de colaborador padrão
            Main.CadastraColaborador(colaboradores, 1);

            // Verifica se o colaborador foi adicionado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.get(0);

            // Verifica os dados cadastrados
            assertEquals(1006, cadastrado.getMatricula());
            assertEquals("Ana Souza", cadastrado.getNome());

            // Verifica se o salário zero foi aceito
            assertEquals(0.00, cadastrado.getSalarioBase(), 0.01);

        } finally {
            // Restaura as configurações originais
            System.setIn(entradaOriginal);
            Locale.setDefault(localeOriginal);
        }
    }
    @Test
    void naoDeveAceitarVendasNegativas() {

        // Simula os dados digitados pelo usuário:
        String entrada = "1007\nAna Souza\n2000\n-100\n500\n5\n";

        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;
        Locale localeOriginal = Locale.getDefault();

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {
            Locale.setDefault(Locale.US);

            System.setIn(new ByteArrayInputStream(
                    entrada.getBytes()
            ));

            System.setOut(new PrintStream(saida));

            // Cria uma lista vazia de colaboradores
            List<colaborador> colaboradores = new ArrayList<>();

            // Executa o cadastro de colaborador comissionado
            Main.CadastraColaborador(colaboradores, 2);

            // Verifica se o colaborador foi cadastrado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.get(0);

            // Verifica se o colaborador é comissionado
            assertInstanceOf(ColaboradorComissionado.class, cadastrado);

            ColaboradorComissionado comissionado =
                    (ColaboradorComissionado) cadastrado;

            // Verifica se a mensagem de erro sobre vendas foi exibida
            assertTrue(saida.toString().contains("Entrada invalida. Por favor, digite um numero nao negativo para o valor das vendas."));

            // Verifica se o valor negativo foi recusado
            // e o valor válido foi aceito
            assertEquals(500.00, comissionado.getValorVendas(), 0.01);

            // Verifica os demais dados do colaborador
            assertEquals(1007, cadastrado.getMatricula());
            assertEquals("Ana Souza", cadastrado.getNome());
            assertEquals(2000.00, cadastrado.getSalarioBase(), 0.01);

            // Verifica o percentual de comissão
            assertEquals(5.00, comissionado.getPercentualComissao(), 0.01);

        } finally {
            // Restaura as configurações originais
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
            Locale.setDefault(localeOriginal);
        }
    }
    @Test
    void naoDeveAceitarPercentualComissaoNegativo() {

        // Simula os dados digitados pelo usuário:
        String entrada = "1008\nAna Souza\n2000\n5000\n-5\n5\n";

        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;
        Locale localeOriginal = Locale.getDefault();

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {
            Locale.setDefault(Locale.US);

            System.setIn(new ByteArrayInputStream(
                    entrada.getBytes()
            ));

            System.setOut(new PrintStream(saida));

            // Cria uma lista vazia de colaboradores
            List<colaborador> colaboradores = new ArrayList<>();

            // Executa o cadastro de colaborador comissionado
            Main.CadastraColaborador(colaboradores, 2);

            // Verifica se o colaborador foi cadastrado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.get(0);

            // Verifica se o colaborador é comissionado
            assertInstanceOf(ColaboradorComissionado.class, cadastrado);

            ColaboradorComissionado comissionado =
                    (ColaboradorComissionado) cadastrado;

            // Verifica se a mensagem de erro sobre o percentual foi exibida
            assertTrue(saida.toString().contains("Entrada invalida. Por favor, digite um numero nao negativo para o percentual de comissão."));

            // Verifica se o percentual negativo foi recusado
            // e o percentual válido foi aceito
            assertEquals(5.00, comissionado.getPercentualComissao(), 0.01);

            // Verifica os demais dados do colaborador
            assertEquals(1008, cadastrado.getMatricula());
            assertEquals("Ana Souza", cadastrado.getNome());
            assertEquals(2000.00, cadastrado.getSalarioBase(), 0.01);

            // Verifica o valor das vendas
            assertEquals(5000.00, comissionado.getValorVendas(), 0.01);

        } finally {
            // Restaura as configurações originais
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
            Locale.setDefault(localeOriginal);
        }
    }
    @Test
    void naoDeveAceitarQuantidadeProduzidaNegativa() {

        // Simula os dados digitados pelo usuário:
        String entrada = "1009\nAna Souza\n1800\n-1\n200\n2.50\n";

        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;
        Locale localeOriginal = Locale.getDefault();

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {
            Locale.setDefault(Locale.US);

            System.setIn(new ByteArrayInputStream(
                    entrada.getBytes()
            ));

            System.setOut(new PrintStream(saida));

            // Cria uma lista vazia de colaboradores
            List<colaborador> colaboradores = new ArrayList<>();

            // Executa o cadastro de colaborador por produção
            Main.CadastraColaborador(colaboradores, 3);

            // Verifica se o colaborador foi cadastrado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.get(0);

            // Verifica se o colaborador é por produção
            assertInstanceOf(ColaboradorProducao.class, cadastrado);

            ColaboradorProducao producao =
                    (ColaboradorProducao) cadastrado;

            // Verifica se a mensagem de erro sobre a quantidade foi exibida
            assertTrue(saida.toString().contains("Entrada invalida. Por favor, digite um numero inteiro nao negativo para a quantidade de pecas produzidas."));

            // Verifica se a quantidade negativa foi recusada
            // e a quantidade válida foi aceita
            assertEquals(200, producao.getQuantidadePecas());

            // Verifica os demais dados do colaborador
            assertEquals(1009, cadastrado.getMatricula());
            assertEquals("Ana Souza", cadastrado.getNome());
            assertEquals(1800.00, cadastrado.getSalarioBase(), 0.01);

            // Verifica o valor recebido por peça
            assertEquals(2.50, producao.getValorPorPeca(), 0.01);

        } finally {
            // Restaura as configurações originais
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
            Locale.setDefault(localeOriginal);
        }
    }
    @Test
    void naoDeveAceitarValorPorPecaNegativo() {

        // Simula os dados digitados pelo usuário:
        String entrada = "1010\nAna Souza\n1800\n200\n-2.50\n2.50\n";

        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;
        Locale localeOriginal = Locale.getDefault();

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {
            Locale.setDefault(Locale.US);

            System.setIn(new ByteArrayInputStream(
                    entrada.getBytes()
            ));

            System.setOut(new PrintStream(saida));

            // Cria uma lista vazia de colaboradores
            List<colaborador> colaboradores = new ArrayList<>();

            // Executa o cadastro de colaborador por produção
            Main.CadastraColaborador(colaboradores, 3);

            // Verifica se o colaborador foi cadastrado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.get(0);

            // Verifica se o colaborador é por produção
            assertInstanceOf(ColaboradorProducao.class, cadastrado);

            ColaboradorProducao producao =
                    (ColaboradorProducao) cadastrado;

            // Verifica se a mensagem de erro sobre o valor por unidade foi exibida
            assertTrue(saida.toString().contains("Entrada invalida. Por favor, digite um numero nao negativo para o valor por peca."));

            // Verifica se o valor negativo foi recusado
            // e o valor válido foi aceito
            assertEquals(2.50, producao.getValorPorPeca(), 0.01);

            // Verifica os demais dados do colaborador
            assertEquals(1010, cadastrado.getMatricula());
            assertEquals("Ana Souza", cadastrado.getNome());
            assertEquals(1800.00, cadastrado.getSalarioBase(), 0.01);

            // Verifica a quantidade produzida
            assertEquals(200, producao.getQuantidadePecas());

        } finally {
            // Restaura as configurações originais
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
            Locale.setDefault(localeOriginal);
        }
    }
    @Test
    void naoDeveAceitarLetrasNaMatricula() {

        // Primeiro digita letras e depois cancela o cadastro
        String entrada = "abc\n0\n";

        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(entrada.getBytes()));
            System.setOut(new PrintStream(saida));

            List<colaborador> colaboradores = new ArrayList<>();

            Main.CadastraColaborador(colaboradores, 1);

            // Verifica se nenhum colaborador foi cadastrado
            assertEquals(0, colaboradores.size());

            // Verifica se o programa apresentou uma mensagem de erro
            assertTrue(saida.toString().contains("Entrada inválida, digite apenas números inteiros!"));

        } finally {
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
        }
    }
    @Test
    void naoDeveAceitarLetrasNoSalario() {

        // Informa matrícula, nome e letras no salário
        String entrada = "1011\nAna Souza\nabc\n";

        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(entrada.getBytes()));
            System.setOut(new PrintStream(saida));

            List<colaborador> colaboradores = new ArrayList<>();

            Main.CadastraColaborador(colaboradores, 1);

            // Verifica se nenhum colaborador foi cadastrado
            assertEquals(0, colaboradores.size());

            // Verifica se o programa apresentou uma mensagem de erro
            assertTrue(saida.toString().contains("Entrada invalida. Digite um numero valido para o salario base."));

        } finally {
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
        }
    }
    @Test
    void naoDeveAceitarLetrasNaOpcaoMenu() {

        // Simula a digitação de letras e depois uma opção válida (0)
        String entrada = "abc\n0\n";

        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(entrada.getBytes()));
            System.setOut(new PrintStream(saida));

            // Executa o menu
            int opcao = Main.menu();

            // Verifica se o programa aceitou a opção válida
            assertEquals(0, opcao);

            // Verifica se a mensagem de erro foi exibida
            assertTrue(saida.toString().contains("Entrada inválida! Digite uma opção numérica."));

        } finally {
            // Restaura as configurações originais
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
        }
    }
}

