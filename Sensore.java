import java.util.Locale;

public class Sensore {
    private String ip;
    private double latitudine;
    private double longitudine;
    private ? dataIstallazione;
    private ? dataUltimaSostituzione;

    public Sensore(String ip, double latitudine, double longitudine, dataIstallazione, dataUltimaSostituzione){
        this.ip = ip;
        this.latitudine = latitudine;
        this.longitudine = longitudine;
        this.dataIstallazione = dataIstallazione;
        this.setDataUltimaSostituzione = setDataUltimaSostituzione;
    }

    public String getIp(){
        return ip;
    }

    public double getLatitudine(){
        return latitudine;
    }

    public double getLongitudine(){
        return longitudine;
    }

    public ? getDataIstallazione(){
        return dataIstallazione;
    }

    public ? getDataUltimaSostituzione(){
        return setDataUltimaSostituzione;
    }

    public void setDataUltimaSostituzione(? data){
        this.setDataUltimaSostituzione=data;
    }

    public String toString(){
        return "Sensore: (ip=" + ip + " lat=" + latitudine + " lon=" + longitudine + " installazione=" + dataIstallazione + " ultimaSostituzione=" + setDataUltimaSostituzione +")";
    }
}
