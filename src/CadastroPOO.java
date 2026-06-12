import model.PessoaFisica;
import model.PessoaFisicaRepo;
import model.PessoaJuridica;
import model.PessoaJuridicaRepo;
import java.util.Scanner;

public class CadastroPOO {

    public static void main(String[] args) {

        // ============================================================
        // PROCEDIMENTO 1 - Teste dos repositórios com persistência
        // ============================================================

        // --- Pessoas Físicas ---
        PessoaFisicaRepo repo1 = new PessoaFisicaRepo();
        repo1.inserir(new PessoaFisica(1, "Ana", "11111111111", 25));
        repo1.inserir(new PessoaFisica(2, "Carlos", "22222222222", 52));

        try {
            repo1.persistir("pessoas.fisica.bin");
        } catch (Exception e) {
            System.out.println("Erro ao persistir pessoas fisicas: " + e.getMessage());
        }

        PessoaFisicaRepo repo2 = new PessoaFisicaRepo();
        try {
            repo2.recuperar("pessoas.fisica.bin");
        } catch (Exception e) {
            System.out.println("Erro ao recuperar pessoas fisicas: " + e.getMessage());
        }

        for (PessoaFisica pf : repo2.obterTodos()) {
            pf.exibir();
        }

        // --- Pessoas Jurídicas ---
        PessoaJuridicaRepo repo3 = new PessoaJuridicaRepo();
        repo3.inserir(new PessoaJuridica(3, "XPTO Sales", "33333333333333"));
        repo3.inserir(new PessoaJuridica(4, "XPTO Solutions", "44444444444444"));

        try {
            repo3.persistir("pessoas.juridica.bin");
        } catch (Exception e) {
            System.out.println("Erro ao persistir pessoas juridicas: " + e.getMessage());
        }

        PessoaJuridicaRepo repo4 = new PessoaJuridicaRepo();
        try {
            repo4.recuperar("pessoas.juridica.bin");
        } catch (Exception e) {
            System.out.println("Erro ao recuperar pessoas juridicas: " + e.getMessage());
        }

        for (PessoaJuridica pj : repo4.obterTodos()) {
            pj.exibir();
        }

        // ============================================================
        // PROCEDIMENTO 2 - Cadastro em Modo Texto (Menu Interativo)
        // ============================================================

        PessoaFisicaRepo repoFisica = new PessoaFisicaRepo();
        PessoaJuridicaRepo repoJuridica = new PessoaJuridicaRepo();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("==================================");
            System.out.println("1 - Incluir Pessoa");
            System.out.println("2 - Alterar Pessoa");
            System.out.println("3 - Excluir Pessoa");
            System.out.println("4 - Buscar pelo Id");
            System.out.println("5 - Exibir Todos");
            System.out.println("6 - Persistir Dados");
            System.out.println("7 - Recuperar Dados");
            System.out.println("0 - Finalizar Programa");
            System.out.println("==================================");
            opcao = Integer.parseInt(sc.nextLine().trim());

            switch (opcao) {

                case 1: // Incluir
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipoInc = sc.nextLine().trim().toUpperCase();

                    System.out.print("Digite o id da pessoa: ");
                    int idInc = Integer.parseInt(sc.nextLine().trim());

                    System.out.println("Insira os dados...");
                    System.out.print("Nome: ");
                    String nomeInc = sc.nextLine();

                    if (tipoInc.equals("F")) {
                        System.out.print("CPF: ");
                        String cpf = sc.nextLine();
                        System.out.print("Idade: ");
                        int idade = Integer.parseInt(sc.nextLine().trim());
                        repoFisica.inserir(new PessoaFisica(idInc, nomeInc, cpf, idade));
                        System.out.println("Pessoa Fisica incluida com sucesso.");
                    } else if (tipoInc.equals("J")) {
                        System.out.print("CNPJ: ");
                        String cnpj = sc.nextLine();
                        repoJuridica.inserir(new PessoaJuridica(idInc, nomeInc, cnpj));
                        System.out.println("Pessoa Juridica incluida com sucesso.");
                    } else {
                        System.out.println("Tipo invalido.");
                    }
                    break;

                case 2: // Alterar
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipoAlt = sc.nextLine().trim().toUpperCase();

                    System.out.print("Digite o id da pessoa: ");
                    int idAlt = Integer.parseInt(sc.nextLine().trim());

                    if (tipoAlt.equals("F")) {
                        PessoaFisica pfAtual = repoFisica.obter(idAlt);
                        if (pfAtual == null) {
                            System.out.println("Pessoa Fisica nao encontrada.");
                            break;
                        }
                        System.out.println("Dados atuais:");
                        pfAtual.exibir();
                        System.out.println("Novos dados...");
                        System.out.print("Nome: ");
                        String nomeAlt = sc.nextLine();
                        System.out.print("CPF: ");
                        String cpfAlt = sc.nextLine();
                        System.out.print("Idade: ");
                        int idadeAlt = Integer.parseInt(sc.nextLine().trim());
                        repoFisica.alterar(new PessoaFisica(idAlt, nomeAlt, cpfAlt, idadeAlt));
                        System.out.println("Pessoa Fisica alterada com sucesso.");
                    } else if (tipoAlt.equals("J")) {
                        PessoaJuridica pjAtual = repoJuridica.obter(idAlt);
                        if (pjAtual == null) {
                            System.out.println("Pessoa Juridica nao encontrada.");
                            break;
                        }
                        System.out.println("Dados atuais:");
                        pjAtual.exibir();
                        System.out.println("Novos dados...");
                        System.out.print("Nome: ");
                        String nomeAltJ = sc.nextLine();
                        System.out.print("CNPJ: ");
                        String cnpjAlt = sc.nextLine();
                        repoJuridica.alterar(new PessoaJuridica(idAlt, nomeAltJ, cnpjAlt));
                        System.out.println("Pessoa Juridica alterada com sucesso.");
                    } else {
                        System.out.println("Tipo invalido.");
                    }
                    break;

                case 3: // Excluir
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipoExc = sc.nextLine().trim().toUpperCase();

                    System.out.print("Digite o id da pessoa: ");
                    int idExc = Integer.parseInt(sc.nextLine().trim());

                    if (tipoExc.equals("F")) {
                        repoFisica.excluir(idExc);
                        System.out.println("Pessoa Fisica excluida com sucesso.");
                    } else if (tipoExc.equals("J")) {
                        repoJuridica.excluir(idExc);
                        System.out.println("Pessoa Juridica excluida com sucesso.");
                    } else {
                        System.out.println("Tipo invalido.");
                    }
                    break;

                case 4: // Buscar pelo id
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipoBus = sc.nextLine().trim().toUpperCase();

                    System.out.print("Digite o id da pessoa: ");
                    int idBus = Integer.parseInt(sc.nextLine().trim());

                    if (tipoBus.equals("F")) {
                        PessoaFisica pf = repoFisica.obter(idBus);
                        if (pf != null) {
                            pf.exibir();
                        } else {
                            System.out.println("Pessoa Fisica nao encontrada.");
                        }
                    } else if (tipoBus.equals("J")) {
                        PessoaJuridica pj = repoJuridica.obter(idBus);
                        if (pj != null) {
                            pj.exibir();
                        } else {
                            System.out.println("Pessoa Juridica nao encontrada.");
                        }
                    } else {
                        System.out.println("Tipo invalido.");
                    }
                    break;

                case 5: // Exibir todos
                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipoTodos = sc.nextLine().trim().toUpperCase();

                    if (tipoTodos.equals("F")) {
                        if (repoFisica.obterTodos().isEmpty()) {
                            System.out.println("Nenhuma Pessoa Fisica cadastrada.");
                        } else {
                            for (PessoaFisica pf : repoFisica.obterTodos()) {
                                pf.exibir();
                                System.out.println("---");
                            }
                        }
                    } else if (tipoTodos.equals("J")) {
                        if (repoJuridica.obterTodos().isEmpty()) {
                            System.out.println("Nenhuma Pessoa Juridica cadastrada.");
                        } else {
                            for (PessoaJuridica pj : repoJuridica.obterTodos()) {
                                pj.exibir();
                                System.out.println("---");
                            }
                        }
                    } else {
                        System.out.println("Tipo invalido.");
                    }
                    break;

                case 6: // Persistir
                    System.out.print("Digite o prefixo dos arquivos: ");
                    String prefixoSalvar = sc.nextLine().trim();
                    try {
                        repoFisica.persistir(prefixoSalvar + ".fisica.bin");
                    } catch (Exception e) {
                        System.out.println("Erro ao salvar pessoas fisicas: " + e.getMessage());
                    }
                    try {
                        repoJuridica.persistir(prefixoSalvar + ".juridica.bin");
                    } catch (Exception e) {
                        System.out.println("Erro ao salvar pessoas juridicas: " + e.getMessage());
                    }
                    break;

                case 7: // Recuperar
                    System.out.print("Digite o prefixo dos arquivos: ");
                    String prefixoRecuperar = sc.nextLine().trim();
                    try {
                        repoFisica.recuperar(prefixoRecuperar + ".fisica.bin");
                    } catch (Exception e) {
                        System.out.println("Erro ao recuperar pessoas fisicas: " + e.getMessage());
                    }
                    try {
                        repoJuridica.recuperar(prefixoRecuperar + ".juridica.bin");
                    } catch (Exception e) {
                        System.out.println("Erro ao recuperar pessoas juridicas: " + e.getMessage());
                    }
                    break;

                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }

        } while (opcao != 0);

        sc.close();
    }
}
