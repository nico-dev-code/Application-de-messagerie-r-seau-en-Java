package client;

import java.io.IOException;

/**
 * Lance un client de messagerie.
 * @author Rémi Watrigant
 */
public class MainClient {
    public static void main(String[] args) {
        if (args.length != 2) {
            printUsage();
            return;
        }
        try {
            String address = args[0];
            int port = Integer.parseInt(args[1]);
            new Client(address, port);
        } catch (IllegalArgumentException e) {
            printUsage();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

      private static void printUsage() {
          System.err.println("java client.MainClient <adresse> <port>");
      }
}
