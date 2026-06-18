import java.time.LocalDate;

public class Emprestimo {
    private int id;
    private Usuario usuario;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolvido;
    private boolean ativo;

    public Emprestimo(int id, Usuario usuario, Livro livro) {
        this.id = id;
        this.usuario = usuario;
        this.livro = livro;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucaoPrevista = dataEmprestimo.plusDays(14);
        this.dataDevolvido = null;
        this.ativo = true;
        livro.setDisponivel(false);
    }

    public int getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Livro getLivro() {
        return livro;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    public LocalDate getDataDevolvido() {
        return dataDevolvido;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void devolverLivro() {
        this.dataDevolvido = LocalDate.now();
        this.ativo = false;
        livro.setDisponivel(true);
    }

    @Override
    public String toString() {
        String status = ativo ? "Ativo" : "Devolvido";
        return "ID: " + id + " | Usuário: " + usuario.getNome() + " | Livro: " + livro.getTitulo() 
            + " | Empréstimo: " + dataEmprestimo + " | Devolução Prevista: " + dataDevolucaoPrevista 
            + " | Status: " + status;
    }
}
