
public class ClasseCarros extends ClasseAutomotores{
	
	float QuantidadePortasAt;
	 
//Super
	
	public ClasseCarros(String corPar, String marcaPar, String modeloPar, String tipoPar, float QuantidadePortasPar) {
	    	super(corPar, marcaPar, modeloPar, tipoPar);
	    	this.QuantidadePortasAt = QuantidadePortasPar;
	}

//getter
	    
	 public float pegarQuantidadePortasAt() {
		 return QuantidadePortasAt;
	 }
	 
//setter
	 
	 public void alterarQuantidadePortas (float QuantidadePortasPar) {
		 this.QuantidadePortasAt = QuantidadePortasPar;
	    }
	
}
