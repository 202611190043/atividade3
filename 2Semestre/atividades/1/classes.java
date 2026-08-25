import java.sql.Date;

class livro{
    private int id;
    private String titulo;
    private String autor;
    private int ano;
    private String genero;
    private String editora;
    private int quantidade;

    public livro(String titulo,String autor,int anoPublicacao,String genero,String editora, int quantidade){
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.genero = genero;
        this.ano = anoPublicacao;
        this.quantidade = quantidade;
    }

    public int getAno() {
        return ano;
    }

    public String getAutor() {
        return autor;
    }

    public String getEditora() {
        return editora;
    }

    public String getGenero() {
        return genero;
    }

    public String getTitulo() {
        return titulo;
    } 
    

}

class usuario{
    private String cpf;
    private String nome;
    private String senha;
    private int anoNascimento;
    private int qtdEmprestado;
   
    public usuario(String cpf, String nome,String senha, int anoNascimento){
        this.cpf = cpf;
        this.nome = nome;
        this.senha = senha;
        this.anoNascimento = anoNascimento;
        this.qtdEmprestado = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getQtdEmprestado() {
        return qtdEmprestado;
    }

    public void setQtdEmprestado(int qtdEmprestado) {
        this.qtdEmprestado = qtdEmprestado;
    }

}

class emprestimo{
    private String cpfUsuario;
    private String dataDevolucao;
    private String dataEmprestimo;

    public emprestimo(String cpfUsuario,String dataDevolucao, String dataEmprestimo){
        this.cpfUsuario =cpfUsuario;
        this.dataDevolucao = dataDevolucao;
        this.dataEmprestimo = dataEmprestimo;
    }
}

class fila{
    private int idLivro;
    private String cpf;
    private Date dataR;

    public fila(int idLivro, String cpf, Date dataR){
        this.idLivro = idLivro;
        this.cpf = cpf;
        this.dataR = dataR;
    }
}