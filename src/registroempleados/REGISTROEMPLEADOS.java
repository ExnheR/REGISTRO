/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registroempleados;

/**
 *
 * @author exnhe
 */
public class REGISTROEMPLEADOS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
         Conexion.conectar();
        
            java.awt.EventQueue.invokeLater(() -> {
        new FrmEmpleados().setVisible(true);
    });
        // TODO code application logic here
    }
    
    
}
