import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static Robo buscarRobo(Scanner s) throws Exception{
        System.out.println("Digite o código do robo que deseja");
        int codigo = s.nextInt();

        return RoboDAO.getRobo(codigo);
    }
    public static void main(String[] args) {
        int opt = -1;
        Scanner s = new Scanner(System.in);


        do {
            System.out.println("Campeonato de Robos");
            System.out.println("1 - Cadastrar robô");
            System.out.println("2 - Listar Robôs");
            System.out.println("3 - Procurar Robô");
            System.out.println("4 - Realizar combate");
            System.out.println("5 - Recuperar energia");
            System.out.println("6 - Rodada geral");
            System.out.println("7 - Classificação");
            System.out.println("8 - Estatísticas");
            System.out.println("9 - Excluir participante");
            System.out.println("0 - Sair");
            try {
                opt = s.nextInt();
            } catch (Exception e) {
                opt = -1;
            }
            switch (opt) {
                case 0:
                    System.out.println("Até logo!");
                    break;
                case 1:
                    try {
                        System.out.println("Cadastro de Robo");
                        System.out.println("Digite o código do robô");
                        int codigo = s.nextInt();

                        System.out.println("Digite o nome");
                        String nome = s.next();

                        System.out.println("Digite o ataque");
                        int ataque = s.nextInt();

                        System.out.println("Digite a defesa");
                        int defesa = s.nextInt();

                        System.out.println("Escolha o tipo de Robô:");
                        System.out.println("1 - Ofensivo");
                        System.out.println("2 - Defensivo");
                        System.out.println("3 - Equilibrado");
                        int tipo = s.nextInt();

                        Robo robo;

                        if(tipo == 1){
                            robo = new RoboOfensivo(codigo, nome, ataque, defesa);
                        }

                        else if(tipo == 2){
                            robo = new RoboDefensivo(codigo, nome, ataque, defesa);
                        }

                        else if(tipo == 3){
                            robo = new RoboEquilibrado(codigo, nome, ataque, defesa);
                        }

                        else{
                            throw new Exception("Tipo de robo invalido");
                        }

                        RoboDAO.cadastrar(robo);

                        System.out.println("Robo cadastrado com sucesso!");

                    }catch(Exception e){
                        System.out.println("Erro ao cadastrar um robo: " + e.getMessage());
                    }
                    break;
                case 2:
                    try{
                        System.out.println("Lista de Robos: ");

                        for(Robo robo : RoboDAO.getRobos()){
                            System.out.println(robo.imprimirRobo());
                        }

                    }catch(Exception e){
                        System.out.println("Erro ao listar robos: " + e.getMessage());
                    }
                    break;
                case 3:
                    try{
                        Robo robo = buscarRobo(s);
                        System.out.println(robo.imprimirRobo());

                }catch(Exception e){
                        System.out.println("Erro ao buscar robo: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Combate!");

                    try{
                        Robo robo1 = buscarRobo(s);
                        Robo robo2 = buscarRobo(s);

                        if(robo1.getCodigo() == robo2.getCodigo()){
                            throw new Exception("Um robo não pode combater contra ele mesmo");
                        }

                        if(!robo1.estaDisponivel() || !robo2.estaDisponivel()){
                            throw new Exception("Um ou mais robos não estão disponíveis para a luta!");
                        }

                        Robo primeiro = null;
                        Robo segundo = null;

                        if(robo1.getPontos() == robo2.getPontos()){
                            if(robo1.getCodigo() > robo2.getCodigo()){
                                primeiro = robo2;
                                segundo = robo1;
                            }else{
                                primeiro = robo1;
                                segundo = robo2;
                            }
                        }else if(robo1.getPontos() > robo2.getPontos()){
                            primeiro = robo2;
                            segundo = robo1;
                        }else{
                            primeiro = robo1;
                            segundo = robo2;
                        }

                        Combate.realizarCombate(primeiro, segundo);

                        RoboDAO.atualizarCombate(primeiro, segundo);

                        Combate.imprimirResultado(primeiro, segundo);

                    }catch(Exception e){
                        System.out.println("Erro no combate: " + e.getMessage());
                    }
                    break;
                case 5:
                    try{
                        Robo robo = buscarRobo(s);

                        System.out.println("Digite a energia a recuperar");
                        int energia = s.nextInt();

                        robo.recuperarEnergia(energia);

                        RoboDAO.alterarRobo(robo);

                        System.out.println("Energia restaurada");
                           System.out.println(robo.imprimirRobo());

                    }catch(Exception e){
                        System.out.println("Erro ao recuperar energia: " + e.getMessage());
                    }
                    break;
                case 6:
                    System.out.println("Rodada geral");

                    try{
                        ArrayList<Robo> robosDisponiveis = new ArrayList<>();

                        for(Robo robo : RoboDAO.getRobos()){
                            if(robo.estaDisponivel()){
                                robosDisponiveis.add(robo);
                            }
                        }

                        ArrayList<Robo> robosOrdenados = Robo.ordenarRobos(robosDisponiveis);

                        boolean ehPar = robosOrdenados.size() % 2 == 0;
                        int quantidade = ehPar ? robosOrdenados.size() : robosOrdenados.size() - 1;

                        for(int j = 0; j < quantidade; j += 2){
                            Robo primeiro = robosOrdenados.get(j);
                            Robo segundo = robosOrdenados.get(j + 1);

                            Combate.realizarCombate(primeiro, segundo);

                            RoboDAO.atualizarCombate(primeiro, segundo);

                            Combate.imprimirResultado(primeiro, segundo);
                        }

                        if(!ehPar){
                            Robo robo = robosOrdenados.get(robosOrdenados.size() - 1);

                            robo.registrarFolga();
                            RoboDAO.alterarRobo(robo);

                            System.out.println(robo.getNome() + " recebeu um ponto por folga");
                        }

                    }catch(Exception e){
                        System.out.println("Rodada geral interrompida: " + e.getMessage());
                    }
                    break;
                case 7:
                    try{
                        System.out.println("Classificação");

                        for(Robo robo : Robo.ordenarRobos(RoboDAO.getRobos())){
                            System.out.println(robo.imprimirRobo());
                        }

                    }catch(Exception e){
                        System.out.println("Erro na classificação: " + e.getMessage());
                    }
                    break;
                case 8:
                    try{
                        System.out.println("Estatísticas");

                        ArrayList<Robo> robos = RoboDAO.getRobos();

                        System.out.println("Quantidade de Robos: " + robos.size());

                        int totalEnergia = 0;
                        int maiorAproveitamento = 0;
                        int emRecuperacao = 0;

                        for(Robo robo : robos){
                            totalEnergia += robo.getEnergia();

                            if(robo.aproveitamento() > maiorAproveitamento){
                                maiorAproveitamento = robo.aproveitamento();
                            }

                            if(!robo.estaDisponivel()){
                                emRecuperacao++;
                            }
                        }

                        if(!robos.isEmpty()){
                            System.out.println("Média de energia: " + ((double) totalEnergia / robos.size()));
                        }else{
                            System.out.println("Média de energia: 0");
                        }

                        System.out.println("Quantidade de Robos em recuperação: " + emRecuperacao);
                        System.out.println("Maior aproveitamento: " + maiorAproveitamento);

                        for(Robo robo : robos){
                            if(robo.aproveitamento() == maiorAproveitamento){
                                System.out.println(robo.imprimirRobo());
                            }
                        }

                    }catch(Exception e){
                        System.out.println("Erro nas estatísticas: " + e.getMessage());
                    }
                    break;
                case 9:
                    try{
                        Robo robo = buscarRobo(s);

                        Robo.removerRobo(robo);

                        RoboDAO.deletarRobo(robo.getCodigo());

                        System.out.println("Robo removido!");

                    }catch(Exception e){
                        System.out.println("Erro ao remover o robo: " + e.getMessage());
                    }
                    break;
            }
        } while (opt != 0);
        s.close();
    }
}

