import java.awt.*;
import javax.swing.*;

public class TelaBiblioteca extends JFrame {
    private Biblioteca biblioteca;
    private GerenciadorUsuarios gerenciadorUsuarios;
    private GerenciadorEmprestimos gerenciadorEmprestimos;

    // Componentes - Aba Livros
    private JTextField txtCodigoLivro;
    private JTextField txtTituloLivro;
    private JTextField txtAutorLivro;
    private JTextField txtAnoLivro;
    private JTextArea areaLivros;
    private JTextField txtPesquisa;
    private JLabel lblTotalLivros;

    // Componentes - Aba Usuários
    private JTextField txtIdUsuario;
    private JTextField txtNomeUsuario;
    private JTextField txtEmailUsuario;
    private JTextField txtTelefoneUsuario;
    private JTextArea areaUsuarios;
    private JLabel lblTotalUsuarios;

    // Componentes - Aba Empréstimos
    private JTextField txtIdEmprestimo;
    private JComboBox<String> comboUsuariosEmprestimo;
    private JComboBox<String> comboLivrosEmprestimo;
    private JTextArea areaEmprestimos;
    private JTextArea areaRelatorio;
    private JLabel lblTotalEmprestimos;

    public TelaBiblioteca() {
        biblioteca = new Biblioteca();
        gerenciadorUsuarios = new GerenciadorUsuarios();
        gerenciadorEmprestimos = new GerenciadorEmprestimos();

        setTitle("Sistema Gerencial de Biblioteca");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane abas = new JTabbedPane();

        // Aba de Livros
        abas.addTab("Livros", criarAbaLivros());

        // Aba de Usuários
        abas.addTab("Usuários", criarAbaUsuarios());

        // Aba de Empréstimos
        abas.addTab("Empréstimos", criarAbaEmprestimos());

        // Aba de Relatórios
        abas.addTab("Relatórios", criarAbaRelatorios());

        add(abas);
    }

    private JPanel criarAbaLivros() {
        JPanel painel = new JPanel(new BorderLayout());

        // Painel de entrada
        JPanel painelEntrada = new JPanel(new GridLayout(5, 2, 10, 10));
        painelEntrada.setBorder(BorderFactory.createTitledBorder("Cadastro de Livros"));

        painelEntrada.add(new JLabel("Código:"));
        txtCodigoLivro = new JTextField();
        painelEntrada.add(txtCodigoLivro);

        painelEntrada.add(new JLabel("Título:"));
        txtTituloLivro = new JTextField();
        painelEntrada.add(txtTituloLivro);

        painelEntrada.add(new JLabel("Autor:"));
        txtAutorLivro = new JTextField();
        painelEntrada.add(txtAutorLivro);

        painelEntrada.add(new JLabel("Ano:"));
        txtAnoLivro = new JTextField();
        painelEntrada.add(txtAnoLivro);

        JButton btnCadastrar = new JButton("Cadastrar Livro");
        JButton btnLimpar = new JButton("Limpar Formulário");
        painelEntrada.add(btnCadastrar);
        painelEntrada.add(btnLimpar);

        btnCadastrar.addActionListener(e -> cadastrarLivro());
        btnLimpar.addActionListener(e -> limparCamposLivro());

        // Painel de pesquisa
        JPanel painelPesquisa = new JPanel(new FlowLayout());
        painelPesquisa.setBorder(BorderFactory.createTitledBorder("Pesquisa e Listagem"));

        painelPesquisa.add(new JLabel("Pesquisar por Título:"));
        txtPesquisa = new JTextField(20);
        painelPesquisa.add(txtPesquisa);

        JButton btnPesquisar = new JButton("Pesquisar");
        JButton btnListarTodos = new JButton("Listar Todos");
        JButton btnRemover = new JButton("Remover Livro");

        painelPesquisa.add(btnPesquisar);
        painelPesquisa.add(btnListarTodos);
        painelPesquisa.add(btnRemover);

        btnPesquisar.addActionListener(e -> pesquisarLivros());
        btnListarTodos.addActionListener(e -> listarTodosLivros());
        btnRemover.addActionListener(e -> removerLivro());

        // Painel de informações
        JPanel painelInfo = new JPanel(new FlowLayout());
        painelInfo.add(new JLabel("Total de Livros: "));
        lblTotalLivros = new JLabel("0");
        painelInfo.add(lblTotalLivros);

        // Área de texto
        areaLivros = new JTextArea();
        areaLivros.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaLivros);

        // Montar painel
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.add(painelEntrada, BorderLayout.NORTH);
        painelTopo.add(painelPesquisa, BorderLayout.SOUTH);

        painel.add(painelTopo, BorderLayout.NORTH);
        painel.add(scroll, BorderLayout.CENTER);
        painel.add(painelInfo, BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarAbaUsuarios() {
        JPanel painel = new JPanel(new BorderLayout());

        // Painel de entrada
        JPanel painelEntrada = new JPanel(new GridLayout(5, 2, 10, 10));
        painelEntrada.setBorder(BorderFactory.createTitledBorder("Cadastro de Usuários"));

        painelEntrada.add(new JLabel("ID:"));
        txtIdUsuario = new JTextField();
        painelEntrada.add(txtIdUsuario);

        painelEntrada.add(new JLabel("Nome:"));
        txtNomeUsuario = new JTextField();
        painelEntrada.add(txtNomeUsuario);

        painelEntrada.add(new JLabel("Email:"));
        txtEmailUsuario = new JTextField();
        painelEntrada.add(txtEmailUsuario);

        painelEntrada.add(new JLabel("Telefone:"));
        txtTelefoneUsuario = new JTextField();
        painelEntrada.add(txtTelefoneUsuario);

        JButton btnCadastrarUsuario = new JButton("Cadastrar Usuário");
        JButton btnLimparUsuario = new JButton("Limpar Formulário");
        painelEntrada.add(btnCadastrarUsuario);
        painelEntrada.add(btnLimparUsuario);

        btnCadastrarUsuario.addActionListener(e -> cadastrarUsuario());
        btnLimparUsuario.addActionListener(e -> limparCamposUsuario());

        // Painel de ações
        JPanel painelAcoes = new JPanel(new FlowLayout());
        JButton btnListarUsuarios = new JButton("Listar Usuários");
        JButton btnRemoverUsuario = new JButton("Remover Usuário");

        painelAcoes.add(btnListarUsuarios);
        painelAcoes.add(btnRemoverUsuario);

        btnListarUsuarios.addActionListener(e -> listarUsuarios());
        btnRemoverUsuario.addActionListener(e -> removerUsuario());

        // Painel de informações
        JPanel painelInfo = new JPanel(new FlowLayout());
        painelInfo.add(new JLabel("Total de Usuários: "));
        lblTotalUsuarios = new JLabel("0");
        painelInfo.add(lblTotalUsuarios);

        // Área de texto
        areaUsuarios = new JTextArea();
        areaUsuarios.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaUsuarios);

        // Montar painel
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.add(painelEntrada, BorderLayout.NORTH);
        painelTopo.add(painelAcoes, BorderLayout.SOUTH);

        painel.add(painelTopo, BorderLayout.NORTH);
        painel.add(scroll, BorderLayout.CENTER);
        painel.add(painelInfo, BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarAbaEmprestimos() {
        JPanel painel = new JPanel(new BorderLayout());

        // Painel de entrada
        JPanel painelEntrada = new JPanel(new GridLayout(4, 2, 10, 10));
        painelEntrada.setBorder(BorderFactory.createTitledBorder("Novo Empréstimo"));

        painelEntrada.add(new JLabel("Selecione o Usuário:"));
        comboUsuariosEmprestimo = new JComboBox<>();
        painelEntrada.add(comboUsuariosEmprestimo);

        painelEntrada.add(new JLabel("Selecione o Livro:"));
        comboLivrosEmprestimo = new JComboBox<>();
        painelEntrada.add(comboLivrosEmprestimo);

        painelEntrada.add(new JLabel("ID do Empréstimo para Devolução:"));
        txtIdEmprestimo = new JTextField();
        painelEntrada.add(txtIdEmprestimo);

        JButton btnCriarEmprestimo = new JButton("Criar Empréstimo");
        JButton btnDevolverLivro = new JButton("Devolver Livro");

        painelEntrada.add(btnCriarEmprestimo);
        painelEntrada.add(btnDevolverLivro);

        btnCriarEmprestimo.addActionListener(e -> criarEmprestimo());
        btnDevolverLivro.addActionListener(e -> devolverLivro());

        // Painel de ações
        JPanel painelAcoes = new JPanel(new FlowLayout());
        JButton btnListarEmprestimos = new JButton("Listar Empréstimos Ativos");
        JButton btnAtualizarCombos = new JButton("Atualizar Listas");

        painelAcoes.add(btnListarEmprestimos);
        painelAcoes.add(btnAtualizarCombos);

        btnListarEmprestimos.addActionListener(e -> listarEmprestimosAtivos());
        btnAtualizarCombos.addActionListener(e -> atualizarCombos());

        // Painel de informações
        JPanel painelInfo = new JPanel(new FlowLayout());
        painelInfo.add(new JLabel("Total de Empréstimos Ativos: "));
        lblTotalEmprestimos = new JLabel("0");
        painelInfo.add(lblTotalEmprestimos);

        // Área de texto
        areaEmprestimos = new JTextArea();
        areaEmprestimos.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaEmprestimos);

        // Montar painel
        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.add(painelEntrada, BorderLayout.NORTH);
        painelTopo.add(painelAcoes, BorderLayout.SOUTH);

        painel.add(painelTopo, BorderLayout.NORTH);
        painel.add(scroll, BorderLayout.CENTER);
        painel.add(painelInfo, BorderLayout.SOUTH);

        return painel;
    }

    private JPanel criarAbaRelatorios() {
        JPanel painel = new JPanel(new BorderLayout());

        JPanel painelBotoes = new JPanel(new FlowLayout());
        painelBotoes.setBorder(BorderFactory.createTitledBorder("Relatórios"));

        JButton btnRelatorioLivros = new JButton("Relatório de Livros Disponíveis");
        JButton btnRelatorioCadastros = new JButton("Relatório de Cadastros");
        JButton btnRelatorioHistorico = new JButton("Histórico de Empréstimos");

        painelBotoes.add(btnRelatorioLivros);
        painelBotoes.add(btnRelatorioCadastros);
        painelBotoes.add(btnRelatorioHistorico);

        btnRelatorioLivros.addActionListener(e -> relatorioLivrosDisponiveis());
        btnRelatorioCadastros.addActionListener(e -> relatorioCadastros());
        btnRelatorioHistorico.addActionListener(e -> relatorioHistoricoEmprestimos());

        areaRelatorio = new JTextArea();
        areaRelatorio.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaRelatorio);

        painel.add(painelBotoes, BorderLayout.NORTH);
        painel.add(scroll, BorderLayout.CENTER);

        return painel;
    }

    // ====== Métodos - Livros ======
    private void cadastrarLivro() {
        try {
            int codigo = Integer.parseInt(txtCodigoLivro.getText());
            String titulo = txtTituloLivro.getText();
            String autor = txtAutorLivro.getText();
            int ano = Integer.parseInt(txtAnoLivro.getText());

            if (titulo.isEmpty() || autor.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
                return;
            }

            Livro livro = new Livro(codigo, titulo, autor, ano);
            biblioteca.adicionarLivro(livro);

            JOptionPane.showMessageDialog(this, "Livro cadastrado com sucesso!");
            limparCamposLivro();
            atualizarCombos();
            listarTodosLivros();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Código e Ano devem ser números!");
        }
    }

    private void limparCamposLivro() {
        txtCodigoLivro.setText("");
        txtTituloLivro.setText("");
        txtAutorLivro.setText("");
        txtAnoLivro.setText("");
    }

    private void pesquisarLivros() {
        String titulo = txtPesquisa.getText();
        if (titulo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite um título para pesquisar!");
            return;
        }

        areaLivros.setText("");
        var livrosEncontrados = biblioteca.pesquisarPorTitulo(titulo);

        if (livrosEncontrados.isEmpty()) {
            areaLivros.setText("Nenhum livro encontrado com o título: " + titulo);
        } else {
            for (Livro livro : livrosEncontrados) {
                areaLivros.append(livro + "\n");
            }
        }
        lblTotalLivros.setText(String.valueOf(livrosEncontrados.size()));
    }

    private void listarTodosLivros() {
        areaLivros.setText("");
        var livros = biblioteca.getLivros();

        if (livros.isEmpty()) {
            areaLivros.setText("Nenhum livro cadastrado.");
        } else {
            for (Livro livro : livros) {
                areaLivros.append(livro + "\n");
            }
        }
        lblTotalLivros.setText(String.valueOf(biblioteca.getTotalLivros()));
    }

    private void removerLivro() {
        String codigo = JOptionPane.showInputDialog(this, "Digite o código do livro a remover:");
        if (codigo != null && !codigo.isEmpty()) {
            try {
                int codigoLivro = Integer.parseInt(codigo);
                biblioteca.removerLivro(codigoLivro);
                JOptionPane.showMessageDialog(this, "Livro removido com sucesso!");
                atualizarCombos();
                listarTodosLivros();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Código deve ser um número!");
            }
        }
    }

    // ====== Métodos - Usuários ======
    private void cadastrarUsuario() {
        try {
            int id = Integer.parseInt(txtIdUsuario.getText());
            String nome = txtNomeUsuario.getText();
            String email = txtEmailUsuario.getText();
            String telefone = txtTelefoneUsuario.getText();

            if (nome.isEmpty() || email.isEmpty() || telefone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
                return;
            }

            Usuario usuario = new Usuario(id, nome, email, telefone);
            gerenciadorUsuarios.adicionarUsuario(usuario);

            JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
            limparCamposUsuario();
            atualizarCombos();
            listarUsuarios();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID deve ser um número!");
        }
    }

    private void limparCamposUsuario() {
        txtIdUsuario.setText("");
        txtNomeUsuario.setText("");
        txtEmailUsuario.setText("");
        txtTelefoneUsuario.setText("");
    }

    private void listarUsuarios() {
        areaUsuarios.setText("");
        var usuarios = gerenciadorUsuarios.getUsuarios();

        if (usuarios.isEmpty()) {
            areaUsuarios.setText("Nenhum usuário cadastrado.");
        } else {
            for (Usuario usuario : usuarios) {
                areaUsuarios.append(usuario + "\n");
            }
        }
        lblTotalUsuarios.setText(String.valueOf(gerenciadorUsuarios.getTotalUsuarios()));
    }

    private void removerUsuario() {
        String id = JOptionPane.showInputDialog(this, "Digite o ID do usuário a remover:");
        if (id != null && !id.isEmpty()) {
            try {
                int idUsuario = Integer.parseInt(id);
                gerenciadorUsuarios.removerUsuario(idUsuario);
                JOptionPane.showMessageDialog(this, "Usuário removido com sucesso!");
                atualizarCombos();
                listarUsuarios();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID deve ser um número!");
            }
        }
    }

    // ====== Métodos - Empréstimos ======
    private void criarEmprestimo() {
        if (comboUsuariosEmprestimo.getItemCount() == 0 || comboLivrosEmprestimo.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, "Cadastre usuários e livros primeiro!");
            return;
        }

        try {
            String usuarioSelecionado = (String) comboUsuariosEmprestimo.getSelectedItem();
            String livroSelecionado = (String) comboLivrosEmprestimo.getSelectedItem();

            int idUsuario = Integer.parseInt(usuarioSelecionado.split(" - ")[0]);
            int codigoLivro = Integer.parseInt(livroSelecionado.split(" - ")[0]);

            Usuario usuario = gerenciadorUsuarios.buscarPorId(idUsuario);
            Livro livro = biblioteca.buscarPorCodigo(codigoLivro);

            if (usuario != null && livro != null && livro.isDisponivel()) {
                gerenciadorEmprestimos.criarEmprestimo(usuario, livro);
                JOptionPane.showMessageDialog(this, "Empréstimo realizado com sucesso!");
                atualizarCombos();
                listarEmprestimosAtivos();
            } else {
                JOptionPane.showMessageDialog(this, "Livro não disponível!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao criar empréstimo!");
        }
    }

    private void devolverLivro() {
        String id = txtIdEmprestimo.getText();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o ID do empréstimo!");
            return;
        }

        try {
            int idEmprestimo = Integer.parseInt(id);
            gerenciadorEmprestimos.devolverEmprestimo(idEmprestimo);
            JOptionPane.showMessageDialog(this, "Livro devolvido com sucesso!");
            txtIdEmprestimo.setText("");
            atualizarCombos();
            listarEmprestimosAtivos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID deve ser um número!");
        }
    }

    private void listarEmprestimosAtivos() {
        areaEmprestimos.setText("");
        var emprestimos = gerenciadorEmprestimos.getEmprestimosAtivos();

        if (emprestimos.isEmpty()) {
            areaEmprestimos.setText("Nenhum empréstimo ativo.");
        } else {
            for (Emprestimo emprestimo : emprestimos) {
                areaEmprestimos.append(emprestimo + "\n\n");
            }
        }
        lblTotalEmprestimos.setText(String.valueOf(emprestimos.size()));
    }

    private void atualizarCombos() {
        // Atualizar combo de usuários
        comboUsuariosEmprestimo.removeAllItems();
        for (Usuario usuario : gerenciadorUsuarios.getUsuarios()) {
            comboUsuariosEmprestimo.addItem(usuario.getId() + " - " + usuario.getNome());
        }

        // Atualizar combo de livros disponíveis
        comboLivrosEmprestimo.removeAllItems();
        for (Livro livro : biblioteca.getLivros()) {
            if (livro.isDisponivel()) {
                comboLivrosEmprestimo.addItem(livro.getCodigo() + " - " + livro.getTitulo());
            }
        }
    }

    // ====== Métodos - Relatórios ======
    private void relatorioLivrosDisponiveis() {
        areaRelatorio.setText("");
        areaRelatorio.append("=== RELATÓRIO DE LIVROS DISPONÍVEIS ===\n\n");

        var livros = biblioteca.getLivros();
        int disponivel = 0;
        int emprestado = 0;

        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                areaRelatorio.append(livro + "\n");
                disponivel++;
            } else {
                emprestado++;
            }
        }

        areaRelatorio.append("\n--- RESUMO ---\n");
        areaRelatorio.append("Total de Livros: " + biblioteca.getTotalLivros() + "\n");
        areaRelatorio.append("Disponíveis: " + disponivel + "\n");
        areaRelatorio.append("Emprestados: " + emprestado + "\n");
    }

    private void relatorioCadastros() {
        areaRelatorio.setText("");
        areaRelatorio.append("=== RELATÓRIO DE CADASTROS ===\n\n");

        areaRelatorio.append("--- LIVROS ---\n");
        areaRelatorio.append("Total de Livros: " + biblioteca.getTotalLivros() + "\n\n");

        areaRelatorio.append("--- USUÁRIOS ---\n");
        areaRelatorio.append("Total de Usuários: " + gerenciadorUsuarios.getTotalUsuarios() + "\n\n");

        areaRelatorio.append("--- EMPRÉSTIMOS ---\n");
        areaRelatorio.append("Total de Empréstimos (Histórico): " + gerenciadorEmprestimos.getTodosEmprestimos().size() + "\n");
        areaRelatorio.append("Empréstimos Ativos: " + gerenciadorEmprestimos.getEmprestimosAtivos().size() + "\n");
    }

    private void relatorioHistoricoEmprestimos() {
        areaRelatorio.setText("");
        areaRelatorio.append("=== HISTÓRICO DE EMPRÉSTIMOS ===\n\n");

        var emprestimos = gerenciadorEmprestimos.getTodosEmprestimos();

        if (emprestimos.isEmpty()) {
            areaRelatorio.setText("Nenhum empréstimo registrado.");
            return;
        }

        for (Emprestimo emprestimo : emprestimos) {
            areaRelatorio.append(emprestimo + "\n\n");
        }
    }
}
