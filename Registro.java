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

    public void mostraSensori(){
        for(int i=0; i< numeroSensori; i++){
            System.out.println(sensori[i]);
        }
    }

    public void trovaSensoriArea(double latMin, double latMax, double lonMin, double lonMax){
        for(int i=0; i<numeroSensori;i++){
            Sensore s=sensori[i];
            if(s.getLatitudine() >= latMin && s.getLatitudine() <= latMax &&
                    s.getLongitudine() >= lonMin && s.getLongitudine() <= lonMax) {
                System.out.println(s);
            }
        }
    }
}
