package server;

import java.io.IOException;

/**
 * Lance le serveur de messagerie.
 * @author Rémi Watrigant
 */
public class MainServer {
    public static void main(String[] args) {
        if (args.length != 1) {
            printUsage();
            return;
        }
        try {
            int port = Integer.parseInt(args[0]);
            new Server(port);
        } catch (IllegalArgumentException e) {
            printUsage();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

      private static void printUsage() {
          System.err.println("java server.MainServer <port>");
      }
}
