
public class ClasseCaminhoes extends ClasseAutomotores{
	
	float cargaSuportadaAt;
	 
//Super
	
	public ClasseCaminhoes(String corPar, String marcaPar, String modeloPar, String tipoPar, float cargaSuportadaPar) {
	    	super(corPar, marcaPar, modeloPar, tipoPar);
	    	this.cargaSuportadaAt = cargaSuportadaPar;
	}

//getter
	    
	 public float pegarCargaSuportadaAt() {
		 return cargaSuportadaAt;
	 }
	 
//setter
	 
	 public void alterarCargaSuportada (float cargaSuportadaPar) {
		 this.cargaSuportadaAt = cargaSuportadaPar;
	    }
	
}
