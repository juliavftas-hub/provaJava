import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

// instruções para configurar a conexão e executar o sistema

/* 
1- Abrir o MYSQL Workbench e executar o script do projeto para criar e executar as tabelas do banco de dados COMBATES

2- rodar o script do banco de dados COMBATES no Workbench, para criar criar o banco de dados e suas tabelas para que o projeto
para que o projeto possa add os dados dentro do banco.

5. Executar a classe ConexaoBanco.java para testar a conexão

6. Após confirmar que a conexão foi realizada com sucesso,
   executar a classe Main.java para iniciar o sistema

*/




public class ConexaoBanco {
    private static Connection conn;
    public static Connection getConnection() throws Exception{
        try{
            if(conn == null || conn.isClosed()){

                Properties config = new Properties();

                FileInputStream arquivo = new FileInputStream("config.properties");

                config.load(arquivo);
                arquivo.close();

                conn = DriverManager.getConnection(
                    config.getProperty("url"),
                    config.getProperty("usuario"),
                    config.getProperty("senha")
                );
            }

            return conn;

        }catch(Exception e){
            throw new Exception("Conexão Falhou: " + e.getMessage());
        }
    }

    public static void closeConnect(){
        try{
            if(conn!=null){
                conn.close();
            }
        }catch(Exception e){
            System.out.println("[LOG] Encerrar conexão apresentou falhas.");
        }
    }

    public static void main (String[] args){
        try{
            getConnection();
            System.out.println("Conexão realizada com sucesso!");
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }finally{
            closeConnect();
        }
    }
}

