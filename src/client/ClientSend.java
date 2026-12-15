package client;

import common.Message;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ClientSend implements Runnable {
    private final Socket socket;
    private final ObjectOutputStream out;

    public ClientSend(Socket socket, ObjectOutputStream out) {
        this.socket = socket;
        this.out = out;
    }

    @Override
    public void run() {
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.print("Votre message >> ");
                System.out.flush();
                if (!sc.hasNextLine()) {
                    break;
                }
                String line = sc.nextLine();
                if ("bye".equalsIgnoreCase(line.trim())) {
                    break;
                }
                out.writeObject(new Message("client", line));
                out.flush();
            }
        } catch (IOException e) {
            System.err.println("Envoi interrompu : " + e.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                System.err.println("Fermeture du socket impossible : " + e.getMessage());
            }
        }
    }
}
