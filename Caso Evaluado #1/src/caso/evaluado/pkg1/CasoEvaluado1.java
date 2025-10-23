/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package caso.evaluado.pkg1;
import javax.swing.JOptionPane;
import caso.evaluado.pkg1.Clases.*;

/**
 *
 * @author hviqu
 */
public class CasoEvaluado1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Declaración de variables para el resultado final
        double facturaFinal = 0; // Variable para guardar el dato de factura final
        double comisionFinal = 0; // Variable para guardar el dato de la comisión final
        double bonoTiposProducto = 0; // Variable para guardar un bono por si hay 3 tipos de productos diferentes en la factura
        double bonoProductosElectricos = 0; // Variable para guardar un bono por si hay 3 o más productos electricos en la factura
        double bonoProductosAutomotrices = 0; // Variable para guardar un bono por si hay 3 o más productos automotrices en la factura
        double bonoProductosConstruccion = 0; // Variable para guardar un bono por si hay 3 o más productos de construcción en la factura
        double adicionalPorLaCantidadFactura = 0; // Variable para guardar un 5% a la factura
        double comisionExtra = 20000; // Solo si hay más de 3 facturas al mes o vender un monto final mayor a 300 000 se le agrega a factura final
        String logroBono = "";
        
        // Creación de la instancia del Agente
        Agente agente = new Agente();
        
        // Solicitud de información sobre el Agente
        agente.nombre = JOptionPane.showInputDialog("Ingrese el nombre del agente de ventas"); // Variable con el nombre del agente
        agente.cedula = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cédula del agente")); // Variable con la cédula del agente
        agente.codigo = JOptionPane.showInputDialog("Ingrese el código del agente"); // Variable con el código del agente
        agente.sucursal = JOptionPane.showInputDialog("Ingrese el nombre de la sucursal a la que pertenece el agente"); // Variable con el nombre de la sucursal del cliente
        agente.preguntaCarro = JOptionPane.showInputDialog("Si el agente tiene carro ingrese 'Si'"); // Variable donde se va a guardar la respuesta del agente sobre si tiene carro o no
        agente.numeroMes = Integer.parseInt(JOptionPane.showInputDialog("Digite el numero de mes según esta guia:" + "\n\n"
                                                                        + "1 - Enero" + "\n"
                                                                        + "2 - Febrero" + "\n"
                                                                        + "3 - Marzo" + "\n"
                                                                        + "4 - Abril" + "\n"
                                                                        + "5 - Mayo" + "\n"
                                                                        + "6 - Junio" + "\n"
                                                                        + "7 - Julio" + "\n"
                                                                        + "8 - Agosto" + "\n"
                                                                        + "9 - Septiembre" + "\n"
                                                                        + "10 - Octubre" + "\n"
                                                                        + "11 - Noviembre" + "\n"
                                                                        + "12 - Diciembre" + "\n\n"
                                                                        + "Ingrese el número de mes para continuar"));
        
        // Switch para escoger cual mes
        switch (agente.numeroMes) {
            case 1:
                agente.mes = "Enero";
                break;
            case 2:
                agente.mes = "Febrero";
                break;
            case 3:
                agente.mes = "Marzo";
                break;
            case 4:
                agente.mes = "Abril";
                break;
            case 5:
                agente.mes = "Mayo";
                break;
            case 6:
                agente.mes = "Junio";
                break;
            case 7:
                agente.mes = "Julio";
                break;
            case 8:
                agente.mes = "Agosto";
                break;
            case 9:
                agente.mes = "Septiembre";
                break;
            case 10:
                agente.mes = "Octubre";
                break;
            case 11:
                agente.mes = "Noviembre";
                break;
            case 12:
                agente.mes = "Diciembre";
                break;
        }
        
        // Información que se le solicitará al Agente de Ventas por sus facturas hechas
        int facturasHechas = Integer.parseInt(JOptionPane.showInputDialog("Bienvenido Agente: " + agente.nombre + "\n\n" +
                                                                          "Cuántas facturan se van a registrar el día de hoy?"));
        
        // Creación de la instancia del Cliente
        FacturaCliente cliente = new FacturaCliente();
        
        // Se crea un for para guardar la información de las facturas
        for(int i = 0; i < facturasHechas; i++){    
            cliente.nombreCliente = JOptionPane.showInputDialog("Digite el nombre del cliente");
            cliente.cedulaCliente = Integer.parseInt(JOptionPane.showInputDialog("Digite la cédula del cliente"));
            cliente.codigoCliente = JOptionPane.showInputDialog("Digite el código del cliente");
            cliente.montoFactura = Double.parseDouble(JOptionPane.showInputDialog("Digite el monto de la factura del cliente"));
            cliente.productosElectricos = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de productos electricos comprados por el cliente"));
            cliente.productosAutomotrices = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de productos automotrices comprados por el cliente"));
            cliente.productosConstruccion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de productos de construcción comprados por el cliente"));
            
            facturaFinal += cliente.montoFactura;
            
            if(cliente.productosElectricos > 0 && cliente.productosAutomotrices > 0 && cliente.productosConstruccion > 0){
                bonoTiposProducto = cliente.montoFactura * 0.10;
                agente.puntos = agente.puntos + 3;
            }else{
                if (cliente.productosElectricos >= 3) {
                    bonoProductosElectricos = cliente.montoFactura * 0.04;
                    agente.puntos = agente.puntos + 1;
                } else {
                    bonoProductosElectricos = cliente.montoFactura * 0.02;
                }

                if (cliente.productosAutomotrices >= 3) {
                    bonoProductosAutomotrices = cliente.montoFactura * 0.04;
                    agente.puntos = agente.puntos + 1;
                } else {
                    bonoProductosAutomotrices = cliente.montoFactura * 0.02;
                }

                if (cliente.productosConstruccion >= 3) {
                    bonoProductosConstruccion = cliente.montoFactura * 0.08;
                    agente.puntos = agente.puntos + 2;
                }
            }
            
            if (facturasHechas > 3 || cliente.montoFactura > 300000) {
                comisionFinal += comisionExtra;
                agente.logroBonoExtra = true;
            }
        }
        
        // Comision Final del agente
        comisionFinal = bonoTiposProducto + bonoProductosElectricos + bonoProductosAutomotrices + bonoProductosConstruccion;
        
        // Por si supera 50000 en el monto de la factura
        if(cliente.montoFactura > 50000){
            cliente.montoFactura = cliente.montoFactura + (cliente.montoFactura * 0.05); 
        }
        
        // Validación por si el agente logró el bono extra
        if (agente.logroBonoExtra == true) {
            logroBono = "si";
        } else {
            logroBono = "no";
        }
        
        // Imprimir resultado final
        JOptionPane.showMessageDialog(null,"El Agente Vendedor: " + agente.nombre + "\n" +
                                           "Código: " + agente.codigo + "\n" + 
                                           "En el mes: " + agente.mes + "\n\n" +
                                           "Vendió un total de " + facturaFinal + "\n" +
                                           "Obtuvo un total en comisiones de " + comisionFinal + "\n" +
                                           "El agente vendedor " + logroBono + " logro el objetivo del bono extra" + "\n" +
                                           "Puntos obtenidos por el vendedor: " + agente.puntos + "\n" +
                                           "El agente vendedor " + agente.preguntaCarro + " cuenta con vehiculo propio" + "\n" +
                                           "Sucursal: " + agente.sucursal);
    }
}
