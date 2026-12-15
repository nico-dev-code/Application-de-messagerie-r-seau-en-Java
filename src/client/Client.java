package client;

import common.Message;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class Client {
    private final String address;
    private final int port;
    private final Socket socket;
    private final ObjectOutputStream out;

    public Client(String address, int port) throws IOException {
        this.address = address;
        this.port = port;
        socket = new Socket(this.address, this.port);
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
        } catch (IOException e) {
            try {
                socket.close();
            } catch (IOException closeError) {
                e.addSuppressed(closeError);
            }
            throw e;
        }

        new Thread(new ClientSend(socket, out)).start();
        new Thread(new ClientReceive(this, socket)).start();
    }

    public synchronized void messageReceived(Message mess) {
        System.out.print("\r\033[2K");
        System.out.println(mess);
        afficherPrompt();
    }

    public void disconnectedServer() {
        try {
            socket.close();
        } catch (IOException e) {
            System.err.println("Fermeture du socket impossible : " + e.getMessage());
        }
        System.exit(0);
    }


    public static synchronized void afficherPrompt() {
    System.out.print("Votre message >> ");
    System.out.flush();
    }

    
}
