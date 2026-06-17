public class Data
{
    private int dia;
    private int mes;
    private int ano;
    private boolean valido;


    public Data(int dia, int mes, int ano)
    {
        valido = validacao(dia, mes, ano);
        if(valido){
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
        }
        else{
            this.dia = 0;
            this.mes = 0;
            this.ano = 0;
        }
    }
    
    public void setDia(int dia){
        this.dia = dia;
    }
    public void setMes(int mes){
        this.mes = mes;
    }
    public void setAno(int ano){
        this.ano = ano;
    }
    public void setValido(){
        this.valido = validacao(this.dia, this.mes, this.ano);
    }
    
    public int getDia(){
        return this.dia;
    }
    public int getMes(){
        return this.mes;
    }
    public int getAno(){
        return this.ano;
    }
    public boolean getValido(){
        return this.valido;
    }
    
    public static boolean validacao(int dia, int mes, int ano){
        boolean valido = false;
        int fevereiro = 28;
        if(ehBissexto(ano)){
            fevereiro = 29;
        }
        switch (mes){
            case 1, 3, 5, 7, 8, 10, 12:
                if(dia > 0 && dia <= 31){
                    valido = true; 
                }
                break;
            case 4, 6, 9, 11:
                if(dia > 0 && dia <= 30){
                    valido = true;
                }
                break;
            case 2:
                if(dia > 0 && dia <= fevereiro){
                    valido = true;
                }
        }
        return valido;
    }
    
    public static boolean ehBissexto(int ano)
    {
        if(ano % 4 == 0){
            if(ano % 100 == 0){
                if(ano % 400 == 0){
                    return true;
                }
                else{
                    return false;
                }
            }
            else{
                return true;
            }
        }
        else{
            return false;
        }
    }
    
    public String toString(){
        return this.dia+"/"+this.mes+"/"+this.ano;
    }
}
