import org.example.*;
import org.example.connection.DataBaseConnection;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static org.example.Main.*;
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
            CadastraColaborador(colaboradores, 1);

            // Verifica se o colaborador foi adicionado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.getFirst();

            // Verifica os dados cadastrados
            assertEquals(1001, cadastrado.getMatricula());
            assertEquals("Ana Souza", cadastrado.getNome());
            assertEquals(3000.00, cadastrado.getSalarioBase(), 0.01);

        } finally {
            // Restaura a entrada original
            System.setIn(entradaOriginal);
            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador WHERE nome = 'Ana Souza' AND matricula = 1001;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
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
            CadastraColaborador(colaboradores, 2);

            // Verifica se o colaborador foi adicionado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.getFirst();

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

            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador_comissionado WHERE nome = 'Bruno Lima' AND matricula = 1002;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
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
            CadastraColaborador(colaboradores, 3);

            // Verifica se o colaborador foi adicionado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.getFirst();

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

            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador_producao WHERE nome = 'Carla Dias' AND matricula = 1003;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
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
            CadastraColaborador(colaboradores, 1);

            // Verifica se o colaborador foi adicionado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.getFirst();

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

            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador WHERE nome = 'Ana Souza' AND matricula = 1004;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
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
            CadastraColaborador(colaboradores, 1);

            // Verifica se o cadastro foi realizado após corrigir o salário
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.getFirst();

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

            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador WHERE nome = 'Ana Souza' AND matricula = 1005;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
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
            CadastraColaborador(colaboradores, 1);

            // Verifica se o colaborador foi adicionado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.getFirst();

            // Verifica os dados cadastrados
            assertEquals(1006, cadastrado.getMatricula());
            assertEquals("Ana Souza", cadastrado.getNome());

            // Verifica se o salário zero foi aceito
            assertEquals(0.00, cadastrado.getSalarioBase(), 0.01);

        } finally {
            // Restaura as configurações originais
            System.setIn(entradaOriginal);
            Locale.setDefault(localeOriginal);

            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador WHERE nome = 'Ana Souza' AND matricula = 1006;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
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
            CadastraColaborador(colaboradores, 2);

            // Verifica se o colaborador foi cadastrado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.getFirst();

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

            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador_comissionado WHERE nome = 'Ana Souza' AND matricula = 1007;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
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
            CadastraColaborador(colaboradores, 2);

            // Verifica se o colaborador foi cadastrado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.getFirst();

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

            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador_comissionado WHERE nome = 'Ana Souza' AND matricula = 1008;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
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
            CadastraColaborador(colaboradores, 3);

            // Verifica se o colaborador foi cadastrado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.getFirst();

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

            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador_producao WHERE nome = 'Ana Souza' AND matricula = 1009;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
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
            CadastraColaborador(colaboradores, 3);

            // Verifica se o colaborador foi cadastrado
            assertEquals(1, colaboradores.size());

            // Recupera o colaborador cadastrado
            colaborador cadastrado = colaboradores.getFirst();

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

            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador_producao WHERE nome = 'Ana Souza' AND matricula = 1010;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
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

            CadastraColaborador(colaboradores, 1);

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

            CadastraColaborador(colaboradores, 1);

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

    @Test
    void deveListarOsTresTiposDeColaboradores() {

        // Salva as configurações originais
        PrintStream saidaOriginal = System.out;
        Locale localeOriginal = Locale.getDefault();

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {
            Locale.setDefault(Locale.US);
            System.setOut(new PrintStream(saida));

            // Cria a lista de colaboradores
            List<colaborador> colaboradores = new ArrayList<>();

            // Cadastra um colaborador padrão
            colaboradores.add(
                    new ColaboradorPadrao(
                            1001,
                            "Ana Souza",
                            3000.00
                    )
            );

            // Cadastra um colaborador comissionado
            colaboradores.add(
                    new ColaboradorComissionado(
                            1002,
                            "Bruno Lima",
                            2000.00,
                            10000.00,
                            5.00
                    )
            );

            // Cadastra um colaborador por produção
            colaboradores.add(
                    new ColaboradorProducao(
                            1003,
                            "Carla Dias",
                            1800.00,
                            200,
                            2.50
                    )
            );

            // Executa o método de listagem
            listarColaboradores(colaboradores);

            // Captura tudo que foi exibido no console
            String resultado = saida.toString();

            // Verifica se os três colaboradores estão na lista
            assertEquals(3, colaboradores.size());

            // Verifica os dados do colaborador padrão
            assertTrue(resultado.contains("1001"));
            assertTrue(resultado.contains("Ana Souza"));
            assertTrue(resultado.contains("3000.0"));

            // Verifica os dados do colaborador comissionado
            assertTrue(resultado.contains("1002"));
            assertTrue(resultado.contains("Bruno Lima"));
            assertTrue(resultado.contains("2000.0"));

            // Verifica os adicionais do comissionado
            assertTrue(resultado.contains("Valor das Vendas"));
            assertTrue(resultado.contains("10000.0"));
            assertTrue(resultado.contains("Percentual de Comissão"));
            assertTrue(resultado.contains("5.0"));
            assertTrue(resultado.contains("Comissão"));

            // Verifica os dados do colaborador por produção
            assertTrue(resultado.contains("1003"));
            assertTrue(resultado.contains("Carla Dias"));
            assertTrue(resultado.contains("1800.0"));

            // Verifica os adicionais do colaborador por produção
            assertTrue(resultado.contains("Valor da Peca"));
            assertTrue(resultado.contains("Quantidade de Pecas"));
            assertTrue(resultado.contains("Produtividade"));

            // Verifica se os salários finais foram exibidos
            assertTrue(resultado.contains("Salário Final"));

            // Verifica se a listagem foi apresentada
            assertTrue(resultado.contains("Lista de Colaboradores:"));

        } finally {
            // Restaura as configurações originais
            System.setOut(saidaOriginal);
            Locale.setDefault(localeOriginal);


            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador WHERE nome = 'Ana Souza' AND matricula = 1001;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador_comissionado" +
                        " WHERE nome = 'Bruno Lima' AND matricula = 1002;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador_producao" +
                        " WHERE nome = 'Carla Dias' AND matricula = 1003;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    @Test
    void deveCadastrarAnaEditarSalarioEConsultarNovoValor() {

        // Salva as configurações originais
        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {

            // Cria a lista de colaboradores
            List<colaborador> colaboradores = new ArrayList<>();

            System.setOut(new PrintStream(saida));

            // 1. Simula as entradas do cadastro
            String dadosCadastro = "1001\n" + "Ana Souza\n" + "3000\n";

            System.setIn(new ByteArrayInputStream(
                    dadosCadastro.getBytes()));

            // Cadastra Ana como colaboradora padrão
            CadastraColaborador(colaboradores, 1);

            // Verifica se Ana foi cadastrada
            assertEquals(1, colaboradores.size());
            assertEquals("Ana Souza", colaboradores.getFirst().getNome());
            assertEquals(3000.00,
                    colaboradores.getFirst().getSalarioBase(), 0.001);

            // 2. Simula as entradas da edição
            String dadosEdicao =
                    "1001\n" +
                            "3\n" +
                            "3200\n" +
                            "0\n";

            System.setIn(new ByteArrayInputStream(
                    dadosEdicao.getBytes()));

            // Executa a edição
            editarColaborador(colaboradores);

            // Verifica o resultado da edição
            colaborador ana = colaboradores.get(0);

            // Exibe o resultado para diagnóstico
            System.err.println("Salário após edição: " +
                    ana.getSalarioBase());

            System.err.println("Saída do sistema: " + saida);

            // Verificações
            assertEquals(3200.00, ana.getSalarioBase(), 0.001);

            // Verifica a mensagem de atualização
            assertTrue(saida.toString().contains(
                    "Salário base atualizado!"));

            // 4. Exibe os dados atualizados
            ana.exibirDados();

        } finally {

            // Restaura as configurações originais
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador WHERE nome = 'Ana Souza' AND matricula = 1001;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    @Test
    void deveCadastrarExcluirAnaEVerificarLista() {

        // Salva as configurações originais
        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {

            // Cria a lista de colaboradores
            List<colaborador> colaboradores = new ArrayList<>();

            System.setOut(new PrintStream(saida));

            // 1. Simula as entradas do cadastro
            String dadosCadastro = "1001\n" + "Ana Souza\n" + "3000\n";

            System.setIn(new ByteArrayInputStream(
                    dadosCadastro.getBytes()));

            // Cadastra Ana como colaboradora padrão
            CadastraColaborador(colaboradores, 1);

            // Verifica se Ana foi cadastrada
            assertEquals(1, colaboradores.size());
            assertEquals("Ana Souza", colaboradores.getFirst().getNome());

            // 2. Simula a exclusão da Ana
            String dadosExclusao = "1001\n8\n0\n";

            System.setIn(new ByteArrayInputStream(
                    dadosExclusao.getBytes()));

            // Executa a exclusão através do método de edição
            editarColaborador(colaboradores);

            // Verifica se a Ana foi removida da lista
            assertTrue(colaboradores.isEmpty());

            // Captura somente a saída da listagem
            ByteArrayOutputStream saidaLista = new ByteArrayOutputStream();
            System.setOut(new PrintStream(saidaLista));

            listarColaboradores(colaboradores);

            // Verifica se a lista foi exibida sem a Ana
            assertTrue(saidaLista.toString().contains("Lista de Colaboradores:"));
            assertFalse(saidaLista.toString().contains("Ana Souza"));

        } finally {

            // Restaura as configurações originais
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);

            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador WHERE nome = 'Ana Souza' AND matricula = 1001;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    @Test
    void naoDeveAlterarColaboradorComMatriculaInexistente() {

        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {
            List<colaborador> colaboradores = new ArrayList<>();

            colaboradores.add(new ColaboradorPadrao(1001, "Ana Souza", 3000));

            System.setOut(new PrintStream(saida));

            // Informa matrícula inexistente
            String dados = "9999\n";

            System.setIn(new ByteArrayInputStream(dados.getBytes()));

            editarColaborador(colaboradores);

            // Verifica se a Ana continua na lista
            assertEquals(1, colaboradores.size());
            assertEquals(1001, colaboradores.getFirst().getMatricula());

            // Verifica a mensagem de erro
            assertTrue(saida.toString().contains("Colaborador não encontrado"));

        } finally {
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
        }
    }

    @Test
    void naoDeveExcluirColaboradorComMatriculaInexistente() {

        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {
            List<colaborador> colaboradores = new ArrayList<>();

            colaboradores.add(new ColaboradorPadrao(1001, "Ana Souza", 3000));

            System.setOut(new PrintStream(saida));

            // Informa matrícula inexistente
            String dados = "9999\n";

            System.setIn(new ByteArrayInputStream(dados.getBytes()));

            editarColaborador(colaboradores);

            // Verifica se nenhum colaborador foi excluído
            assertEquals(1, colaboradores.size());
            assertEquals(1001, colaboradores.getFirst().getMatricula());

            // Verifica a mensagem de erro
            assertTrue(saida.toString().contains("Colaborador não encontrado"));

        } finally {
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
        }
    }

    @Test
    void deveGerarFolhaPagamentoDosTresColaboradores() {

        // Salva a saída original do console
        PrintStream saidaOriginal = System.out;

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {
            List<colaborador> colaboradores = new ArrayList<>();

            // Cadastra os três colaboradores
            colaboradores.add(new ColaboradorPadrao(
                    1001, "Ana Souza", 3000.00
            ));

            colaboradores.add(new ColaboradorComissionado(
                    1002, "Bruno Lima", 2000.00, 10000.00, 5.00
            ));

            colaboradores.add(new ColaboradorProducao(
                    1003, "Carla Dias", 1800.00, 200, 2.50
            ));

            // Captura a saída do console
            System.setOut(new PrintStream(saida));

            // Gera a folha de pagamento
            gerarFolhaPagamento(colaboradores);

            String resultado = saida.toString();

            // Verifica o título da folha
            assertTrue(resultado.contains("Folha de Pagamento:"));

            // Verifica os dados da Ana
            assertTrue(resultado.contains("Matricula: 1001"));
            assertTrue(resultado.contains("Nome: Ana Souza"));
            assertTrue(resultado.contains("Salario Final: R$ 3000.0"));

            // Verifica os dados do Bruno
            assertTrue(resultado.contains("Matricula: 1002"));
            assertTrue(resultado.contains("Nome: Bruno Lima"));
            assertTrue(resultado.contains("Salario Final: R$ 2500.0"));

            // Verifica os dados da Carla
            assertTrue(resultado.contains("Matricula: 1003"));
            assertTrue(resultado.contains("Nome: Carla Dias"));
            assertTrue(resultado.contains("Salario Final: R$ 2300.0"));

            // Verifica o total da folha de pagamento
            assertTrue(resultado.contains("Total de salarios: R$ 7800.0"));

        } finally {
            System.setOut(saidaOriginal);
            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador WHERE nome = 'Ana Souza' AND matricula = 1001;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador_comissionado WHERE nome = 'Bruno Lima' AND matricula = 1002;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador_producao WHERE nome = 'Carla Dias' AND matricula = 1003;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    @Test
    void deveGerarFolhaIndividualSomenteDaCarla() {
        // Salva as configurações originais
        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {
            List<colaborador> colaboradores = new ArrayList<>();

            // Cadastra os três colaboradores
            colaboradores.add(new ColaboradorPadrao(
                    1001, "Ana Souza", 3000.00
            ));

            colaboradores.add(new ColaboradorComissionado(
                    1002, "Bruno Lima", 2000.00, 10000.00, 5.00
            ));

            colaboradores.add(new ColaboradorProducao(
                    1003, "Carla Dias", 1800.00, 200, 2.50
            ));

            // Informa opção 1 (folha individual) e matrícula 1003
            String dados = "1\n1003\n";

            System.setIn(new ByteArrayInputStream(dados.getBytes()));
            System.setOut(new PrintStream(saida));

            // Gera a folha de pagamento
            gerarFolhaPagamento(colaboradores);

            String resultado = saida.toString();

            // Verifica os dados da Carla
            assertTrue(resultado.contains("Matricula: 1003"));
            assertTrue(resultado.contains("Nome: Carla Dias"));
            assertTrue(resultado.contains("Salario base: R$ 1800.0"));
            assertTrue(resultado.contains("Quantidade de pecas: 200"));
            assertTrue(resultado.contains("Valor por peca: R$ 2.5"));
            assertTrue(resultado.contains("Adicional por producao: R$ 500.0"));
            assertTrue(resultado.contains("Salario total: R$ 2300.0"));

            // Verifica se os outros colaboradores não aparecem
            assertFalse(resultado.contains("Ana Souza"));
            assertFalse(resultado.contains("Bruno Lima"));

        } finally {
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);

            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador WHERE nome = 'Ana Souza' AND matricula = 1001;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador_comissionado WHERE nome = 'Bruno Lima' AND matricula = 1002;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador_producao WHERE nome = 'Carla Dias' AND matricula = 1003;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    @Test
    void deveExibirResumoDaFolhaDePagamentoDosTresColaboradores() {

        // Salva as configurações originais
        PrintStream saidaOriginal = System.out;

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {
            List<colaborador> colaboradores = new ArrayList<>();

            // Cadastra os três colaboradores do DS-01
            colaboradores.add(new ColaboradorPadrao(
                    1001, "Ana Souza", 3000.00
            ));

            colaboradores.add(new ColaboradorComissionado(
                    1002, "Bruno Lima", 2000.00, 10000.00, 5.00
            ));

            colaboradores.add(new ColaboradorProducao(
                    1003, "Carla Dias", 1800.00, 200, 2.50
            ));

            // Captura a saída do console
            System.setOut(new PrintStream(saida));

            // Exibe o resumo da folha de pagamento
            exibirResumoFolhaPagamento(colaboradores);

            String resultado = saida.toString();

            // Verifica a quantidade de colaboradores
            assertEquals(3, colaboradores.size());

            // Verifica o título
            assertTrue(resultado.contains("========== RESUMO DA FOLHA DE PAGAMENTO =========="));

            // Verifica o total por categoria
            assertTrue(resultado.contains("Total de colaboradores padrão: R$ 3000.0"));
            assertTrue(resultado.contains("Total de colaboradores comissionados: R$ 2500.0"));
            assertTrue(resultado.contains("Total de colaboradores por produção: R$ 2300.0"));

            // Verifica o total geral
            assertTrue(resultado.contains("Total geral de salários: R$ 7800.0"));

        } finally {
            System.setOut(saidaOriginal);
        }
    }
    @Test
    void deveCadastrarDS01EManterDadosAposReiniciarPrograma() {

        InputStream entradaOriginal = System.in;

        try {
            List<colaborador> colaboradores = new ArrayList<>();

            // Cadastra Ana - Colaborador Padrão
            String dadosAna = "1001\nAna Souza\n3000\n";
            System.setIn(new ByteArrayInputStream(dadosAna.getBytes()));
            CadastraColaborador(colaboradores, 1);

            // Cadastra Bruno - Colaborador Comissionado
            String dadosBruno = "1002\nBruno Lima\n2000\n10000\n5\n";
            System.setIn(new ByteArrayInputStream(dadosBruno.getBytes()));
            CadastraColaborador(colaboradores, 2);

            // Cadastra Carla - Colaborador por Produção
            String dadosCarla = "1003\nCarla Dias\n1800\n200\n2,50\n";
            System.setIn(new ByteArrayInputStream(dadosCarla.getBytes()));
            CadastraColaborador(colaboradores, 3);

            // Verifica se os três colaboradores foram cadastrados
            assertEquals(3, colaboradores.size());

            // Simula o encerramento do programa, perdendo os dados da memória
            colaboradores.clear();

            assertTrue(colaboradores.isEmpty());

            // Simula a abertura do programa novamente
            List<colaborador> novaLista = new ArrayList<>();

            carregarColaboradores(novaLista);

            // Verifica se os dados foram recuperados do banco
            assertEquals(3, novaLista.size());

            // Continua com as verificações dos dados recuperados...

        } finally {
            System.setIn(entradaOriginal);

            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador WHERE nome = 'Ana Souza' AND matricula = 1001;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador_comissionado WHERE nome = 'Bruno Lima' AND matricula = 1002;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            try {
                Connection connection = DataBaseConnection.getInstace().connection();

                PreparedStatement deleteColaborador = connection.prepareStatement("DELETE FROM public.colaborador_producao WHERE nome = 'Carla Dias' AND matricula = 1003;"
                );

                deleteColaborador.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}

