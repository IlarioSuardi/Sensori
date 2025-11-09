import java.util.Calendar;

public class Sensore {
    private String ip;
    private double latitudine;
    private double longitudine;
    private Calendar dataIstallazione;
    private Calendar dataUltimaSostituzione;

    public Sensore(String ip, double latitudine, double longitudine, Calendar dataIstallazione, Calendar dataUltimaSostituzione){
        this.ip = ip;
        this.latitudine = latitudine;
        this.longitudine = longitudine;
        this.dataIstallazione = dataIstallazione;
        this.dataUltimaSostituzione = dataUltimaSostituzione;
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

    public Calendar getDataIstallazione(){
        return dataIstallazione;
    }

    public Calendar getDataUltimaSostituzione(){
        return dataUltimaSostituzione;
    }

    public void setDataUltimaSostituzione(Calendar data){
        this.dataUltimaSostituzione=data;
    }

    public boolean batteriaDaSostituire() {
    }

    public String toString(){
        return "Sensore: (ip=" + ip + " lat=" + latitudine + " lon=" + longitudine + " installazione=" + dataIstallazione + " ultimaSostituzione=" + dataUltimaSostituzione +")";
    }

}
