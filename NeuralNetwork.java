public class NeuralNetwork
{
    //attribs
    private Architecture architecture = new Architecture ( "2,2,1" );
    private Layers layers = new Layers ( );
    private double eta = 0.2;
    private double alpha = 0.5;
    
    //constructor
    public NeuralNetwork ( )
    {
                

        for ( int lSI = 0; lSI < architecture.size ( ); lSI ++ )
        {
            layers.add ( new Layer ( ) );
            
            for ( int lI = 0; lI <= architecture.get ( lSI ); lI ++ )
            {
                int numberOfNeuronsFromNextLayer = ( lSI + 1 < architecture.size ( ) ? architecture.get ( lSI + 1 ): 0 );
                
                                  //Neuron ( double eta, double alpha, int neuronId, int numerOfWeightsFromNextNeuron )
                Neuron neuron = new Neuron ( eta, alpha, lI, numberOfNeuronsFromNextLayer );
                
                layers.get ( lSI ).add ( neuron );
                
                layers.get ( lSI ).get ( layers.get ( lSI ).size ( ) - 1 ).setOutcome ( 1.0 );
                
            }
            
            
        }
        System.out.println ("layers.size >> " + layers.size ( ) );
        System.out.println ("architecture.size >> " + architecture.size ( ) );
    }
    
    //methods
    //do forward prop
    public void doForwardPropagation ( int [ ] inputs )
    {
        //System.out.println ("inputs size >> " + inputs.length );
        //set layer 0 nodes
        for ( int tI = 0; tI < inputs.length; tI ++ )
            layers.get ( 0 ).get ( tI ).setOutcome ( inputs [ tI ] );
        
        //propagate onward
        for ( int lSI = 1; lSI < architecture.size ( ); lSI ++ )
        {
            Layer priorLayer = layers.get ( lSI - 1 );
            for ( int lI = 0; lI < architecture.get ( lSI ); lI ++ )
            {
                layers.get ( lSI ).get ( lI ).doForwardPropagation ( priorLayer );
            }
        }
        
    }
    public void doForwardPropagation2 ( int [ ] inputs )
    {
        //set layer 0 outcomes to each input space
        for ( int iI = 0; iI < inputs.length; iI ++ )
            layers.get ( 0 ).get ( iI ).setOutcome ( inputs [ iI ] );
            
        //layers iteration index lSI
        for ( int lSI = 1; lSI < architecture.size ( ); lSI ++ )
        {
           Layer priorLayer = layers.get ( lSI - 1 ); 
            
           //layers iteration index lSI
           for ( int lI = 0; lI < architecture.get ( lSI ); lI ++ ) 
           {
               layers.get ( lSI ).get ( lI ).doForwardPropagation ( priorLayer );
           }
        }
    }
    //do backward prop
    public void doBackwardPropagation ( int target )
    {
        //set out grad
        Neuron outcomeNeuron = layers.get ( architecture.size ( ) - 1 ).get ( 0 );
        outcomeNeuron.setOutcomeGradient ( target );
        
        //calc hidden grad
        for ( int lSI = layers.size ( ) - 2; lSI > 0; lSI -- )
        {
            Layer nextLayer = layers.get ( lSI + 1 );
            Layer currentLayer = layers.get ( lSI );   
            
            for ( int lI = 0; lI < currentLayer.size ( ); lI ++ )
            {
                 currentLayer.get ( lI ).setHiddenGradient ( nextLayer );
            }
        }
        
        //update weights
        for ( int lSI = layers.size ( ) - 1; lSI > 0; lSI -- )
        {
            Layer priorLayer = layers.get ( lSI - 1 );
            Layer currentLayer = layers.get ( lSI );   
            
            for ( int lI = 0; lI < currentLayer.size ( ) - 1; lI ++ )
            {
                 currentLayer.get ( lI ).updateWeights ( priorLayer );
            }
        }
    }
    
    //get outcome
    public double getOutcome ( )
    {
        Neuron outcomeNeuron = layers.get ( layers.size ( ) - 1 ).get ( 0 );
                
        return outcomeNeuron.getOutcome ( );
    }
}