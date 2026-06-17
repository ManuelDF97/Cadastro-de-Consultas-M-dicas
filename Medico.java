
public class Medico
{
    private int crm;
    private String nome;
    private String especialidade;

    public Medico(int crm, String nome, String espec)
    {
        this.crm = crm;
        this.nome = nome;
        this.especialidade = espec;
    }
    public int getCrm()
    {
        return this.crm;
    }
    public String getNome()
    {
        return this.nome;
    }
    public String getEspecialidade()
    {
        return this.especialidade;
    }
    public void setCrm(int crm){
        this.crm = crm;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public void setEspecialidade(String espec){
        this.especialidade = espec;
    }
    public String toString(){
        return "CRM: "+this.crm+", Nome: "+this.nome+", Especialidade: "+this.especialidade;
    }
}
