interface Aluno {
    public void CadastroNovoAluno();
    public void AlterarSuaFicha();

} 
interface Exercicio{
    public void CadastroNovoExercicio();
    public String ExercicioAtuais();
}
interface Professor{
    public void CadastroNovoExercicio();
}
interface Treino{
    public void AdicionarNovoTreino();
    public String TreinosAtuais();
    public void RetirarTreino();
}