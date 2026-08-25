class livro{
    private int idlivro;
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
    private int idUsuario;
    private String cpf;
    private String nome;
    private int anoNascimento;
    private int qtdEmprestado;
   
    public usuario(String cpf, String nome, int anoNascimento, int idUsuario){
        this.cpf = cpf;
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.qtdEmprestado = 0;
        this.idUsuario = idUsuario;
    }

    public void EmprestarLivro(){

    }

    public void DevolverLivro(){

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

}

class fila{
    private int idLivro;
    private String cpf;
    private 
}