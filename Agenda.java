
/**
O gerenciamento das consultas deve ser feito na classe CopyOfCopyOfAgenda que também deve ser criada. Nesta
classe, serão armazenadas as consultas de uma semana de funcionamento. Crie um construtor que
cria a agenda (vetor de objetos) que pode armazenar até 40 consultas. Além do construtor, esta
classe deve ter os seguintes métodos:

adicionarConsulta
removerConsulta
buscarConsultaPorNro
buscarPosicao
buscarConsultaMedico
buscarConsultaPaciente
buscarConsultaData
buscarValorConsultasPorEspecialidadeMedica
alterarMedico
buscarConsultaMaisBarata
mostraAgenda
 */
public class Agenda
{
    private Consulta vetor[];
    private int index;

    public Agenda()
    {
        this.vetor = new Consulta[40];
        this.index = 0;
    }
    
    //insere um objeto consulta no vetor e para isto, recebe o objeto consulta e retorna true se a inserção pode ser realizada
    //ou false se a inserção não foi possível
    public boolean adicionarConsulta(Consulta consulta){
        if(this.index < this.vetor.length){
            this.vetor[this.index] = consulta;
            this.index++;
            return true;
        }
        else{
            return false;
        }
    }
    
    //recebe o nro da consulta e, caso ela exista, remove a consulta da agenda,reorganiza os objetos e retorna true se a remoção
    //foi realizada com sucesso ou false se a remoção não foi possível
    public boolean removerConsulta(int nro){
        int pos = -1;
        boolean excluido = false;
        for (int i = 0; i < this.index; i++){
            if (this.vetor[i].getNro() == nro){
                pos = i;
                for (int j = pos; j < this.vetor.length-1; j++){
                    Consulta aux = this.vetor[j+1];
                    this.vetor[j] = aux;
                }
                this.vetor[this.vetor.length-1] = null;
                excluido = true;
                this.index--;
                break;
            }
        }
        return excluido;
    }
    
    //recebe o número da consulta e retorna a consulta que possui este número
    public Consulta buscarConsultaPorNro(int nro){
        Consulta resposta = null;
        for (int i = 0; i < this.index; i++){
            if (this.vetor[i].getNro() == nro){
                resposta = this.vetor[i];
            }
        }
        return resposta;
    }
    
    //recebe a consulta e retorna a posição do vetor em que ela está armazenada. Caso não esteja armazenada, retorna o valor -1
    public int buscarPosicao(int nro){
        int resposta = -1;
        for (int i = 0; i < this.index; i++){
            if (this.vetor[i].getNro() == nro){
                resposta = i;
            }
        }
        return resposta;
    }
    
    //recebe o nome do médico e retorna um vetor com as consultas que este médico tem agendadas – considere as consultas 
    //do primeiro médico encontrado com o nome passado como parâmetro
    public Consulta[] buscarConsultaMedico(String medico){
        int tam = 0;
        for (int i = 0; i < this.index; i++){
            if (this.vetor[i].getMedico().getNome().equals(medico)){
                tam++;
            }
        }
        //System.out.println(tam);
        Consulta consultasMedico[] = new Consulta[tam];
        int pos = 0;
        for (int i = 0; i < this.index; i++){
            if (this.vetor[i].getMedico().getNome().equals(medico)){
                //System.out.println(pos);
                consultasMedico[pos] = this.vetor[i];
                pos++;
            }
        }
        //mostraVetorConsultas(consultasMedico);
        return consultasMedico;
    }
    
    //recebe o código do paciente e retorna a data da primeira consulta agendada
    public Data buscarConsultaPaciente(int codigo){
        Data retorno = null;
        for (int i = 0; i < this.index; i++){
            if (this.vetor[i].getPaciente().getCodigo() == codigo){
                retorno = this.vetor[i].getData();
                break;
            }
        }
        return retorno;
    }
    
    //recebe o dia, mês e ano a ser consultado e retorna um vetor com as consultas da data
    public Consulta[] buscarConsultaData(int dia, int mes, int ano){
        int tam = 0;
        for (int i = 0; i < this.index; i++){
            if (this.vetor[i].getData().getDia() == dia && this.vetor[i].getData().getMes() == mes && this.vetor[i].getData().getAno() == ano){
                tam++;
            }
        }
        
        Consulta consultasNaData[] = new Consulta[tam];
        int pos = 0;
        for (int i = 0; i < this.index; i++){
            if (this.vetor[i].getData().getDia() == dia && this.vetor[i].getData().getMes() == mes && this.vetor[i].getData().getAno() == ano){
                consultasNaData[pos] = this.vetor[i];
                pos++;
            }
        }
        return consultasNaData;
    }
    
    //recebe uma especialidade e retorna o valor total das consultas realizadas por médicos desta especialidade
    public double buscarValorConsultasPorEspecialidadeMedica(String espec){
        double soma = 0;
        for (int i = 0; i < this.index; i++){
            if (this.vetor[i].getMedico().getEspecialidade().equals(espec)){
                soma += this.vetor[i].getValor();
            }
        }
        return soma;
    }
    
    //recebe o nro da consulta e o novo médico, substitui o antigo médico pelo novo passado por parâmetro
    public boolean alterarMedico(int nro, Medico novo_medico){
        boolean resposta = false;
        for (int i = 0; i < this.index; i++){
            if (this.vetor[i].getNro() == nro){
                this.vetor[i].setMedico(novo_medico);
                resposta = true;
                break;
            }
        }
        return resposta;
    }
    
    //retorna a consulta que possui o menor valor
    public Consulta buscarConsultaMaisBarata(){
        int menorPos = 0;
        for (int i = 0; i < this.index; i++){
            if (this.vetor[i].getValor() < this.vetor[menorPos].getValor()){
                menorPos = i;
            }
        }
        return this.vetor[menorPos];
    }
    
    //mostra os dados das consultas agendadas
    public void mostraAgenda(){
        for (int i = 0; i <= this.index; i++){
            System.out.println(this.vetor[i]);
        }
    }
    
    //EXTRA: mostra um vetor de consultas qualquer
    public static void mostraVetorConsultas(Consulta[] vetor){
        for (int i = 0; i < vetor.length; i++){
            System.out.println(vetor[i]);
        }
    }
}
