import java.util.ArrayList;

public abstract class Robo {
    private int codigo;
    private String tipo;
    private String nome;
    private  int ataque;
    private int defesa;
    private int energia;
    private int vitorias;
    private int derrotas;
    private int empates;
    private int pontos;

    public Robo(int codigo, String nome, int ataque, int defesa) throws Exception {
        if (codigo <= 0) {
            throw new Exception("Código deve ser positivo");
        }

        if (nome.trim().equals("")) {
            throw new Exception("Nome não pode ser vazio");
        }

        // o ataque deverá estar entre 10 e 30;
        if (ataque < 10 || ataque > 30) {
            throw new Exception("Ataque deve ser entre 10 e 30");
        }
        //  e a defesa, entre 0 e 20
        if (defesa < 0 || defesa > 20) {
            throw new Exception("Defesa deve ser entre 0 e 20");
        }

        this.codigo = codigo;
        this.nome = nome;
        this.ataque = ataque;
        this.defesa = defesa;
        this.energia = 100;
        this.vitorias = 0;
        this.derrotas = 0;
        this.empates = 0;
        this.pontos = 0;
    }

        public boolean estaDisponivel() {
        return this.energia > 30;
    }

    public String imprimirRobo() {
        
        return "Codigo: " + getCodigo() + " | Tipo: " + getTipo() + " | Nome: " + getNome() + " | Energia: " + getEnergia()
            + " | Ataque: " + getAtaque() + bonusAtaque() +" | Defesa: " + getDefesa() + bonusDefesa() + " | Pontos: " + getPontos()
            + " | Vitorias: " + getVitorias() + " | Derrotas: " + getDerrotas() 
            + " | Disponível: " + (this.estaDisponivel() ? "Sim" : "Em recuperação");
    }

    public int aproveitamento() {
        int totalCombates = this.vitorias + this.derrotas + this.empates;

        return totalCombates != 0
            ? (this.vitorias * 100) / totalCombates
            : 0;
    }

    public static ArrayList<Robo> ordenarRobos(ArrayList<Robo> ordenado) {

        int n = ordenado.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (ordenado.get(j).codigo > ordenado.get(j + 1).codigo) {
                    // nesta sequência: maior número de vitórias, maior energia restante e menor código
                    if (ordenado.get(j).vitorias == ordenado.get(j + 1).vitorias) {
                        if (ordenado.get(j).energia == ordenado.get(j + 1).energia) {
                            if (ordenado.get(j).codigo == ordenado.get(j + 1).codigo) {
                            }
                            if (ordenado.get(j).codigo < ordenado.get(j + 1).codigo) {
                                Robo temp = ordenado.get(j);
                                ordenado.set(j, ordenado.get(j + 1));
                                ordenado.set(j + 1, temp);
                            }
                        } else {
                            if (ordenado.get(j).energia < ordenado.get(j + 1).energia) {
                                Robo temp = ordenado.get(j);
                                ordenado.set(j, ordenado.get(j + 1));
                                ordenado.set(j + 1, temp);
                            }
                        }
                    } else {
                        if (ordenado.get(j).vitorias < ordenado.get(j + 1).vitorias) {
                            Robo temp = ordenado.get(j);
                            ordenado.set(j, ordenado.get(j + 1));
                            ordenado.set(j + 1, temp);
                        }
                    }
                } else if (ordenado.get(j).pontos < ordenado.get(j + 1).pontos) {
                    Robo temp = ordenado.get(j);
                    ordenado.set(j, ordenado.get(j + 1));
                    ordenado.set(j + 1, temp);
                }
            }
        }

        return ordenado;
    }

    public int calcularAtaque(){
        return this.ataque;
    }
    
    public int reduzirDano(int dano){
        return dano;
    }

    public int getCodigo(){
        return codigo;
    }

    public String getNome(){
        return nome;
    }

    public int getAtaque(){
        return ataque;
    }

    public int getDefesa(){
        return defesa;
    }

    public int getEnergia(){
        return energia;
    }

    public int getPontos(){
    return pontos;
    }

    public int getVitorias(){
        return vitorias;
    }

    public int getDerrotas(){
        return derrotas;
    }

    public String getTipo(){
    return this.tipo;
    }

    public int getEmpates(){
        return empates;
    }

    public void regitrarVitoria(){
    this.vitorias ++;
    this.pontos += 3;
    }
    
    public void regitrarDerrota(){
        this.derrotas ++;
    }

    public void regitrarEmpate(){
        this.empates ++;
        this.pontos ++;
    }

    public String bonusDefesa(){
    return "";
    }

    public String bonusAtaque(){
        return "";
    }

        public void recuperarEnergia(int quantidade) throws Exception{

        if(quantidade <=0 || quantidade % 10 != 0){
            throw new Exception("Energia deve ser positiva e multipla de 10");
        }

        int quantidadedePontos = quantidade / 10;

        if(quantidadedePontos > this.pontos){
            throw new Exception("Não há pontos suficientes paa a recuperação");
        }

        if (this.energia + quantidade > 100) {
            throw new Exception("Energia do robô não pode passar 100");
        }

        this.energia += quantidade;
        //Para descontar 1 ponto quando recuperar energia
        this.pontos -= quantidadedePontos;
    }

    

    //Aqui vai receber o dano para alterar a energia do robo
    public void receberDano(int dano){
       
        this.energia -=dano;

        if(this.energia < 0){
            this.energia = 0;
        }   
    }

    public void restaurarDados(int energia, int vitorias, int derrotas, int empates, int pontos){
        this.energia = energia;
        this.vitorias = vitorias;
        this.derrotas = derrotas;
        this.empates = empates;
        this.pontos = pontos;
    }

    
    public void registrarFolga(){
        this.pontos ++;
    }

    // Para remover robos
    public static void removerRobo(Robo robo) throws Exception{
        if(robo.vitorias > 0 || robo.derrotas > 0 || robo.empates > 0){
            throw new Exception(robo.nome + " Esse robo já participou de um combate");
        }
    }
    
    protected void definirTipo(String tipo){
        this.tipo = tipo;
    }
}

