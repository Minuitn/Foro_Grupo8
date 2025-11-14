
/**
 *
 * @author minu
 */
public class NodoPagina {

    private Usuario url; 
    private Usuario titulo;
    private NodoPagina avanzar; 
    private NodoPagina retroceder; 

public NodoPagina(Usuario url){
    this.url= url;
}

    public Usuario getUrl() {
        return url;
    }

    public void setUrl(Usuario url) {
        this.url = url;
    }

    public Usuario getTitulo() {
        return titulo;
    }

    public void setTitulo(Usuario titulo) {
        this.titulo = titulo;
    }

    public NodoPagina getAvanzar() {
        return avanzar;
    }

    public void setAvanzar(NodoPagina avanzar) {
        this.avanzar = avanzar;
    }

    public NodoPagina getRetroceder() {
        return retroceder;
    }

    public void setRetroceder(NodoPagina retroceder) {
        this.retroceder = retroceder;
    }

  
}

