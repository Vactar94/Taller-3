package uniandes.dpoo.aerolinea.modelo.cliente;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;


public abstract class Cliente
{

    protected String identificador;
    protected String nombre;

    protected List<Tiquete> tiquetesSinUsar;
    protected List<Tiquete> tiquetesUsados;


    public Cliente( )
    {
        tiquetesSinUsar = new ArrayList<>( );
        tiquetesUsados = new ArrayList<>( );
    }


    public abstract String getTipoCliente( );

    public String getIdentificador( )
    {
        return identificador;
    }


    public void agregarTiquete( Tiquete tiquete )
    {
        tiquetesSinUsar.add( tiquete );
    }

    public int calcularValorTotalTiquetes( )
    {
        int total = 0;
        for( Tiquete t : tiquetesSinUsar )
        {
           total += t.getTarifa( );
        }
        return total;
    }

    
    public void usarTiquetes( Vuelo vuelo )
    {
        Iterator<Tiquete> it = tiquetesSinUsar.iterator( );
        while( it.hasNext( ) )
        {
            Tiquete t = it.next( );

            if( t.getVuelo( ).equals( vuelo ) )
            {
               t.marcarComoUsado( );

                it.remove( );
                tiquetesUsados.add( t );
            }
        }
    }
}