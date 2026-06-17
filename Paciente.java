
public class Paciente
{
    private int codigo;
    private String nome;

    public Paciente(int codigo, String nome)
    {
        this.codigo = codigo;
        this.nome = nome;
    }
    public int getCodigo()
    {
        return this.codigo;
    }
    public String getNome()
    {
        return this.nome;
    }
    public void setcodigo(int crm){
        this.codigo = codigo;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public String toString(){
        return "Código: "+this.codigo+", Nome: "+this.nome;
    }
}
