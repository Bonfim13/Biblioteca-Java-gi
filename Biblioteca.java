import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Livro> livros;

    public Biblioteca() {
        livros = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void removerLivro(int codigo) {
        livros.removeIf(livro -> livro.getCodigo() == codigo);
    }

    public ArrayList<Livro> getLivros() {
        return livros;
    }

    public int getTotalLivros() {
        return livros.size();
    }

    public ArrayList<Livro> pesquisarPorTitulo(String titulo) {
        ArrayList<Livro> resultado = new ArrayList<>();
        for (Livro livro : livros) {
            if (livro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultado.add(livro);
            }
        }
        return resultado;
    }

    public Livro buscarPorCodigo(int codigo) {
        for (Livro livro : livros) {
            if (livro.getCodigo() == codigo) {
                return livro;
            }
        }
        return null;
    }
}
