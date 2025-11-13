package CarrinhoDeCompras;

public class Data implements DataInicio, DataFim {

    int dia;
    int mes;
    int ano;
    String data;


    public Data(String data) {
        String[]dataGeral = data.split("/");
        this.dia =  Integer.parseInt(dataGeral[0]);
        this.mes =  Integer.parseInt(dataGeral[1]);
        this.ano =  Integer.parseInt(dataGeral[2]);
        this.data = data;


    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }


    public void verDataInicio() {
        System.out.println("Data inicio: " +this.data);
    }



    public void verDataFim() {
        System.out.println("Data fim: " + this.data);
    }
    public void dataBrasil(int dia, int mes, int ano) {
        System.out.println("Data EUA:" + this.dia + "/" + this.mes + "/" + this.ano);
    }


    public void dataEua(int mes, int dia, int ano) {
        System.out.println("Data EUA: " + this.mes+ "/" + this.dia + "/" + this.ano);
    }

    public String getFormatoBrasil() {
        return this.dia + "/" + this.mes + "/" + this.ano;
    }

    public String getFormatoEua() {
        return this.mes + "/" + this.dia + "/" + this.ano;
    }

}
