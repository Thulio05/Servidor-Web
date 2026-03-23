package sd;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class MinhaConexao extends Thread {

    Socket conexao;

    public MinhaConexao(Socket c) {
        conexao = c;
    }

    public void run() {
        try {
            System.out.println("CHEGOU NOVA CONEXAO");

            DataInputStream is = new DataInputStream(conexao.getInputStream());
            DataOutputStream os = new DataOutputStream(conexao.getOutputStream());

            // Aqui é usado o RLP com o GET
            String linha = "";
            char c;

            while ((c = (char) is.read()) != '\n') {
                linha += c;
            }

            System.out.println("Requisição: " + linha);

            String[] partes = linha.split(" ");

            String metodo = partes[0];
            String caminho = partes[1];

            if (metodo.equals("GET")) {
                System.out.println("Método GET recebido"); //Confirma se é get
            }

            // Resposta junto do status 200 ou 404
            String corpo;
            String status;

            if (caminho.equals("/")) {
                status = "HTTP/1.1 200 OK\r\n";
                corpo = "<html><h1>O host funcionou</h1></html>";
            } else {
                status = "HTTP/1.1 404 Not Found\r\n";
                corpo = "<html><h1>ERRO 404 - Página não encontrada</h1></html>";
            }

            // Response header fields
            String resposta = status + "Content-Type: text/html\r\n" + "Connection: close\r\n" + "\r\n" + corpo;

            os.write(resposta.getBytes());
            os.flush();
            conexao.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("FIM DA CONEXÃO");
    }
}