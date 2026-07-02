/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examengabrielaraya;

import javax.swing.JOptionPane;

/**
 *
 * @author Laboratorio
 */
public class ExamenGabrielAraya {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         
        Double bono1=0.10;
        Double total1=0.0;
        
        
        agente uno = new agente();
        uno.nombre=JOptionPane.showInputDialog("Escriba su nombre: ");
        uno.cedula=Integer.parseInt(JOptionPane.showInputDialog("Escriba su número de cédula: "));
        uno.codigo=Integer.parseInt(JOptionPane.showInputDialog("Escriba su código: "));
        uno.sucursal=JOptionPane.showInputDialog("Escriba la sucursal a la que pertenece: ");
        uno.vehiculo=JOptionPane.showInputDialog("Escriba sí si tiene vehículo, de lo contrario escriba no: ");
        
        
        JOptionPane.showMessageDialog(null, "=== Información de agente de ventas === \n"
                + "Nombre: " + uno.nombre + "\n"
                        + "Cédula: " + uno.cedula + "\n"
                                + "Código: " + uno.codigo + "\n"
                                        + "Sucursal :" + uno.sucursal + "\n"
                                                + "¿Cuenta con vehiculo?: " + uno.vehiculo);
        
        Cliente clientes = new Cliente();
        int opcion=Integer.parseInt(JOptionPane.showInputDialog("¿Que desea hacer?: 1. Agregar factura. 2. Salir"));
        while (opcion==1){
            clientes.nombre=JOptionPane.showInputDialog("Escriba el nombre del cliente: ");
            clientes.cedula=Integer.parseInt(JOptionPane.showInputDialog("Escriba el número de cédula del cliente: "));
            clientes.codigo=Integer.parseInt(JOptionPane.showInputDialog("Escriba el código de factura del cleinte: "));
            clientes.monto=Integer.parseInt(JOptionPane.showInputDialog("Digite el monto de la factura: "));
            clientes.mes=Integer.parseInt(JOptionPane.showInputDialog("Escriba el número de mes indicado: "));
            clientes.electronicos=Integer.parseInt(JOptionPane.showInputDialog("Escriba cuántos productos eléctricos tiene la factura: "));
            clientes.automotrices=Integer.parseInt(JOptionPane.showInputDialog("Escriba cuántos productos automotrices tiene la factura: "));
            clientes.construccion=Integer.parseInt(JOptionPane.showInputDialog("Escriba cuántos productos construcción tiene la factura: "));
            if (clientes.automotrices>=1 && clientes.automotrices>=1 && clientes.construccion>=1){
                total1=clientes.monto*bono1;
            } 
            opcion=Integer.parseInt(JOptionPane.showInputDialog("¿Que desea hacer?: 1. Agregar factura. 2. Salir"));
        }
        
        
        
    }
}