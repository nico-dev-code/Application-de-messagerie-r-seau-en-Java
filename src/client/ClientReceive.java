package client;

import common.Message;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.Socket;

public class ClientReceive implements Runnable {
    private final Client client;
    private final Socket socket;
    private ObjectInputStream in;

    public ClientReceive(Client client, Socket socket) {
        this.client = client;
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            in = new ObjectInputStream(socket.getInputStream());
            Message mess;
            while ((mess = (Message) in.readObject()) != null) {
                client.messageReceived(mess);
            }
        } catch (EOFException e) {
            // Le serveur a fermé sa connexion.
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            if (!socket.isClosed()) {
                System.err.println("Réception interrompue : " + e.getMessage());
            }
        } finally {
            client.disconnectedServer();
        }
    }
}
