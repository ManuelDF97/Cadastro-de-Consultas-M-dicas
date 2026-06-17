/**
Crie uma classe Application que deverá ter o método main com as seguintes funcionalidades que deverão acionar o(s) métodos adequados para a realização 
da operação escolhida.
1 – Incluir consulta
2 – Remover consulta
3 – Mostrar consultas
4 – Consultas de um médico
5 – Data da consulta de um paciente
6 – Consultas por data
7 – Valor das consultas por especialidade médica
8 – Alterar médico da consulta
9 – Consulta com o menor valor cobrado
10 – Sair do programa
 */
import java.util.Scanner;
public class Application
{
    public static void main (String args[]){
        Scanner input = new Scanner(System.in);
        Agenda agenda = new Agenda();
        int menu;
        int CRM;
        String nomeMedico;
        String especialidade;
        int codigo;
        String nomePaciente;
        int dia;
        int mes;
        int ano;
        int nro;
        Double valor;
        do{
            System.out.println("1 – Incluir consulta\n2 – Remover consulta\n3 – Mostrar consultas\n4 – Consultas de um médico\n5 – Data da consulta de um paciente\n6 – Consultas por data\n7 – Valor das consultas por especialidade médica\n8 – Alterar médico da consulta\n9 – Consulta com o menor valor cobrado\n10 – Sair do programa");
            menu = input.nextInt();
            switch(menu){
                case 1:
                    System.out.println("Insira o CRM do médico: ");
                    CRM = input.nextInt();
                    System.out.println("Insira o nome do médico: ");
                    nomeMedico = input.next();
                    System.out.println("Insira a especialidade do médico: ");
                    especialidade = input.next();
                    System.out.println("Insira o código do paciente: ");
                    codigo = input.nextInt();
                    System.out.println("Insira o nome do paciente: ");
                    nomePaciente = input.next();
                    System.out.println("Insira o dia da consulta: ");
                    dia = input.nextInt();
                    System.out.println("Insira o mês da consulta: ");
                    mes = input.nextInt();
                    System.out.println("Insira o ano da consulta: ");
                    ano = input.nextInt();
                    System.out.println("Insira o número da consulta: ");
                    nro = input.nextInt();
                    System.out.println("Insira o valor da consulta: ");
                    valor = input.nextDouble();
                    Medico m1 = new Medico(CRM, nomeMedico, especialidade);               
                    Paciente p1 = new Paciente(codigo, nomePaciente);
                    Data d1 = new Data(dia, mes, ano);                   
                    Consulta c1 = new Consulta(nro, d1, m1, p1, valor);
                    if(agenda.adicionarConsulta(c1)){
                        System.out.println("Consulta adcionada");
                    }
                    else{
                        System.out.println("Consulta não adcionada");
                    }
                    break;
                case 2:
                    System.out.println("Insira o número da consulta: ");
                    nro = input.nextInt();
                    if(agenda.removerConsulta(nro)){
                        System.out.println("Consulta removida");
                    }
                    else{
                        System.out.println("Consulta não removida");
                    }
                    break;
                case 3:
                    System.out.println("Insira o número da consulta: ");
                    nro = input.nextInt();
                    System.out.println(agenda.buscarConsultaPorNro(nro));
                    break;
                case 4:
                    System.out.println("Insira o nome do médico: ");
                    nomeMedico = input.next();
                    if(agenda.buscarConsultaMedico(nomeMedico).length == 0){
                        System.out.println("Não há consulta registrada com o médico: " + nomeMedico);
                    }
                    else{
                        for(int i = 0; i <agenda.buscarConsultaMedico(nomeMedico).length; i++){
                            System.out.println(agenda.buscarConsultaMedico(nomeMedico)[i]);
                        }
                    }
                    break;
                case 5:
                    System.out.println("Insira o código do paciente: ");
                    codigo = input.nextInt();
                    if(agenda.buscarConsultaPaciente(codigo) == null){
                        System.out.println("Não há consulta com este código");
                    }
                    else{
                        System.out.println(agenda.buscarConsultaPaciente(codigo));
                    }
                    break;
                case 6:
                    System.out.println("Insira o dia: ");
                    dia = input.nextInt();
                    System.out.println("Insira o mês: ");
                    mes = input.nextInt();
                    System.out.println("Insira o ano: ");
                    ano = input.nextInt();
                    if(agenda.buscarConsultaData(dia, mes, ano).length == 0){
                        System.out.println("Não há consultas nesta data");
                    }
                    else{
                        for(int i = 0; i < agenda.buscarConsultaData(dia, mes, ano).length; i++){
                            System.out.println(agenda.buscarConsultaData(dia, mes, ano)[i]);
                        }
                    }
                    break;
                case 7:
                    System.out.println("Insira a especialidade: ");
                    especialidade = input.next();
                    if(agenda.buscarValorConsultasPorEspecialidadeMedica(especialidade) == 0){
                        System.out.println("Não há consultas com esta especialidade");
                    }
                    else{
                        System.out.println("Valor total das consultas da especialidade: " + agenda.buscarValorConsultasPorEspecialidadeMedica(especialidade));
                    }
                    break;
                case 8:
                    System.out.println("Insira o número da consulta: ");
                    nro = input.nextInt();
                    System.out.println("Insira o CRM do médico: ");
                    CRM = input.nextInt();
                    System.out.println("Insira o nome do médico: ");
                    nomeMedico = input.next();
                    System.out.println("Insira a especialidade do médico: ");
                    especialidade = input.next();
                    Medico m2 = new Medico(CRM, nomeMedico, especialidade);
                    if(agenda.alterarMedico(nro, m2)){
                        System.out.println("Médico da consulta alterado");
                    }
                    else{
                        System.out.println("Médico da consulta não alterado");
                    }
                    break;
                case 9:
                    System.out.println(agenda.buscarConsultaMaisBarata());
                    break;
            }
        }while(menu != 10); 
    }
}