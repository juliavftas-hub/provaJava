import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class RoboDAO {

    public static void cadastrar(Robo robo) throws Exception{
        PreparedStatement pstm = null;

        try{
            Connection conn = ConexaoBanco.getConnection();
            pstm = conn.prepareStatement("INSERT INTO robo (codigo, nome, id_tipo, ataque, defesa, energia, vitorias, derrotas, empates, pontos) VALUES (?,?,(SELECT id_tipo FROM tipo_robos WHERE nome = ?),?,?,?,?,?,?,?);");

            pstm.setInt(1, robo.getCodigo());
            pstm.setString(2, robo.getNome());
            pstm.setString(3, robo.getTipo());
            pstm.setInt(4, robo.getAtaque());
            pstm.setInt(5, robo.getDefesa());
            pstm.setInt(6, robo.getEnergia());
            pstm.setInt(7, robo.getVitorias());
            pstm.setInt(8, robo.getDerrotas());
            pstm.setInt(9, robo.getEmpates());
            pstm.setInt(10, robo.getPontos());
            
            pstm.execute();
           
            ConexaoBanco.closeConnect();

        }catch(Exception e){
            ConexaoBanco.closeConnect();
            throw e;
        }
    }

    public static ArrayList<Robo> getRobos() throws Exception{
        ArrayList<Robo> robos = new ArrayList<>();

        try{
            Connection conn = ConexaoBanco.getConnection();
            PreparedStatement pstm = conn.prepareStatement("SELECT r.*, t.nome AS tipo FROM robo AS r JOIN tipo_robos AS t ON r.id_tipo = t.id_tipo;");
            ResultSet roboscadastrados = pstm.executeQuery();

            while(roboscadastrados.next()){
                robos.add(roboBD(roboscadastrados));
            }

            roboscadastrados.close();
            pstm.close();
            ConexaoBanco.closeConnect();

        }catch(Exception e){
            ConexaoBanco.closeConnect();
            throw e;
        }

        return robos;
    }

    public static Robo getRobo(int codigo) throws Exception{
            ArrayList<Robo> robos = getRobos();

            for(Robo robo : robos){
                if(robo.getCodigo() == codigo){
                    return robo;
                }
            }

            throw new Exception("Robo não identificado");
    }

     public static void deletarRobo(int codigo) throws Exception{
        try{
            Connection conn = ConexaoBanco.getConnection();
            PreparedStatement pstm = conn.prepareStatement("DELETE FROM robo WHERE codigo = ?;");

            pstm.setInt(1, codigo);

            if(pstm.executeUpdate() != 1){
                throw new Exception("Operação não realizada");
            }

            pstm.close();
            ConexaoBanco.closeConnect();

        }catch(Exception e){
            ConexaoBanco.closeConnect();
            throw e;
        }
    }

    public static Robo alterarRobo(Robo robo) throws Exception{
        try{
            Connection conn = ConexaoBanco.getConnection();
            PreparedStatement pstm = conn.prepareStatement("UPDATE robo SET energia = ?, vitorias = ?, derrotas = ?, empates = ?, pontos = ? WHERE codigo = ?;");

            pstm.setInt(1, robo.getEnergia());
            pstm.setInt(2, robo.getVitorias());
            pstm.setInt(3, robo.getDerrotas());
            pstm.setInt(4, robo.getEmpates());
            pstm.setInt(5, robo.getPontos());
            pstm.setInt(6, robo.getCodigo());

            if(pstm.executeUpdate() != 1){
                throw new Exception("Operação não realizada");
            }

            pstm.close();
            ConexaoBanco.closeConnect();

        }catch(Exception e){
            ConexaoBanco.closeConnect();
            throw e;
        }

        return robo;
    }
    // atenção
    private static Robo roboBD(ResultSet rs) throws Exception{
        int codigo = rs.getInt("codigo");
        String nome = rs.getString("nome");
        String tipo = rs.getString("tipo");
        int ataque = rs.getInt("ataque");
        int defesa = rs.getInt("defesa");

        Robo robo;

        if(tipo.equals("Ofensivo")){
            robo = new RoboOfensivo(codigo, nome, ataque, defesa);
        }

        else if(tipo.equals("Defensivo")){
            robo = new RoboDefensivo(codigo, nome, ataque, defesa);
        }

        else if(tipo.equals("Equilibrado")){
            robo = new RoboEquilibrado(codigo, nome, ataque, defesa);
        }

        else{
            throw new Exception("Tipo de robo invalido");
        }

        robo.restaurarDados(
            rs.getInt("energia"),
            rs.getInt("vitorias"),
            rs.getInt("derrotas"),
            rs.getInt("empates"),
            rs.getInt("pontos")
        );

        return robo;
    }
    
    public static boolean codigoExiste(int codigo) throws Exception{
        try{
            Connection conn = ConexaoBanco.getConnection();
            PreparedStatement pstm = conn.prepareStatement("SELECT codigo FROM robo WHERE codigo = ?;");

            pstm.setInt(1, codigo);
            ResultSet rs = pstm.executeQuery();

            boolean existe = rs.next();

            rs.close();
            pstm.close();
            ConexaoBanco.closeConnect();

            return existe;

        }catch(Exception e){
            ConexaoBanco.closeConnect();
            throw e;
        }
    }

    public static void atualizarCombate(Robo primeiro, Robo segundo) throws Exception{
        Connection conn = null;

        try{
            conn = ConexaoBanco.getConnection();
            conn.setAutoCommit(false);

            PreparedStatement pstm = conn.prepareStatement("UPDATE robo SET energia = ?, vitorias = ?, derrotas = ?, empates = ?, pontos = ? WHERE codigo = ?;");

            pstm.setInt(1, primeiro.getEnergia());
            pstm.setInt(2, primeiro.getVitorias());
            pstm.setInt(3, primeiro.getDerrotas());
            pstm.setInt(4, primeiro.getEmpates());
            pstm.setInt(5, primeiro.getPontos());
            pstm.setInt(6, primeiro.getCodigo());

            if(pstm.executeUpdate() != 1){
                throw new Exception("Erro ao atualizar o primeiro robo");
            }

            pstm.setInt(1, segundo.getEnergia());
            pstm.setInt(2, segundo.getVitorias());
            pstm.setInt(3, segundo.getDerrotas());
            pstm.setInt(4, segundo.getEmpates());
            pstm.setInt(5, segundo.getPontos());
            pstm.setInt(6, segundo.getCodigo());

            if(pstm.executeUpdate() != 1){
                throw new Exception("Erro ao atualizar o segundo robo");
            }

            pstm.close();

            conn.commit();
            ConexaoBanco.closeConnect();

        }catch(Exception e){
            try{
                if(conn != null && !conn.isClosed()){
                    conn.rollback();
                }
            }catch(Exception erro){
                System.out.println("Erro ao desfazer");
            }

            ConexaoBanco.closeConnect();
            throw e;
        }
    }
    
}
