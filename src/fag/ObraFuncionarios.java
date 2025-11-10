package fag;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class ObraFuncionarios {
    Scanner scanner = new Scanner(System.in);
    List<Funcionario> funcionarios = new ArrayList<>();
    List<Construcao> construcoes = new ArrayList<>();

    //funcionario
    public void menuFuncionario() {
        System.out.println("Menu dos funcionários");
        System.out.println("1 - Cadastrar funcionário");
        System.out.println("2 - Consultar funcionário");
        System.out.println("3 - Atualizar funcionário");
        System.out.println("4 - Excluir funcionário");
        System.out.print("Escolha a opção: ");

        int opcao = scanner.nextInt();
        scanner.nextLine();

        switch (opcao) {
            case 1:
                cadastrarFuncionario();
                break;
            case 2:
                listarFuncionario();
                break;
            case 3:
                atualizarFuncionario();
                break;
            case 4:
                excluirFuncionario();
                break;
            default:
                System.out.println("Opção inválida");
                break;
        }
    }

    public void cadastrarFuncionario() {
        System.out.print("Entre com o nome do funcionário: ");
        String nome = scanner.nextLine();
        System.out.print("Entre com o cargo do funcionário: ");
        String cargo = scanner.nextLine();
        System.out.print("Entre com o salário do funcionário: ");
        double salario = scanner.nextDouble();
        scanner.nextLine();

        funcionarios.add(new Funcionario(nome, cargo, salario));
        System.out.println("Funcionário cadastrado!");
    }

    public void listarFuncionario() {
        System.out.println("\nLista de funcionários:");
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário encontrado.");
        } else {
            for (int i = 0; i < funcionarios.size(); i++) {
                System.out.println((i + 1) + " - " + funcionarios.get(i).mostrar());
            }
        }
    }

    public void atualizarFuncionario() {
        listarFuncionario();
        System.out.print("Número do funcionário para atualizar: ");
        int ind = scanner.nextInt() - 1;
        scanner.nextLine();

        if (ind >= 0 && ind < funcionarios.size()) {
            Funcionario f = funcionarios.get(ind);

            System.out.print("Novo nome: ");
            f.setNome(scanner.nextLine());

            System.out.print("Novo cargo: ");
            f.setCargo(scanner.nextLine());

            System.out.print("Novo salário: ");
            f.setSalario(scanner.nextDouble());
            scanner.nextLine();

            System.out.println("Funcionário atualizado!");
        } else {
            System.out.println("Funcionário não encontrado.");
        }
    }

    public void excluirFuncionario() {
        listarFuncionario();
        System.out.print("Número do funcionário para excluir: ");
        int ind = scanner.nextInt() - 1;
        scanner.nextLine();

        if (ind >= 0 && ind < funcionarios.size()) {
            funcionarios.remove(ind);
            System.out.println("Funcionário excluído!");
        } else {
            System.out.println("Funcionário não encontrado.");
        }
    }

    // classe funcionario
    class Funcionario {
        private String nome;
        private String cargo;
        private double salario;
        private List<Construcao> construcoes = new ArrayList<>();

        public Funcionario(String nome, String cargo, double salario) {
            this.nome = nome;
            this.cargo = cargo;
            this.salario = salario;
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public String getCargo() {
            return cargo;
        }

        public void setCargo(String cargo) {
            this.cargo = cargo;
        }

        public double getSalario() {
            return salario;
        }

        public void setSalario(double salario) {
            this.salario = salario;
        }

        public List<Construcao> getConstrucoes() {
            return construcoes;
        }

        public void adicionarObra(Construcao c) {
            if (!construcoes.contains(c)) {
                construcoes.add(c);
            }
        }

        public String mostrar() {
            return "Nome: " + nome + " | Cargo: " + cargo + " | Salário: " + salario + " reais";
        }
    }

    // menu obra
    public void menuObra() {
        System.out.println("\nMenu das Obras");
        System.out.println("1 - Cadastrar Obra");
        System.out.println("2 - Consultar Obra");
        System.out.println("3 - Atualizar Obra");
        System.out.println("4 - Excluir Obra");
        System.out.print("Escolha a opção: ");

        int opcao = scanner.nextInt();
        scanner.nextLine();

        switch (opcao) {
            case 1:
                cadastrarObra();
                break;
            case 2:
                listarObra();
                break;
            case 3:
                atualizarObra();
                break;
            case 4:
                excluirObra();
                break;
            default:
                System.out.println("Opção inválida");
                break;
        }
    }

    public void cadastrarObra() {
        System.out.print("Entre com o nome da Obra: ");
        String nome = scanner.nextLine();
        System.out.print("Entre com o endereço da Obra: ");
        String endereco = scanner.nextLine();
        System.out.print("Entre com a data de início da Obra: ");
        String data = scanner.nextLine();

        construcoes.add(new Construcao(nome, endereco, data));
        System.out.println("Obra cadastrada!");
    }

    public void listarObra() {
        System.out.println("\nLista de Obras:");
        if (construcoes.isEmpty()) {
            System.out.println("Nenhuma obra encontrada.");
        } else {
            for (int i = 0; i < construcoes.size(); i++) {
                System.out.println((i + 1) + " - " + construcoes.get(i).mostrar());
            }
        }
    }

    public void atualizarObra() {
        listarObra();
        System.out.print("Número da Obra para atualizar: ");
        int ind = scanner.nextInt() - 1;
        scanner.nextLine();

        if (ind >= 0 && ind < construcoes.size()) {
            Construcao c = construcoes.get(ind);

            System.out.print("Novo nome: ");
            c.setNome(scanner.nextLine());

            System.out.print("Novo endereço: ");
            c.setEndereco(scanner.nextLine());

            System.out.print("Nova data de início: ");
            c.setData(scanner.nextLine());

            System.out.println("Obra atualizada!");
        } else {
            System.out.println("Obra não encontrada.");
        }
    }

    public void excluirObra() {
        listarObra();
        System.out.print("Número da Obra para excluir: ");
        int ind = scanner.nextInt() - 1;
        scanner.nextLine();

        if (ind >= 0 && ind < construcoes.size()) {
            construcoes.remove(ind);
            System.out.println("Obra excluída!");
        } else {
            System.out.println("Obra não encontrada.");
        }
    }

    // classe construcao
    class Construcao {
        private String nome;
        private String endereco;
        private String data;
        private List<Funcionario> funcionarios = new ArrayList<>();

        public Construcao(String nome, String endereco, String data) {
            this.nome = nome;
            this.endereco = endereco;
            this.data = data;
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public String getEndereco() {
            return endereco;
        }

        public void setEndereco(String endereco) {
            this.endereco = endereco;
        }

        public String getData() {
            return data;
        }

        public void setData(String data) {
            this.data = data;
        }

        public List<Funcionario> getFuncionarios() {
            return funcionarios;
        }

        public void adicionarFuncionario(Funcionario f) {
            if (!funcionarios.contains(f)) {
                funcionarios.add(f);
            }
        }

        public String mostrar() {
            return "Nome: " + nome + " | Endereço: " + endereco + " | Data: " + data;
        }
    }

    // funcionarioeobra
    public void juntarFuncionarioObra() {
        listarFuncionario();
        System.out.print("Número do funcionário: ");
        int numfun = scanner.nextInt() - 1;
        scanner.nextLine();

        listarObra();
        System.out.print("Número da Obra: ");
        int numobra = scanner.nextInt() - 1;
        scanner.nextLine();

        if (numfun >= 0 && numfun < funcionarios.size() && numobra >= 0 && numobra < construcoes.size()) {
            Funcionario f = funcionarios.get(numfun);
            Construcao c = construcoes.get(numobra);

            f.adicionarObra(c);
            c.adicionarFuncionario(f);

            System.out.println("Funcionário e obra vinculados com sucesso!");
        } else {
            System.out.println("Funcionário ou Obra inválidos.");
        }
    }

    public void listarFuncionariosPorConstrucao() {
        listarObra();
        System.out.print("Número da Obra: ");
        int numobra = scanner.nextInt() - 1;
        scanner.nextLine();

        if (numobra >= 0 && numobra < construcoes.size()) {
            Construcao c = construcoes.get(numobra);
            System.out.println("Funcionários na obra " + c.getNome() + ":");
            for (Funcionario f : c.getFuncionarios()) {
                System.out.println(f.mostrar());
            }
        } else {
            System.out.println("Construção não encontrada.");
        }
    }

    public void listarConstrucoesPorFuncionario() {
        listarFuncionario();
        System.out.print("Número do Funcionário: ");
        int numfun = scanner.nextInt() - 1;
        scanner.nextLine();

        if (numfun >= 0 && numfun < funcionarios.size()) {
            Funcionario f = funcionarios.get(numfun);
            System.out.println("Obras do funcionário " + f.getNome() + ":");
            for (Construcao c : f.getConstrucoes()) {
                System.out.println(c.mostrar());
            }
        } else {
            System.out.println("Funcionário não encontrado.");
        }
    }
}
