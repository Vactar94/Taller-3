package uniandes.dpoo.aerolinea.modelo.cliente;

/**
 * Representa a un cliente natural (persona).
 */
public class ClienteNatural extends Cliente
{
	public static final String NATURAL = "Natural";
    private String nombre;
    public ClienteNatural( String nombre )
    {
        super();
        this.nombre = nombre;
        this.identificador = nombre;
    }
    @Override
    public String getIdentificador( )
    {
        return identificador;
    }

    @Override
    public String getTipoCliente( )
    {
        return NATURAL;
    }
    public String getNombre( )
    {
        return nombre;
    }
}