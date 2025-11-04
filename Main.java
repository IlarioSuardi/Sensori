public class Main {
    public static void main(String[] args){
        Registro registro=new Registro(10);

        Sensore s1=new Sensore("192.168.0.1", 45.46, 9.19);
        Sensore s2=new Sensore("192.168.0.2", 45.48, 9.20);
        Sensore s3=new Sensore("192.168.0.3", 45.50, 9.21);

        registro.aggiungiSensore(s1);
        registro.aggiungiSensore(s2);
        registro.aggiungiSensore(s3);
    }
}
