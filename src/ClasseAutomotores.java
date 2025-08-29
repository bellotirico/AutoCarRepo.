public class ClasseAutomotores {

    String corAt;
    String marcaAt;
    String modeloAt;
    String tipoAt;
    
    public ClasseAutomotores() {
    	
    }

    public ClasseAutomotores(String corAt, String marcaAt, String modeloAt, String tipoAt) {
        this.corAt = corAt;
        this.marcaAt = marcaAt;
        this.modeloAt = modeloAt;
        this.tipoAt = tipoAt;
    }

    //getters
    
    public String pegarCor() {
    	return corAt;
    }
    
    public String pegarMarcaAt() {
        return marcaAt;
    }

    public String pegarModeloAt() {
        return modeloAt;
    }
    
    public String pegarTipoAt() {
        return tipoAt;
    }
    
    
    //setters
    
    public void alterarCor (String corPar) {
    	this.corAt = corPar;
    }
    
    public void alterarMarca (String MarcaPar) {
    	this.marcaAt = MarcaPar;
    }
    
    public void alterarModelo (String modeloPar) {
    	this.modeloAt = modeloPar;
    }
    
    public void alterarTipo (String tipoPar) {
    	this.modeloAt = tipoPar;
    }
}