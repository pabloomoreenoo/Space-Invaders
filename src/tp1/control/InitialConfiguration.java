package tp1.control;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InitialConfiguration {

	public static final InitialConfiguration NONE = new InitialConfiguration();
	
	public static InitialConfiguration readFromFile(String filename) throws IOException {
        List<String> descriptions = new ArrayList<>();

        String rutaRelativa = "src\\" + filename + ".txt";
        
        Path rutaAbsoluta = Paths.get(System.getProperty("user.dir"), rutaRelativa).toAbsolutePath();
        
        try (BufferedReader br = new BufferedReader(new FileReader(rutaAbsoluta.toFile()))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                descriptions.add(linea);
            }
        }

        return new InitialConfiguration(descriptions);
    }

    private List<String> descriptions;

    private InitialConfiguration() {
    }

    private InitialConfiguration(List<String> descriptions) {
        this.descriptions = descriptions;
    }

    public List<String> getShipDescription() {
        return Collections.unmodifiableList(descriptions);
    }

    
}
