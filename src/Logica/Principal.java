package Logica;
import Vista.Ventana;
/*
Este programa se encargada de simular un registro vehicular, donde se llena toda aquella información básica
de los vehiculos ingresados, respetando ciertas restricciones como lo es la validación de que la 
placa del vehiculo sea única
*/
public class Principal {

    public static Vehiculo vveh[] = new Vehiculo[20];
    public static int etv = 0;

    public static void main(String[] args) {
        Ventana wind = new Ventana();
        wind.setVisible(true);
        wind.setTitle("Gestión vehicular");
        wind.setLocationRelativeTo(null);
    }

    public static void Matricular(String splaca, String smarca, String sgama, int emodelo) {
        //Validar que la placa sea unica 
        for (int i = 0; i < etv; i++) {
            if (vveh[i] != null && vveh[i].getSplaca().equalsIgnoreCase(splaca) && vveh[i].getCestado() == 'A') {
                javax.swing.JOptionPane.showMessageDialog(null, "Ya existe un Vehículo con esa placa.");
                return;
            }
        }
        //Variable para el boton YES 
        int enuv = javax.swing.JOptionPane.showConfirmDialog(null, "¿Desea agregar este vehículo?");
        if (enuv == javax.swing.JOptionPane.YES_OPTION) {
            vveh[etv] = new Vehiculo(splaca, smarca, sgama, emodelo, 'A');
            etv++;
            javax.swing.JOptionPane.showMessageDialog(null, "Vehículo matriculado exitosamente.");
        }
    }

    public static void CambiarEstado(String splaca) {
        for (int i = 0; i < etv; i++) {
            //Validamos que la placa exista
            if (vveh[i] != null && vveh[i].getSplaca().equalsIgnoreCase(splaca)) {
                String sestado = javax.swing.JOptionPane.showInputDialog(null, "Nuevo estado (A=Activo, R=Restringido, I=Inactivo):");
                if (sestado == null || sestado.length() == 0) {
                    javax.swing.JOptionPane.showMessageDialog(null, "No ingresó un estado.");
                    return;
                }
                //Validamos que el caracter solo sea uno de los 3 disponibles
                char cnuevoEst = sestado.charAt(0);
                if (cnuevoEst != 'A' && cnuevoEst != 'R' && cnuevoEst != 'I') {
                    javax.swing.JOptionPane.showMessageDialog(null, "Estado inválido. Solo se permiten: A (Activo), R (Restringido), I (Inactivo).");
                    return;
                }
                vveh[i].setCestado(cnuevoEst);
                javax.swing.JOptionPane.showMessageDialog(null, "Estado actualizado a: " + cnuevoEst);
                return;
            }
        }
        javax.swing.JOptionPane.showMessageDialog(null, "Vehículo no encontrado.");
    }

    public static String consulta_total() {
        String salida = "";
        if (etv == 0) {
            salida = "          ----------- No hay vehículos matriculados ------------";
        }
        for (int ei = 0; ei < etv; ei++) {
            salida = salida + "\n--- Consulta de todos los Vehículos: ---" + "\nPlaca: " + vveh[ei].getSplaca() + "\nMarca: " + vveh[ei].getSmarca()
                    + "\nGama: " + vveh[ei].getSgama() + "\nModelo: " + vveh[ei].getEmodelo() + "\nEstado: " + vveh[ei].getCestado() + "\n\n";

        }
        return salida;
    }

    public static String consulta_gama() {
        String sgama = javax.swing.JOptionPane.showInputDialog("Ingrese la gama a consultar:");
        if (sgama == null || sgama.length() == 0) {
            javax.swing.JOptionPane.showMessageDialog(null, "Debe ingresar una gama.");
        }
        String salida = "";
        boolean encontrado = false;
        for (int ei = 0; ei < etv; ei++) {
            if (vveh[ei] != null && vveh[ei].getSgama().equalsIgnoreCase(sgama)) {
                salida = salida + "\n  -------- Vehículos de gama: " + sgama + " --------" + "\nPlaca: " + vveh[ei].getSplaca() + "\nMarca: " + vveh[ei].getSmarca()
                        + "\nGama: " + vveh[ei].getSgama() + "\nModelo: " + vveh[ei].getEmodelo() + "\nEstado: " + vveh[ei].getCestado() + "\n\n";
                encontrado = true;
            }
        }
        if (!encontrado) {
            salida = "No se encontraron vehículos con gama: " + sgama;
        }
        return salida;
    }

    public static String consulta_modelo() {
        String smodelo = javax.swing.JOptionPane.showInputDialog("Ingrese el modelo a consultar:");
        if (smodelo == null || smodelo.length() == 0) {
            javax.swing.JOptionPane.showMessageDialog(null, "Debe ingresar una modelo.");
        }
        try {
            int emodelo = Integer.parseInt(smodelo);
            String salida = "";
            boolean encontrado = false;
            for (int ei = 0; ei < etv; ei++) {
                if (vveh[ei] != null && vveh[ei].getEmodelo() == emodelo) {
                    salida = salida + "\n   --------- Vehículos de modelo: " + smodelo + " ----------" + "\nPlaca: " + vveh[ei].getSplaca() + "\nMarca: " + vveh[ei].getSmarca()
                            + "\nGama: " + vveh[ei].getSgama() + "\nModelo: " + vveh[ei].getEmodelo() + "\nEstado: " + vveh[ei].getCestado() + "\n\n";
                    encontrado = true;
                }
            }
            if (!encontrado) {
                salida = "No se encontraron vehículos con modelo: " + emodelo;
            }
            return salida;
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "El modelo debe ser un número válido.");
            return "Número invalido";
        }

    }

    public static String consulta_estado() {
        String sestado = javax.swing.JOptionPane.showInputDialog("Ingrese el estado a consultar (A=Activo, R=Restringido, I=Inactivo):");
        if (sestado == null || sestado.length() == 0) {
           javax.swing.JOptionPane.showMessageDialog(null, "Debe ingresar el estado.");
        }
        char estado = sestado.charAt(0);
        if (estado != 'A' && estado != 'R' && estado != 'I') {
            return "Estado inválido. Solo se permiten: A, R, I.";
        }
        String salida = "";
        boolean encontrado = false;
        for (int ei = 0; ei < etv; ei++) {
            if (vveh[ei] != null && vveh[ei].getCestado() == estado) {
                salida = salida + "\n   --------- Vehículos en estado: " + estado + " ----------" + "\nPlaca: " + vveh[ei].getSplaca() + "\nMarca: " + vveh[ei].getSmarca()
                            + "\nGama: " + vveh[ei].getSgama() + "\nModelo: " + vveh[ei].getEmodelo() + "\nEstado: " + vveh[ei].getCestado() + "\n\n";
                    encontrado = true;
            }
        }

        if (!encontrado) {
            salida = "No se encontraron vehículos con estado: " + estado;
        }

        return salida;
    }

}
