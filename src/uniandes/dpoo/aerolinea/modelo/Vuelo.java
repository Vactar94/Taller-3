package uniandes.dpoo.aerolinea.modelo;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import uniandes.dpoo.aerolinea.exceptions.VueloSobrevendidoException;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.tiquetes.GeneradorTiquetes;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;
import uniandes.dpoo.aerolinea.modelo.tarifas.CalculadoraTarifas;

public class Vuelo
{
    private String fecha;
    private Ruta ruta;
    private Avion avion;
    private Map<String, Tiquete> tiquetes;

    public Vuelo( Ruta ruta, String fecha, Avion avion )
    {
        this.ruta = ruta;
        this.fecha = fecha;
        this.avion = avion;
        this.tiquetes = new HashMap<>( );
    }

    public Ruta getRuta( )
    {
        return ruta;
    }

    public String getFecha( )
    {
        return fecha;
    }

    public Avion getAvion( )
    {
        return avion;
    }

    public Collection<Tiquete> getTiquetes( )
    {
        return tiquetes.values( );
    }

    public int venderTiquetes( Cliente cliente, CalculadoraTarifas calculadora, int cantidad )
            throws VueloSobrevendidoException
    {
        int capacidad = avion.getCapacidad( );
        int vendidos = tiquetes.size( );

        if( vendidos + cantidad > capacidad )
        {
            int disponibles = capacidad - vendidos;
            throw new VueloSobrevendidoException( this);
        }

        int total = 0;

        for( int i = 0; i < cantidad; i++ )
        {
            int tarifa = calculadora.calcularTarifa( this, cliente );
            Tiquete tiquete = GeneradorTiquetes.generarTiquete( this, cliente, tarifa );
            if( tiquetes.containsKey( tiquete.getCodigo( ) ) )
            {
                do
                {
                    tiquete = GeneradorTiquetes.generarTiquete( this, cliente, tarifa );
                }
                while( tiquetes.containsKey( tiquete.getCodigo( ) ) );
            }

            tiquetes.put( tiquete.getCodigo( ), tiquete );
            cliente.agregarTiquete( tiquete );

            total += tarifa;
        }

        return total;
    }

    @Override
    public boolean equals( Object obj )
    {
        if( this == obj ) return true;
        if( obj == null ) return false;
        if( getClass( ) != obj.getClass( ) ) return false;

        Vuelo other = (Vuelo) obj;

        return this.fecha.equals( other.fecha ) &&
               this.ruta.getCodigoRuta( ).equals( other.ruta.getCodigoRuta( ) );
    }
}