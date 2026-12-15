package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Connection implements Runnable {
    private final Server server;
    private final ServerSocket serverSocket;

    public Connection(Server server) throws IOException {
        this.server = server;
        this.serverSocket = new ServerSocket(server.getPort());
    }

    @Override
    public void run() {
        try (ServerSocket listener = serverSocket) {
            while (true) {
                Socket socket = listener.accept();
                try {
                    ConnectedClient newClient = new ConnectedClient(server, socket);
                    server.addClient(newClient);
                    new Thread(newClient).start();
                } catch (IOException e) {
                    System.err.println("Initialisation du client impossible : " + e.getMessage());
                    try {
                        socket.close();
                    } catch (IOException closeError) {
                        System.err.println("Fermeture du client impossible : " + closeError.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Arrêt de l'écoute : " + e.getMessage());
        }
    }
}
