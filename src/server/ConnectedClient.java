package server;

import common.Message;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ConnectedClient implements Runnable {
    private static int idCounter;
    private final int id;
    private final Server server;
    private final Socket socket;
    private final ObjectOutputStream out;
    private ObjectInputStream in;

    public ConnectedClient(Server server, Socket socket) throws IOException {
        this.server = server;
        this.socket = socket;
        this.id = idCounter++;
        out = new ObjectOutputStream(socket.getOutputStream());
        out.flush();
        System.out.println("Nouvelle connexion, id = " + id);
    }

    public int getId() {
        return id;
    }

    @Override
    public void run() {
        try {
            in = new ObjectInputStream(socket.getInputStream());
            Message mess;
            while ((mess = (Message) in.readObject()) != null) {
                mess.setSender(String.valueOf(id));
                server.broadcastMessage(mess, id);
            }
        } catch (EOFException e) {
            // Le client a fermé sa connexion.
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            System.err.println("Lecture du client " + id + " interrompue : " + e.getMessage());
        } finally {
            server.disconnectedClient(this);
        }
    }

    public void sendMessage(Message mess) throws IOException {
        out.writeObject(mess);
        out.flush();
    }

    public void closeClient() {
        try {
            socket.close();
        } catch (IOException e) {
            System.err.println("Fermeture du client " + id + " impossible : " + e.getMessage());
        }
    }
}
