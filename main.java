
int pointer = 0; 
void main(){
    String nome[] = new String[20];
    float nota[] = new float[20];
    String aux = "";
    IO.println("--- Sistema de Notas ---\n--- Feito por: Hyago ---");

    while(!aux.equals("4")){
        IO.println("=== MENU PRINCIPAL: GESTÃO DE TURMA ===");
        aux = IO.readln("1 - Cadastrar Alunos e Médias\n2 - Exibir Lista de Alunos e Notas\n3 - Buscar Aluno\n4 - Sair\nEscolha uma opção: ");
        if(aux.equals("1"))
            cadastrarAlunos(nome, nota);
        if(aux.equals("2"))
            listarAlunos(nome,nota);
        if(aux.equals("3")){
            aux = IO.readln("Coloque o nome do aluno: ");
            int i = pesquisarAluno(nome, aux);
            if(i != -1){
                IO.println("nome: "+nome[i]+" nota: "+nota[i]+" "+checkSituacao(nota[i]));
            }else{
                IO.println("Nenhum aluno encontrado");
            }
        }
    }
}

void cadastrarAlunos(String nome[], float nota[]){
    boolean teste = true;
    while (teste && pointer < 20) {
        while(teste){
            teste = false;
            String aux = IO.readln("Coloque o nome do aluno:");
            if(aux.trim().isEmpty()){
                teste = true;
                IO.println("Nome não pode ser vazio");
            }
            for (int i = 0; i < pointer; i++) {
                if(nome[i].equals(aux)){
                    teste = true;
                    IO.println("Error nome ja cadastrado");
                    break;
                }
            }
            if(!teste){
                nome[pointer] = aux;
            }
        }
        teste = true;
        while(teste){
            teste = false;
            float aux = Float.parseFloat(IO.readln("Coloque a media do aluno:"));
            if(aux > 10 || aux < 0.0){
                IO.println("Nota Invalida, tente novamente");
                teste = true;
            }
            if(!teste){
                nota[pointer] = aux;
            }
        }
        pointer++;

        if(pointer < 20){
            String i = IO.readln("Continuar Y-sim, N-não: ").toLowerCase();
            if(i.contains("y"))
                teste = true;
        }else{
            IO.println("Atingiu limite maximo saindo...");
        }
    }
    ordenar(nome, nota);
}

void listarAlunos(String nome[], float nota[]){
    for (int i = 0; i < pointer; i++) {
            IO.println("nome: "+nome[i]+" nota: "+nota[i]+" Situacao: "+checkSituacao(nota[i]));
    }
}

int pesquisarAluno(String nome[], String prompt) {
    int i = 0;
    int f = pointer - 1;
    while (i <= f) {
        int m = (i+f)/2;
        int c = nome[m].compareToIgnoreCase(prompt);
        if (c == 0) {
            return m; 
        } else if (c < 0) {
            i = m + 1;  
        } else {
            f = m - 1; 
        }
    }

    return -1;
}

void ordenar(String nome[], float nota[]){
    String auxNome = "";
    float auxNota = 0;
    for (int i = 0; i < pointer; i++) {
        for (int j = i+1; j < pointer; j++) {
            if(nome[i].compareToIgnoreCase(nome[j]) > 0){
                auxNome = nome[i];
                auxNota = nota[i];
                nota[i] = nota[j];
                nome[i] = nome[j];
                nome[j] = auxNome;
                nota[j] = auxNota;
            }
        }
    }
}

String checkSituacao(float nota){
    if(nota >= 7)
        return "Aprovado";
    return "Reprovado";
}