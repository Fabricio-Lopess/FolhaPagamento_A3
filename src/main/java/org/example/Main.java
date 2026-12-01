package org.example;
import org.example.connection.DataBaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    static void main(String[] args) {

        // Cria uma lista para armazenar todos os colaboradores
        java.util.List<Colaborador> colaboradores = new java.util.ArrayList<>();

        carregarColaboradores(colaboradores);

        int opcao = menu();

        while (opcao != 0)
        {
            switch (opcao)
            {
                case 1 -> CadastraColaborador(colaboradores, 1);
                case 2 -> CadastraColaborador(colaboradores, 2);
                case 3 -> CadastraColaborador(colaboradores, 3);
                case 4 -> gerarFolhaPagamento(colaboradores);
                case 5 -> exibirResumoFolhaPagamento(colaboradores);
                case 6 -> listarColaboradores(colaboradores);
                case 7 -> editarColaborador(colaboradores);
                case 0 -> System.out.println("Saindo do programa...");
                default -> System.out.println("Opcao invalida.");
            }
            opcao = menu(); // Solicita a próxima opção
        }
    }
    public static void carregarColaboradores(List<Colaborador> colaboradores) {

        // Carrega colaboradores padrão
        try {
            Connection connection = DataBaseConnection.getInstace().connection();

            PreparedStatement selectColaborador =
                    connection.prepareStatement("SELECT * FROM colaborador");

            ResultSet resultSet = selectColaborador.executeQuery();

            while (resultSet.next()) {
                int matricula = resultSet.getInt("matricula");
                double salarioBase = resultSet.getDouble("salarioBase");
                String nome = resultSet.getString("nome");

                colaboradores.add(
                        new Colaborador(matricula, nome, salarioBase)
                );
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        // Carrega colaboradores comissionados
        try {
            Connection connection = DataBaseConnection.getInstace().connection();

            PreparedStatement selectColaboradorComissionado =
                    connection.prepareStatement("SELECT * FROM colaborador_comissionado");

            ResultSet resultSet = selectColaboradorComissionado.executeQuery();

            while (resultSet.next()) {
                int matricula = resultSet.getInt("matricula");
                double salarioBase = resultSet.getDouble("salarioBase");
                String nome = resultSet.getString("nome");
                double percentualComissao = resultSet.getDouble("percentual_comissao");
                double valorVendas = resultSet.getDouble("valor_vendas");

                colaboradores.add(
                        new ColaboradorComissionado(
                                matricula, nome, salarioBase,
                                valorVendas, percentualComissao
                        )
                );
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        // Carrega colaboradores de produção
        try {
            Connection connection = DataBaseConnection.getInstace().connection();

            PreparedStatement selectColaboradorProducao =
                    connection.prepareStatement("SELECT * FROM colaborador_producao");

            ResultSet resultSet = selectColaboradorProducao.executeQuery();

            while (resultSet.next()) {
                int matricula = resultSet.getInt("matricula");
                double salarioBase = resultSet.getDouble("salarioBase");
                String nome = resultSet.getString("nome");
                double valorPorPeca = resultSet.getDouble("valor_por_peca");
                int quantidadePecas = resultSet.getInt("quantidade_pecas");

                colaboradores.add(
                        new ColaboradorProducao(
                                matricula, nome, salarioBase,
                                quantidadePecas, valorPorPeca
                        )
                );
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static int menu() {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        while (true) {
            System.out.println("Menu:");
            System.out.println("1 - Cadastrar Colaborador Padrao");
            System.out.println("2 - Cadastrar Colaborador Comissionado");
            System.out.println("3 - Cadastrar Colaborador Producao");
            System.out.println("4 - Gerar folha de pagamento");
            System.out.println("5 - Exibir resumo da folha de pagamento");
            System.out.println("6 - Lista cadastro");
            System.out.println("7 - Editar cadastro de colaborador");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
            } else {
                System.out.println("Entrada inválida! Digite uma opção numérica.");
                scanner.next();
                continue;
            }

            if (opcao >= 0 && opcao <= 7) {
                break;
            } else {
                System.out.println("Opcao invalida. Tente novamente.");
            }
        }

        return opcao;
    }

    public static void CadastraColaborador(List<Colaborador> colaboradores, int opcao) {
        Scanner scanner = new Scanner(System.in);
        int matricula;
        String nome;
        double salarioBase;

            try {
                System.out.println("Cadastro de Colaborador:");

                System.out.print("Digite a matrícula do colaborador (0 para voltar): ");
                matricula = scanner.nextInt();

                // Verifica se o usuário deseja sair
                if (matricula == 0) {
                    System.out.println("Cadastro cancelado!");
                    return;
                } else {

                    if (matricula < 0) {
                        System.out.println("Matrícula inválida!");
                        return;
                    }
                    // Verifica se a matrícula já existe
                    for (Colaborador colaborador : colaboradores) {
                        if (colaborador.getMatricula() == matricula) {
                            System.out.println("Matrícula já cadastrada! Digite outra.");
                            return;
                        }
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida, digite apenas números inteiros!");
                return;
            }


        // Consome a quebra de linha deixada pelo nextInt()
        scanner.nextLine();

        while (true) {
            System.out.print("Digite o nome do colaborador: ");

            nome = scanner.nextLine();

            if (!nome.trim().isEmpty()) {
                break;
            } else {
                System.out.println(
                        "Nome invalido. Por favor, digite um nome nao vazio."
                );
            }
        }
        while (true) {
            System.out.print("Digite o salario base do colaborador: ");

            if (!scanner.hasNext()) {
                return;
            }

            if (scanner.hasNextDouble()) {
                salarioBase = scanner.nextDouble();

                if (salarioBase >= 0) {
                    break;
                } else {
                    System.out.println(
                            "Entrada invalida. Digite um salario nao negativo."
                    );
                }

            } else {
                System.out.println(
                        "Entrada invalida. Digite um numero valido para o salario base."
                );

                scanner.next();
            }
        }

        switch (opcao) {

            case 1 -> {
                try {
                    Connection connection = DataBaseConnection.getInstace().connection();

                    PreparedStatement insertColaborador = connection.prepareStatement("INSERT INTO public.colaborador (matricula, salarioBase, nome) VALUES (?, ?, ?)"
                    );

                    insertColaborador.setInt(1, matricula);
                    insertColaborador.setDouble(2, salarioBase);
                    insertColaborador.setString(3, nome);

                    insertColaborador.executeUpdate();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                colaboradores.add(new ColaboradorPadrao(matricula, nome, salarioBase));

                System.out.println("Colaborador adicionado!");
            }
            case 2 -> {
                double valorVendas;
                double percentualComissao;

                while(true) {
                    System.out.print("Digite o valor das vendas do colaborador: ");
                    if (scanner.hasNextDouble()) {
                        valorVendas = scanner.nextDouble();
                        if (valorVendas >= 0) {
                            break; // Sai do loop se a entrada for um numero válido
                        } else {
                            System.out.println("Entrada invalida. Por favor, digite um numero nao negativo para o valor das vendas.");
                        }
                    } else {
                        System.out.println("Entrada invalida. Por favor, digite um numero valido para o valor das vendas.");
                        scanner.next(); // Limpa a entrada invalida
                    }
                }
                while(true) {
                    System.out.print("Digite o percentual de comissao do colaborador: ");
                    if (scanner.hasNextDouble()) {
                        percentualComissao = scanner.nextDouble();
                        if (percentualComissao >= 0) {
                            break; // Sai do loop se a entrada for um numero válido
                        } else {
                            System.out.println("Entrada invalida. Por favor, digite um numero nao negativo para o percentual de comissão.");
                        }
                    } else {
                        System.out.println("Entrada invalida. Por favor, digite um numero valido para o percentual de comissão.");
                        scanner.next(); // Limpa a entrada invalida
                    }
                }
                try {
                    Connection connection = DataBaseConnection.getInstace().connection();

                    PreparedStatement insertColaboradorComissionado = connection.prepareStatement("INSERT INTO public.colaborador_comissionado " +
                            "(percentual_comissao, matricula, salarioBase, nome, valor_vendas) VALUES (?, ?, ?, ?, ?)");

                    insertColaboradorComissionado.setDouble(1, percentualComissao);
                    insertColaboradorComissionado.setInt(2, matricula);
                    insertColaboradorComissionado.setDouble(3, salarioBase);
                    insertColaboradorComissionado.setString(4, nome );
                    insertColaboradorComissionado.setDouble(5, valorVendas);

                    insertColaboradorComissionado.executeUpdate();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                colaboradores.add(new ColaboradorComissionado(matricula, nome, salarioBase, valorVendas, percentualComissao));
            }
            case 3 -> {
                int quantidadePecas;
                double valorPorPeca;

                while (true) {
                    System.out.print("Digite o numero de pecas produzidas pelo colaborador: ");
                    if (scanner.hasNextInt()) {
                        quantidadePecas = scanner.nextInt();
                        if (quantidadePecas >= 0) {
                            break; // Sai do loop se a entrada for um numero válido
                        } else {
                            System.out.println("Entrada invalida. Por favor, digite um numero inteiro nao negativo para a quantidade de pecas produzidas.");
                        }
                    } else {
                        System.out.println("Entrada invalida. Por favor, digite um numero inteiro valido para a quantidade de pecas produzidas.");
                        scanner.next(); // Limpa a entrada invalida
                    }
                }
                while (true) {
                    System.out.print("Digite o valor por peca produzida: ");
                    if (scanner.hasNextDouble()) {
                        valorPorPeca = scanner.nextDouble();
                        if (valorPorPeca >= 0) {
                            break; // Sai do loop se a entrada for um numero válido
                        } else {
                            System.out.println("Entrada invalida. Por favor, digite um numero nao negativo para o valor por peca.");
                        }
                    } else {
                        System.out.println("Entrada invalida. Por favor, digite um numero valido para o valor por peca.");
                        scanner.next(); // Limpa a entrada invalida
                    }
                }
                try {
                    Connection connection = DataBaseConnection.getInstace().connection();

                    PreparedStatement insertColaboradorProducao = connection.prepareStatement("INSERT INTO public.colaborador_producao " +
                            "(valor_por_peca, matricula, salarioBase, nome, quantidade_pecas) VALUES (?, ?, ?, ?, ?)");

                    insertColaboradorProducao.setDouble(1, valorPorPeca);
                    insertColaboradorProducao.setInt(2, matricula);
                    insertColaboradorProducao.setDouble(3, salarioBase);
                    insertColaboradorProducao.setString(4, nome );
                    insertColaboradorProducao.setDouble(5, quantidadePecas);

                    insertColaboradorProducao.executeUpdate();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                colaboradores.add(new ColaboradorProducao(matricula, nome, salarioBase, quantidadePecas, valorPorPeca));
            }
            default -> throw new AssertionError();
        }
    }

    public static void exibirResumoFolhaPagamento(List<Colaborador> colaboradores) {

        System.out.println("========== RESUMO DA FOLHA DE PAGAMENTO ==========");

        double totalPadrao = 0.0;
        double totalComissionado = 0.0;
        double totalProducao = 0.0;
        double totalSalarios = 0.0;

        for (Colaborador c : colaboradores) {

            if (c instanceof ColaboradorPadrao) {
                totalPadrao += c.calcularSalarioFinal();

            } else if (c instanceof ColaboradorComissionado) {
                totalComissionado += c.calcularSalarioFinal();

            } else if (c instanceof ColaboradorProducao) {
                totalProducao += c.calcularSalarioFinal();
            }

            totalSalarios += c.calcularSalarioFinal();
        }

        System.out.println("---------------------------------------");
        System.out.println("Total de colaboradores padrão: R$ " + totalPadrao);
        System.out.println("Total de colaboradores comissionados: R$ " + totalComissionado);
        System.out.println("Total de colaboradores por produção: R$ " + totalProducao);
        System.out.println("---------------------------------------");
        System.out.println("Total geral de salários: R$ " + totalSalarios);
        System.out.println("=================================================");
    }

    public static void gerarFolhaPagamento(List<Colaborador> colaboradores) {

        Scanner scanner = new Scanner(System.in);
        int escolhaPagamento;
        int matricula;

        System.out.println("Geração de folha de pagamento");
        System.out.println("\n1 - Folha de pagamento individual\n2 - Folha de pagamento geral");
        escolhaPagamento = scanner.nextInt();

        switch (escolhaPagamento){
            case 1 -> {
                try {
                    System.out.print("Digite a matrícula do colaborador (0 para voltar): ");
                    matricula = scanner.nextInt();

                    // Verifica se o usuário deseja sair
                    if (matricula == 0) {
                        System.out.println("Folha cancelada!");
                        return;
                    } else {

                        if (matricula < 0) {
                            System.out.println("Matrícula inválida!");
                            return;
                        }
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Entrada inválida, digite apenas números inteiros!");
                    return;
                }

                Colaborador colaboradorEncontrado = null;

                // Procura o colaborador pela matrícula
                for (Colaborador c : colaboradores) {
                    if (c.getMatricula() == matricula) {
                        colaboradorEncontrado = c;
                        break;
                    }
                }

                // Verifica se o colaborador foi encontrado
                if (colaboradorEncontrado == null) {
                    System.out.println("Colaborador nao encontrado!");
                    return;
                }

                System.out.println("\n========== FOLHA DE PAGAMENTO ==========");
                System.out.println("Matricula: " + colaboradorEncontrado.getMatricula());
                System.out.println("Nome: " + colaboradorEncontrado.getNome());
                System.out.println("Tipo: " + colaboradorEncontrado.getClass().getSimpleName());
                System.out.println("Salario base: R$ " + colaboradorEncontrado.getSalarioBase());

                double adicional = 0.0;

                // Verifica o tipo de colaborador e calcula o adicional
                if (colaboradorEncontrado instanceof ColaboradorComissionado) {

                    ColaboradorComissionado c = (ColaboradorComissionado) colaboradorEncontrado;

                    adicional = c.getValorVendas() * (c.getPercentualComissao() / 100);

                    System.out.println("Valor das vendas: R$ " + c.getValorVendas());
                    System.out.println("Percentual de comissao: " + c.getPercentualComissao() + "%");
                    System.out.println("Comissao: R$ " + adicional);

                } else if (colaboradorEncontrado instanceof ColaboradorProducao) {

                    ColaboradorProducao c = (ColaboradorProducao) colaboradorEncontrado;

                    adicional = c.getQuantidadePecas() * c.getValorPorPeca();

                    System.out.println("Quantidade de pecas: " + c.getQuantidadePecas());
                    System.out.println("Valor por peca: R$ " + c.getValorPorPeca());
                    System.out.println("Adicional por producao: R$ " + adicional);

                } else {

                    System.out.println("Adicional: R$ 0,00");
                }

                System.out.println("---------------------------------------");
                System.out.println("Salario total: R$ " + colaboradorEncontrado.calcularSalarioFinal());
                System.out.println("=======================================");
            }
            case 2 -> {
                double totalSalarios = 0.0;

                for (Colaborador c : colaboradores) {
                    System.out.println("Matricula: " + c.getMatricula() + ", Nome: " + c.getNome() + ", Salario Final: R$ " + c.calcularSalarioFinal());
                    totalSalarios += c.calcularSalarioFinal();
                }
                System.out.println("------------------------");
                System.out.println("Total de salarios: R$ " + totalSalarios);
            }
        }
    }

    public static void listarColaboradores(List<Colaborador> colaboradores) {
        System.out.println("Lista de Colaboradores:");
        for (Colaborador c : colaboradores) {
            c.exibirDados();
            System.out.println("------------------------");
        }
    }
    public static void editarColaborador(List<Colaborador> colaboradores) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== EDITAR COLABORADOR =====");

        int matriculaBusca;

        // Solicita a matrícula do colaborador que será editado
        while (true) {
            System.out.print("Digite a matrícula do colaborador: ");

            if (scanner.hasNextInt()) {
                matriculaBusca = scanner.nextInt();
                scanner.nextLine();
                break;
            } else {
                System.out.println("Matrícula inválida! Digite um número.");
                scanner.nextLine();
            }
        }

        // Procura o colaborador pela matrícula
        Colaborador colaboradorEncontrado = null;

        for (Colaborador c : colaboradores) {
            if (c.getMatricula() == matriculaBusca) {
                colaboradorEncontrado = c;
                break;
            }
        }

        // Verifica se o colaborador foi encontrado
        if (colaboradorEncontrado == null) {
            System.out.println("Colaborador não encontrado!");
            return;
        }

        System.out.println("\nColaborador encontrado:");
        colaboradorEncontrado.exibirDados();

        int opcao;

        // Exibe o menu de edição
        while (true) {

            System.out.println("\n===== MENU DE EDIÇÃO =====");
            System.out.println("1 - Editar matrícula");
            System.out.println("2 - Editar nome");
            System.out.println("3 - Editar salário base");
            System.out.println("8 - Excluir colaborador");

            if (colaboradorEncontrado instanceof ColaboradorComissionado) {
                System.out.println("4 - Editar valor das vendas");
                System.out.println("5 - Editar percentual de comissão");
            }

            if (colaboradorEncontrado instanceof ColaboradorProducao) {
                System.out.println("6 - Editar valor por peça");
                System.out.println("7 - Editar quantidade de peças");
            }

            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Opção inválida! Digite um número.");
                scanner.nextLine();
                continue;
            }

            if (opcao == 0) {
                System.out.println("Edição encerrada!");
                return;
            }

            switch (opcao) {

                case 1 -> {
                    int novaMatricula;

                    while (true) {
                        System.out.print("Digite a nova matrícula: ");

                        if (!scanner.hasNextInt()) {
                            System.out.println("Matrícula inválida!");
                            scanner.nextLine();
                            continue;
                        }

                        novaMatricula = scanner.nextInt();
                        scanner.nextLine();

                        if (novaMatricula <= 0) {
                            System.out.println("A matrícula deve ser positiva!");
                            continue;
                        }

                        boolean existe = false;

                        for (Colaborador c : colaboradores) {
                            if (c.getMatricula() == novaMatricula
                                    && c != colaboradorEncontrado) {
                                existe = true;
                                break;
                            }
                        }

                        if (existe) {
                            System.out.println("Essa matrícula já está cadastrada!");
                        } else {
                            break;
                        }
                    }

                    colaboradorEncontrado.setMatricula(novaMatricula);
                    System.out.println("Matrícula atualizada!");

                    if (colaboradorEncontrado instanceof ColaboradorComissionado){
                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("UPDATE public.colaborador_comissionado SET matricula = ? WHERE matricula = ?;"
                            );

                            updateColaborador.setInt(1, novaMatricula);
                            updateColaborador.setInt(2, matriculaBusca);

                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    }else if (colaboradorEncontrado instanceof ColaboradorProducao){
                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("UPDATE public.colaborador_producao SET matricula = ? WHERE matricula = ?;"
                            );

                            updateColaborador.setInt(1, novaMatricula);
                            updateColaborador.setInt(2, matriculaBusca);

                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    } else{
                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("UPDATE public.colaborador SET matricula = ? WHERE matricula = ?;"
                            );

                            updateColaborador.setInt(1, novaMatricula);
                            updateColaborador.setInt(2, matriculaBusca);

                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    }
                }

                case 2 -> {
                    String novoNome;

                    while (true) {
                        System.out.print("Digite o novo nome: ");
                        novoNome = scanner.nextLine();

                        if (!novoNome.trim().isEmpty()) {
                            break;
                        }

                        System.out.println("Nome inválido! Digite um nome não vazio.");
                    }

                    if (colaboradorEncontrado instanceof ColaboradorComissionado){
                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("UPDATE public.colaborador_comissionado SET nome = ? WHERE matricula = ?;"
                            );

                            updateColaborador.setString(1, novoNome);
                            updateColaborador.setInt(2, matriculaBusca);

                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    } else if (colaboradorEncontrado instanceof ColaboradorProducao){
                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("UPDATE public.colaborador_producao SET nome = ? WHERE matricula = ?;"
                            );

                            updateColaborador.setString(1, novoNome);
                            updateColaborador.setInt(2, matriculaBusca);

                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    } else {
                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("UPDATE public.colaborador SET nome = ? WHERE matricula = ?;"
                            );

                            updateColaborador.setString(1, novoNome);
                            updateColaborador.setInt(2, matriculaBusca);

                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    }

                    colaboradorEncontrado.setNome(novoNome);
                    System.out.println("Nome atualizado!");
                }

                case 3 -> {
                    double novoSalario;

                    while (true) {
                        System.out.print("Digite o novo salário base: ");

                        if (scanner.hasNextDouble()) {
                            novoSalario = scanner.nextDouble();
                            scanner.nextLine();

                            if (novoSalario >= 0) {
                                break;
                            }

                            System.out.println("O salário não pode ser negativo!");
                        } else {
                            System.out.println("Digite um valor numérico válido!");
                            scanner.nextLine();
                        }
                    }

                    if (colaboradorEncontrado instanceof ColaboradorComissionado){
                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("UPDATE public.colaborador_comissionado SET salarioBase = ? WHERE matricula = ?;"
                            );

                            updateColaborador.setDouble(1, novoSalario);
                            updateColaborador.setInt(2, matriculaBusca);

                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    }else if (colaboradorEncontrado instanceof ColaboradorProducao){
                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("UPDATE public.colaborador_producao SET salarioBase = ? WHERE matricula = ?;"
                            );

                            updateColaborador.setDouble(1, novoSalario);
                            updateColaborador.setInt(2, matriculaBusca);

                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    } else {
                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("UPDATE public.colaborador SET salarioBase = ? WHERE matricula = ?;"
                            );

                            updateColaborador.setDouble(1, novoSalario);
                            updateColaborador.setInt(2, matriculaBusca);

                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    }

                    colaboradorEncontrado.setSalarioBase(novoSalario);
                    System.out.println("Salário base atualizado!");
                }

                case 4 -> {
                    if (colaboradorEncontrado instanceof ColaboradorComissionado c) {

                        double novasVendas;

                        while (true) {
                            System.out.print("Digite o novo valor das vendas: ");

                            if (scanner.hasNextDouble()) {
                                novasVendas = scanner.nextDouble();
                                scanner.nextLine();

                                if (novasVendas >= 0) {
                                    break;
                                }

                                System.out.println("As vendas não podem ser negativas!");
                            } else {
                                System.out.println("Digite um valor numérico válido!");
                                scanner.nextLine();
                            }
                        }

                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("UPDATE public.colaborador_comissionado SET valor_vendas = ? WHERE matricula = ?;"
                            );

                            updateColaborador.setDouble(1, novasVendas);
                            updateColaborador.setInt(2, matriculaBusca);

                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }

                        c.setValorVendas(novasVendas);
                        System.out.println("Valor das vendas atualizado!");

                    } else {
                        System.out.println("Opção indisponível para este colaborador!");
                    }
                }

                case 5 -> {
                    if (colaboradorEncontrado instanceof ColaboradorComissionado c) {

                        double novoPercentual;

                        while (true) {
                            System.out.print("Digite o novo percentual de comissão: ");

                            if (scanner.hasNextDouble()) {
                                novoPercentual = scanner.nextDouble();
                                scanner.nextLine();

                                if (novoPercentual >= 0) {
                                    break;
                                }

                                System.out.println("O percentual não pode ser negativo!");
                            } else {
                                System.out.println("Digite um valor numérico válido!");
                                scanner.nextLine();
                            }
                        }

                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("UPDATE public.colaborador_comissionado SET percentual_comissao = ?" +
                                    " WHERE matricula = ?;"
                            );

                            updateColaborador.setDouble(1, novoPercentual);
                            updateColaborador.setInt(2, matriculaBusca);

                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }

                        c.setPercentualComissao(novoPercentual);
                        System.out.println("Percentual de comissão atualizado!");

                    } else {
                        System.out.println("Opção indisponível para este colaborador!");
                    }
                }

                case 6 -> {
                    if (colaboradorEncontrado instanceof ColaboradorProducao p) {

                        double novoValorPorPeca;

                        while (true) {
                            System.out.print("Digite o novo valor por peça: ");

                            if (scanner.hasNextDouble()) {
                                novoValorPorPeca = scanner.nextDouble();
                                scanner.nextLine();

                                if (novoValorPorPeca >= 0) {
                                    break;
                                }

                                System.out.println("O valor por peça não pode ser negativo!");
                            } else {
                                System.out.println("Digite um valor numérico válido!");
                                scanner.nextLine();
                            }
                        }

                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("UPDATE public.colaborador_producao SET valor_por_peca = ?" +
                                    " WHERE matricula = ?;"
                            );

                            updateColaborador.setDouble(1, novoValorPorPeca);
                            updateColaborador.setInt(2, matriculaBusca);

                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }

                        p.setValorPorPeca(novoValorPorPeca);
                        System.out.println("Valor por peça atualizado!");

                    } else {
                        System.out.println("Opção indisponível para este colaborador!");
                    }
                }

                case 7 -> {
                    if (colaboradorEncontrado instanceof ColaboradorProducao p) {

                        int novaQuantidade;

                        while (true) {
                            System.out.print("Digite a nova quantidade de peças: ");

                            if (scanner.hasNextInt()) {
                                novaQuantidade = scanner.nextInt();
                                scanner.nextLine();

                                if (novaQuantidade >= 0) {
                                    break;
                                }

                                System.out.println("A quantidade não pode ser negativa!");
                            } else {
                                System.out.println("Digite uma quantidade válida!");
                                scanner.nextLine();
                            }
                        }

                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("UPDATE public.colaborador_producao SET quantidade_pecas = ?" +
                                    " WHERE matricula = ?;"
                            );

                            updateColaborador.setDouble(1, novaQuantidade);
                            updateColaborador.setInt(2, matriculaBusca);

                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }

                        p.setQuantidadePecas(novaQuantidade);
                        System.out.println("Quantidade de peças atualizada!");

                    } else {
                        System.out.println("Opção indisponível para este colaborador!");
                    }
                }
                case 8 -> {
                    colaboradores.remove(colaboradorEncontrado);

                    if (colaboradorEncontrado instanceof ColaboradorComissionado){
                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("DELETE FROM public.colaborador_comissionado WHERE matricula = ?"
                            );

                            updateColaborador.setInt(1, matriculaBusca);


                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    }else if (colaboradorEncontrado instanceof ColaboradorProducao){
                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("DELETE FROM public.colaborador_producao WHERE matricula = ?"
                            );

                            updateColaborador.setInt(1, matriculaBusca);


                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    } else {
                        try {
                            Connection connection = DataBaseConnection.getInstace().connection();

                            PreparedStatement updateColaborador = connection.prepareStatement("DELETE FROM public.colaborador WHERE matricula = ?"
                            );

                            updateColaborador.setInt(1, matriculaBusca);

                            updateColaborador.executeUpdate();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    }
                }

                default -> System.out.println("Opção inválida!");
            }
        }
    }
}