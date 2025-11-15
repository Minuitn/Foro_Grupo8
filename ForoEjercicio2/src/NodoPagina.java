
/**
 *
 * @author minu
 */
public class NodoPagina {

    private String url;
    private String titulo;
    private NodoPagina siguiente;
    private NodoPagina anterior;

    public NodoPagina(String url, String titulo) {
        this.url = url;
        this.titulo = titulo;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public NodoPagina getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoPagina siguiente) {
        this.siguiente = siguiente;
    }

    public NodoPagina getAnterior() {
        return anterior;
    }

    public void setAnterior(NodoPagina anterior) {
        this.anterior = anterior;
    }
}

