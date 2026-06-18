import java.util.ArrayList;

public class GerenciadorUsuarios {
    private ArrayList<Usuario> usuarios;

    public GerenciadorUsuarios() {
        usuarios = new ArrayList<>();
    }

    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void removerUsuario(int id) {
        usuarios.removeIf(usuario -> usuario.getId() == id);
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public Usuario buscarPorId(int id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }
        return null;
    }

    public int getTotalUsuarios() {
        return usuarios.size();
    }
}
