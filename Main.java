import java.util.Calendar;

public class Main {
    public static void main(String[] args){
        Registro registro=new Registro(10);

        Calendar d1 = Calendar.getInstance();
        d1.set(2022, Calendar.JANUARY, 1);
        Calendar d2 = Calendar.getInstance();
        d2.set(2023, Calendar.JANUARY, 1);

        Calendar d3 = Calendar.getInstance();
        d3.set(2021, Calendar.JUNE, 10);
        Calendar d4 = Calendar.getInstance();
        d4.set(2022, Calendar.MAY, 15);

        Calendar d5 = Calendar.getInstance();
        d5.set(2023, Calendar.MARCH, 20);
        Calendar d6 = Calendar.getInstance();
        d6.set(2024, Calendar.JANUARY, 1);

        Sensore s1=new Sensore("192.168.0.1", 45.46, 9.19, d1, d2);
        Sensore s2=new Sensore("192.168.0.2", 45.48, 9.20, d3, d4);
        Sensore s3=new Sensore("192.168.0.3", 45.50, 9.21, d5, d6);

        registro.aggiungiSensore(s1);
        registro.aggiungiSensore(s2);
        registro.aggiungiSensore(s3);

        System.out.println("Tutti i sensori: " + registro.mostraSensori());
        System.out.println("Trova sensore con ip: " + registro.trovaSensore("192.168.0.2"));
        System.out.println("Trova sensori con batteria da sostituire: " + registro.trovaSensoriBatteriaVecchia());
        System.out.println("Trova sensori in area: " + registro.trovaSensoriArea(45.45,45.49,9.18,9.22));
        System.out.println("Rimuovi sensore con ip: " + registro.rimuoviSensore("192.168.0.3"));
        System.out.println("Tutti i sensori aggiornato: " + registro.mostraSensori());
    }
}
