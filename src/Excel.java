import java.io.IOException;
import java.util.List;

import com.dto.RegistroExcel;
import com.service.ExcelReader;

public class Excel {

    public static void main(String[] args) {
        try {
            String rutaExcel = "upload/datos.xlsx";
            String idArchivo = "datos";   
            
            List<RegistroExcel> registros = ExcelReader.leerArchivoExcel(rutaExcel, idArchivo);

            for (RegistroExcel r : registros) {
                System.out.println(r);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}