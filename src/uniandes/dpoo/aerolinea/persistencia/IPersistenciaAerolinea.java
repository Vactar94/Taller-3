package uniandes.dpoo.aerolinea.persistencia;

import java.io.IOException;

import uniandes.dpoo.aerolinea.exceptions.InformacionInconsistenteException;
import uniandes.dpoo.aerolinea.modelo.Aerolinea;

/**
 * Interfaz para las clases encargadas de cargar y guardar
 * la información de una aerolínea desde/hacia un archivo.
 */
public interface IPersistenciaAerolinea
{
    void cargarAerolinea( String archivo, Aerolinea aerolinea )
            throws IOException, InformacionInconsistenteException;
    void salvarAerolinea( String archivo, Aerolinea aerolinea )
            throws IOException;
}