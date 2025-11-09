import java.util.Calendar;


public class Registro {
    private Sensore[] sensori;
    private int numeroSensori;

    public Registro(int maxSensori){
        sensori=new Sensore[maxSensori];
        numeroSensori=0;
    }

    public boolean aggiungiSensore(Sensore s){
        if(numeroSensori < sensori.length) {
            sensori[numeroSensori]=s;
            numeroSensori++;
            return true;
        } else{
            System.out.println("registro pieno");
            return false;
        }
    }

    public boolean rimuoviSensore(String ip){
        for(int i=0; i < numeroSensori; i++){
            if (sensori[i].getIp().equals(ip)){
                sensori[i]=sensori[numeroSensori-1];
                sensori[numeroSensori-1]=null;
                numeroSensori--;
                return true;
            }
        }
        return false;
    }

    public Sensore trovaSensore(String ip){
        for(int i=0; i< numeroSensori; i++){
            if(sensori[i].getIp().equals(ip)){
                return sensori[i];
            }
        }
        return null;
    }

    public String mostraSensori() {
        String elenco="";
        for (int i = 0; i < numeroSensori; i++) {
            elenco=elenco + sensori[i];
        }
        return elenco;
    }

    public String trovaSensoriArea(double latMin, double latMax, double lonMin, double lonMax){
        String trovato="";
        for(int i=0; i<numeroSensori;i++){
            Sensore s=sensori[i];
            if(s.getLatitudine() >= latMin && s.getLatitudine() <= latMax && s.getLongitudine() >= lonMin && s.getLongitudine() <= lonMax) {
                trovato=trovato + s;
            }
        }
        return trovato;
    }

    public String trovaSensoriBatteriaVecchia(){
        String elenco="";
        for(int i=0; i< numeroSensori; i++){
            if (sensori[i].batteriaDaSostituire()){
                elenco=elenco + sensori[i];
            }
        }
        return elenco;
    }
}
