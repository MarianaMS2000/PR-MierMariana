
package Logica;

public class Vehiculo {
   private String splaca;
   private String smarca;
   private String sgama;
   private int emodelo;
   private char cestado = 'A';

    public Vehiculo(String splaca, String smarca, String sgama, int emodelo, char cestado) {
        this.splaca = splaca;
        this.smarca = smarca;
        this.sgama = sgama;
        this.emodelo = emodelo;
        this.cestado = cestado;
    }

    public String getSplaca() {
        return splaca;
    }

    public void setSplaca(String splaca) {
        this.splaca = splaca;
    }

    public String getSmarca() {
        return smarca;
    }

    public void setSmarca(String smarca) {
        this.smarca = smarca;
    }

    public String getSgama() {
        return sgama;
    }

    public void setSgama(String sgama) {
        this.sgama = sgama;
    }

    public int getEmodelo() {
        return emodelo;
    }

    public void setEmodelo(int emodelo) {
        this.emodelo = emodelo;
    }

    public char getCestado() {
        return cestado;
    }

    public void setCestado(char cestado) {
        this.cestado = cestado;
    }
   
   
}
