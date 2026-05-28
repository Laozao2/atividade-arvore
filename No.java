public class No {
    private Musica musica;
    private No esq;
    private No dir;

    public No(Musica musica) {
        this.musica = musica;
        this.esq = null;
        this.dir = null;
    }

    public Musica getMusica() {
        return musica;
    }

    public No getEsq() {
        return esq;
    }

    public No getDir() {
        return dir;
    }

    public void setMusica(Musica musica) {
        this.musica = musica;
    }

    public void setEsq(No esq) {
        this.esq = esq;
    }

    public void setDir(No dir) {
        this.dir = dir;
    }
}
