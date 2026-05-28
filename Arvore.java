public class Arvore {
    private No raiz;

    public Arvore() {
        this.raiz = null;
    }

    public No getRaiz() {
        return raiz;
    }

    public void inserirNo(Musica musica) {
        No novoNo = new No(musica);
        raiz = inserirNo(raiz, novoNo);
    }

    private No inserirNo(No atual, No novoNo) {
        if(atual == null) {
            return novoNo;
        }
        
        if (novoNo.getMusica().getId() < atual.getMusica().getId()) {
            atual.setEsq(inserirNo(atual.getEsq(), novoNo));
        } else {
            atual.setDir(inserirNo(atual.getDir(), novoNo));
        }
        return atual;
    }

    public No buscarNo(int id) {
        return buscarNo(raiz, id);
    }

    private No buscarNo(No atual, int id) {
        if (atual == null || atual.getMusica().getId() == id) {
            return atual;
        }
        if (id < atual.getMusica().getId()) {
            return buscarNo(atual.getEsq(), id);
        } else {
            return buscarNo(atual.getDir(), id);
        }
    }

    public No removerNo(int id) {
        raiz = removerNo(raiz, id);
        return raiz;
    }

    private No removerNo(No atual, int id) {
        if (atual == null) {
            return null;
        }
        if (id < atual.getMusica().getId()) {
            atual.setEsq(removerNo(atual.getEsq(), id));
        } else if (id > atual.getMusica().getId()) {
            atual.setDir(removerNo(atual.getDir(), id));
        } else {
            if (atual.getEsq() == null) {
                return atual.getDir();
            } else if (atual.getDir() == null) {
                return atual.getEsq();
            }
            No temp = encontrarMinimo(atual.getDir());
            atual.setMusica(temp.getMusica());
            atual.setDir(removerNo(atual.getDir(), temp.getMusica().getId()));
        }
        return atual;
    }

    private No encontrarMinimo(No atual) {
        while (atual.getEsq() != null) {
            atual = atual.getEsq();
        }
        return atual;
    }

    public void exibirArvore() {
        exibirArvore(raiz, 0);
    }

    private void exibirArvore(No atual, int nivel) {
        if (atual != null) {
            exibirArvore(atual.getDir(), nivel + 1);
            System.out.println(" ".repeat(nivel * 4) + "ID: " + atual.getMusica().getId() + ", Nome: " + atual.getMusica().getTitulo());
            exibirArvore(atual.getEsq(), nivel + 1);
        }
    }
}