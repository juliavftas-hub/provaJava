public class Combate {
    
    Robo adversario;

    public Combate(Robo adversario) {
        this.adversario = adversario;
    }

    public static boolean realizarAtaque(Robo atacante, Robo defende, int rodada) {
        int dano = atacante.calcularAtaque() - defende.getDefesa();
        if (dano < 5) {
            dano = 5;
        }
        if (rodada % 2 == 0) {
            dano += 5;
        }

        dano = defende.reduzirDano(dano);
        
        defende.receberDano(dano);

        if (defende.getEnergia() == 0) {
            return false;
        }

        return true;
    }

    public static void realizarCombate(Robo primeiro, Robo segundo) {
        for(int i = 0; i < 5; i++) {
            System.out.println("Rodada " + (i + 1));

            if (!realizarAtaque(segundo, primeiro, i)) {
                break;
            }

            if (!realizarAtaque(primeiro, segundo, i)) {
                break;
            }

            System.out.println(primeiro.imprimirRobo());
            System.out.println(segundo.imprimirRobo());
        }

        if (primeiro.getEnergia() == segundo.getEnergia()) {
            primeiro.regitrarEmpate();
            segundo.regitrarEmpate();
        } else if (primeiro.getEnergia() > segundo.getEnergia()) {
            primeiro.regitrarVitoria();
            segundo.regitrarDerrota();
        } else {
            segundo.regitrarVitoria();
            primeiro.regitrarDerrota();
        }
    }
    public static void imprimirResultado(Robo primeiro, Robo segundo){

        if(primeiro.getEnergia() == segundo.getEnergia()){
            System.out.println("Empate");
        }else if(primeiro.getEnergia() > segundo.getEnergia()){
            System.out.println(primeiro.getNome() + " venceu!");
        }else{
            System.out.println(segundo.getNome() + " venceu!");
        }
    }
}
