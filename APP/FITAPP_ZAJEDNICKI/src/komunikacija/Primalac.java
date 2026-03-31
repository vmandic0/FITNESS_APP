package komunikacija;

import java.io.ObjectInputStream;
import java.io.Serializable;
import java.net.Socket;

public class Primalac implements Serializable {
    private final Socket s;
    private ObjectInputStream in;

    public Primalac(Socket s) {
        this.s = s;
    }

    public Object primi() throws Exception {
        try {
            if (in == null) {
                in = new ObjectInputStream(s.getInputStream());
            }
            return in.readObject();
        } catch (Exception ex) {
            throw ex;
        }
    }
}