package GJAppComponent.GJConsoleApp; 

import GJBusinessComponent.GJEntities.GJAutomata;
import GJBusinessComponent.GJEntities.GJBBA;
import GJBusinessComponent.GJEntities.GJCoordenadaUK;
import GJBusinessComponent.GJEntities.GJHormiga;
import GJBusinessComponent.GJInterface.GJIIA;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GJAntCiberDron extends GJHormiga implements GJIIA {

    private GJAutomata gjAutomata;
    private GJBBA gjBomba;

    public GJAntCiberDron() {
        super(); 
        this.gjAutomata = new GJAutomata();
        this.gjBomba = new GJBBA();
    }

    @Override
    public boolean gjBuscar(String arsenalType) {
   
        return gjAutomata.GJcheckTipoArsenal(arsenalType);
    }

    public List<GJCoordenadaUK> gjReadCoordUcrania(String filePath) {
        List<GJCoordenadaUK> coordinates = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine(); 
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length > 0) {
                    String geoPosition = data[0];
                    String arsenal = data[data.length - 1]; 
                    
                    GJCoordenadaUK newCoord = new GJCoordenadaUK(
                        geoPosition.trim(), 
                        arsenal.trim(), 
                        false
                    );
                    
                    coordinates.add(newCoord);
                }
            }
        } catch (IOException e) {
            System.err.println("GJ Error: " + e.getMessage());
        }
        return coordinates;
    }
}