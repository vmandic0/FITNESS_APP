/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import konfiguracija.Konfiguracija;
import niti.ObradaKlijenta;

/**
 *
 * @author vuk
 */
public class Server extends Thread {
    int PORT;
    private ServerSocket ss;
    private boolean kraj = false;
    List<ObradaKlijenta> klijenti = new ArrayList<>();

    @Override
    public void run() {
        try {
            try {
                PORT = Integer.parseInt(Konfiguracija.getInstanca().getProperty("port"));
            } catch (Exception e) {
                PORT = 9000;
                System.out.println("Greska pri citanju porta, postavljen default: 9000");
            }
            ss = new ServerSocket(PORT);
            System.out.println("Cekam klijenta na protu: " + PORT);
            while(!kraj){
                Socket s =ss.accept();
                System.out.println("Klijent povezan");
                ObradaKlijenta klijent = new ObradaKlijenta(s);
                klijenti.add(klijent);
                klijent.start();
            }
        } catch (IOException ex) {
            if (!kraj) {
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, "Neocekivana greska na serveru", ex);
        } else {
            System.out.println("Serverski soket je zatvoren (Server nit se gasi).");
        }
        }
        
    }
    
    public void zaustaviServer() {
        kraj = true;
        try {
            if (klijenti != null) {
                for (ObradaKlijenta klijent : klijenti) {
                    klijent.zaustaviNit();
                }
                klijenti.clear();
            }
            if (ss != null && !ss.isClosed()) {
                ss.close();
            }
            System.out.println("Server je ugasen");
        } catch (IOException e) {
            System.out.println("Greska pri gasenju: " + e.getMessage());
        }
 }
}
