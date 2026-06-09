

import java.util.ArrayList;
import java.util.Random;

public class Neuron
{
    //atribs
    private double outcome;
    private double eta;
    private double alpha;
    private int numberOfWeightsFromNextNeuron;
    private int neuronId;
    private double gradient;
    private ArrayList <Synapse> weights = new ArrayList <Synapse> ( );
    
    //constructor
    public Neuron ( double eta, double alpha, int neuronId, int numberOfWeightsFromNextNeuron )
    {
        this.eta = eta;
        this.alpha = alpha;
        this.numberOfWeightsFromNextNeuron = numberOfWeightsFromNextNeuron;
        this.neuronId = neuronId;
        this.gradient = 0.0;
        
        for ( int wI = 0; wI < numberOfWeightsFromNextNeuron; wI ++ )
        {
            weights.add ( new Synapse ( ) );
            weights.get ( wI ).setWeight ( new Random ( ).nextDouble ( ) );
        }
    }
    
    
    //methods
    //accessors
    public double getOutcome ( )
    {
        return outcome;
    }
    public double getGradient ( )
    {
        return gradient;
    }   
    public ArrayList <Synapse> getWeights ( )
    {
        return weights;
    }
    public double getActivation ( double value )
    {
        return Math.tanh ( value );
    }   
    public double getPrimeActivation ( double value )
    {//1 - tanh(x)^2
        return 1 - Math.pow ( Math.tanh (value), 2 );
    }      
    public double getDistributedWeightsSigma ( Layer nextLayer )
    {
        double sigma = 0;
        
        for ( int nLI = 0; nLI < nextLayer.size ( ) - 1; nLI ++ )
        {//theW  * thoG
            sigma += getWeights ( ).get ( nLI ).getWeight ( ) * nextLayer.get ( nLI ).getGradient ( );
        }
        
        return sigma;
    }      
        
    
    
    //settors
    public void setGradient ( double value )
    {
        gradient = value;
    }
    public void setOutcome ( double value )
    {
        outcome = value;
    }
    public void setOutcomeGradient ( int target )
    {
        double delta = target - outcome;
        setGradient ( getPrimeActivation ( getOutcome ( ) ) * delta );
    }
    public void setHiddenGradient ( Layer nextLayer )
    {
        double delta = getDistributedWeightsSigma ( nextLayer );
        setGradient ( getPrimeActivation ( getOutcome ( ) ) * delta );
    }
    public void doForwardPropagation ( Layer priorLayer )
    {
        //thoW * thoO
        double sigma = 0;
        for ( int pLI = 0; pLI < priorLayer.size ( ); pLI ++ )
            sigma += priorLayer.get ( pLI ).getWeights ( ).get ( neuronId ).getWeight ( ) * priorLayer.get ( pLI ).getOutcome ( );
            
        setOutcome ( getActivation ( sigma ) );
    }
 
    public void updateWeights ( Layer priorLayer )
    {
        //form: ( eta * tG * thoO ) + ( alpha * priorDeltaWeight )
        
        for ( int pLI = 0; pLI < priorLayer.size ( ); pLI ++ )
        {
            double priorDeltaWeight = priorLayer.get ( pLI ).getWeights ( ).get ( neuronId ).getDeltaWeight ( );
            double newDeltaWeight = ( eta * gradient * priorLayer.get ( pLI ).getOutcome ( ) ) + ( alpha * priorDeltaWeight );
            
            //update delta weight
            priorLayer.get ( pLI ).getWeights ( ).get ( neuronId ).setDeltaWeight ( newDeltaWeight );
            
            //update weights
            priorLayer.get ( pLI ).getWeights ( ).get ( neuronId ).setWeight ( priorLayer.get ( pLI ).getWeights ( ).get ( neuronId ).getWeight ( ) + newDeltaWeight );
            
        }
    }
    
   
}