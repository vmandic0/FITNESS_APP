package komunikacija;

import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;

public class Posiljalac implements Serializable {
    private final Socket s;
    private ObjectOutputStream izlaz;

    public Posiljalac(Socket s) {
        this.s = s;
    }

    public void posalji(Object o) throws Exception {
        try {
            if (izlaz == null) {
                izlaz = new ObjectOutputStream(s.getOutputStream());
            }
            izlaz.writeObject(o);
            izlaz.flush();
            izlaz.reset();
        } catch (Exception ex) {
            throw new Exception("Greska kod slanja objekta: " + ex.getMessage());
        }
    }
}