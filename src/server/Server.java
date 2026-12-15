package server;

import common.Message;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Server {
    private final int port;
    private final List<ConnectedClient> clients;

    public Server(int port) throws IOException {
        this.port = port;
        this.clients = new ArrayList<>();
        new Thread(new Connection(this)).start();
    }

    public int getPort() {
        return port;
    }

    public synchronized void addClient(ConnectedClient newClient) {
        clients.add(newClient);
        int id = newClient.getId();
        broadcastMessage(new Message("SERVEUR", "Le client " + id + " vient de se connecter"), id);
    }

    public synchronized void broadcastMessage(Message mess, int id) {
        for (ConnectedClient client : clients) {
            if (client.getId() != id) {
                try {
                    client.sendMessage(mess);
                } catch (IOException e) {
                    client.closeClient();
                }
            }
        }
    }

    public synchronized void disconnectedClient(ConnectedClient discClient) {
        discClient.closeClient();
        if (clients.remove(discClient)) {
            int id = discClient.getId();
            broadcastMessage(new Message("SERVEUR", "Le client " + id + " vient de se déconnecter"), id);
        }
    }
}
