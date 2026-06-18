import java.util.ArrayList;

public class GerenciadorEmprestimos {
    private ArrayList<Emprestimo> emprestimos;
    private int proximoId;

    public GerenciadorEmprestimos() {
        emprestimos = new ArrayList<>();
        proximoId = 1;
    }

    public void criarEmprestimo(Usuario usuario, Livro livro) {
        if (livro.isDisponivel()) {
            Emprestimo emprestimo = new Emprestimo(proximoId++, usuario, livro);
            emprestimos.add(emprestimo);
        }
    }

    public void devolverEmprestimo(int emprestimoId) {
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getId() == emprestimoId && emprestimo.isAtivo()) {
                emprestimo.devolverLivro();
                break;
            }
        }
    }

    public ArrayList<Emprestimo> getEmprestimosAtivos() {
        ArrayList<Emprestimo> ativos = new ArrayList<>();
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.isAtivo()) {
                ativos.add(emprestimo);
            }
        }
        return ativos;
    }

    public ArrayList<Emprestimo> getTodosEmprestimos() {
        return emprestimos;
    }

    public ArrayList<Emprestimo> getEmprestimosPorUsuario(int usuarioId) {
        ArrayList<Emprestimo> resultado = new ArrayList<>();
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getUsuario().getId() == usuarioId) {
                resultado.add(emprestimo);
            }
        }
        return resultado;
    }
}
