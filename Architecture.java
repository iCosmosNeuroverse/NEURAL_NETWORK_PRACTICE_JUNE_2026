import java.util.ArrayList;

public class Architecture extends ArrayList <Integer>
{
    //attribs
    private String description; //eg 2,2,2 = neurons per layer (3 layers)
    
    
    //constructor
    public Architecture ( String description )
    {
        String [ ] parts = description.split ( "," );
        
        for ( int pI = 0; pI < parts.length; pI ++ )
            add ( Integer.parseInt ( parts [ pI ] ) );
    }
    
}