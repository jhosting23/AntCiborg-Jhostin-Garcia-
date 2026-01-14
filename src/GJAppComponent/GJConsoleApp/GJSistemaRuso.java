package GJAppComponent.GJConsoleApp; // <--- El paquete correcto

import GJBusinessComponent.GJEntities.GJCoordenadaUK;
import GJUtility.GJTool;
import java.util.List; 

public class GJSistemaRuso {

    private GJAntCiberDron gjAntCiberDron;

    public GJSistemaRuso() {
        
        this.gjAntCiberDron = new GJAntCiberDron();
    }

    public void gjStart() {
        String csvFilePath = "src\\GJstorage\\GJDataFile\\jhostin_garcia.csv"; 
        
        System.out.println("[+] TEAM [GJ]: Cyber-Soldiers");
        System.out.println("\t- Alumno: Jhostin Garcia");
        System.out.println("\t- Cédula: 1750750018");
        
      
        showLoadingTable(csvFilePath);

       
        System.out.println("\n[+] COORDENADAS UCRANIANAS A DESTRUIR:");
        System.out.println("Geoposición | Tipo Arsenal   | Acción");
        System.out.println("----------------------------------------");

        List<GJCoordenadaUK> ukCoordinates = gjAntCiberDron.gjReadCoordUcrania(csvFilePath);

        for (GJCoordenadaUK coordinate : ukCoordinates) {
            boolean isHostile = gjAntCiberDron.gjBuscar(coordinate.getGjTipoArsenal());
            coordinate.setGjAccion(isHostile);

            if (isHostile) {
                System.out.printf("%-11s | %-14s | %s%n", 
                    coordinate.getGjGeoposicion(), 
                    coordinate.getGjTipoArsenal(), 
                    "TRUE");
            }
        }
        System.out.println("\n[+] Carga finalizada por GJ.");
    }

    private void showLoadingTable(String filePath) {
        System.out.println("\n[+] COORDENADAS UCRANIANAS:");
        System.out.println("Loading | Geoposición | Lunes | Martes | Miércoles | Jueves | Viernes | Tipo Arsenal");
        System.out.println("-----------------------------------------------------------------------------------------");
        
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(filePath))) {
            br.readLine(); // skip header
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if(parts.length >= 7) {
                     GJTool.gjShowSpinner(); 
                     System.out.printf("100%%    | %-11s | %-5s | %-6s | %-9s | %-6s | %-7s | %s%n",
                        parts[0].trim(), 
                        parts[1].trim(), 
                        parts[2].trim(), 
                        parts[3].trim(), 
                        parts[4].trim(), 
                        parts[5].trim(), 
                        parts[6].trim()
                    );
                }
            }
        } catch (Exception e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
  
}