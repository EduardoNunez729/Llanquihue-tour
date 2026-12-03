/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;
import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;
import java.util.ArrayList;
import java.util.List;
        
/**
 *
 * @author enune
 */
public class GestorServicios {
  private List<ServicioTuristico> listaServicios;
  
  public GestorServicios () {
      this.listaServicios = new ArrayList <> () ; 
      cargarServiciosIniciales ();
  }

    private void cargarServiciosIniciales() {

        listaServicios.add(new RutaGastronomica("Ruta de los sabores del litoral central", 3.0, 3));
      
        listaServicios.add(new PaseoLacustre("Navegación Remanzo azul", 2.0, "Catamarán"));
      
        listaServicios.add(new ExcursionCultural("Huellas del sur", 4.0, "Iglesias Chiloe"));
     
        listaServicios.add(new RutaGastronomica("Ruta del Vino del Maipo", 6.5, 4));
       
        listaServicios.add(new PaseoLacustre("Susurro de las aguas", 2.5, "Lancha"));
    }
  
    public List<ServicioTuristico> getListaServicios() {
        return listaServicios;
    }
   
    public void mostrarTodosLosServicios() {
        System.out.println("========================================================================================================");
        System.out.println("                   LLANQUIHUE TOUR - CATÁLOGO DINÁMICO DE SERVICIOS (SEMANA 7)                         ");
        System.out.println("========================================================================================================\n");
        for (ServicioTuristico servicio : listaServicios) {

            // Invocación polimórfica directa

            servicio.mostrarInformacion();
        }
        System.out.println("\n========================================================================================================");

    }}