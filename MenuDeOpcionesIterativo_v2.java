import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class MenuDeOpcionesIterativo_v2 {
    public static void main(String[] args) {
        boolean salir = true;

        ArrayList<String> usuarios1 = new ArrayList<>();

        do {
            int opcionIndice = 0;

// los Map (o mapas) los veremos mas adelante en el curso en profundidad
// pero son como un arreglo asociativo, asocia un nombre (o indice) a un valor
// también se les conoce como diccionarios para almacenar datos en base a un nombre.

            Map<String, Integer> opciones = new HashMap();

            opciones.put("Actualizar", 1);
            opciones.put("Eliminar", 2);
            opciones.put("Agregar", 3);
            opciones.put("Listar", 4);
            opciones.put("Salir", 5);

            Object[] opArreglo = opciones.keySet().toArray();

            Object opcion = JOptionPane.showInputDialog(null,
                    "Seleccione un Opción",
                    "Mantenedor de Productos",
                    JOptionPane.INFORMATION_MESSAGE, null, opArreglo, opArreglo[0]);

            if (opcion == null) {
                JOptionPane.showMessageDialog(null, "Debe seleccionar una operación");
            } else {
                opcionIndice = opciones.get(opcion.toString());

                // aca un if o switch para las distintas opciones.


                switch (opcionIndice) {

                    case 1://actualizar

                        if (!usuarios1.isEmpty()) {

                            String input1 = JOptionPane.showInputDialog(null, "Ingrese el usuario a actualizar");

                            for (int i = 0; i < usuarios1.size(); i++) {
                                if (input1.equalsIgnoreCase(usuarios1.get(i))) {
                                    String usuarioActualizar = JOptionPane.showInputDialog(null, "Ingrese el nuevo usuario para actualizar: ");
                                    usuarios1.set(i, usuarioActualizar);
                                    JOptionPane.showMessageDialog(null, "Usuario " + input1 + " actualizado a " + usuarioActualizar);
                                }
                            }
                            break;
                        }
                    default:JOptionPane.showMessageDialog(null, "No se encontro el usuario.");
                        break;

                    case 2://eliminar

                        if (!usuarios1.isEmpty()) {

                            String input2 = JOptionPane.showInputDialog(null, "Ingrese el nombre del usuario a eliminar");

                            for (int i = 0; i <= usuarios1.size(); i++) {
                                if (input2.equalsIgnoreCase(usuarios1.get(i))) {
                                    usuarios1.remove(i);
                                    JOptionPane.showMessageDialog(null, "Usuario " + input2 + " eliminado.");
                                    break;
                                }
                            }
                            JOptionPane.showMessageDialog(null, "Usuario " + input2 + " no encontrado!.");
                            break;
                        } else {
                            JOptionPane.showMessageDialog(null, "No hay usuarios para eliminar aun.");}
                        break;

                    case 3://agregar

                        boolean hacer = false;
                        do {
                            String input = JOptionPane.showInputDialog(null, "Ingres el usuario a agregar.");
                            usuarios1.add(input);
                            JOptionPane.showMessageDialog(null, "Usuario " + input + " agregado");
                            String respuesta = JOptionPane.showInputDialog(null, "Desea agregar otro usuario? si/no");
                            if (respuesta.equalsIgnoreCase("si")){
                                hacer = true;
                            }
                            else {
                                hacer = false;
                            }
                        }
                        while (hacer);
                        break;

                    case 4://listar
                        if (!usuarios1.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "Los usuarios actuales son: ");
                            for (String s : usuarios1) {
                                JOptionPane.showMessageDialog(null, s);
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "No hay usuarios para mostrar.");
                        }
                        break;

                    case 5://salir
                        salir = false;
                        break;
                }
            }
        } while (salir);

    }

    // Helpers para pruebas unitarias: replican la logica original (con sus defectos)
    static void eliminarConLogicaOriginal(ArrayList<String> usuarios1, String input2) {
        for (int i = 0; i <= usuarios1.size(); i++) {
            if (input2.equalsIgnoreCase(usuarios1.get(i))) {
                usuarios1.remove(i);
                break;
            }
        }
    }

    static void actualizarConLogicaOriginal(ArrayList<String> usuarios1, String input1, String usuarioActualizar) {
        for (int i = 0; i < usuarios1.size(); i++) {
            if (input1.equalsIgnoreCase(usuarios1.get(i))) {
                usuarios1.set(i, usuarioActualizar);
            }
        }
    }

    static boolean continuarConLogicaOriginal(String respuesta) {
        boolean hacer = false;
        if (respuesta.equalsIgnoreCase("si")) {
            hacer = true;
        } else {
            hacer = false;
        }
        return hacer;
    }
}
