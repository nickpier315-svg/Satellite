import java.time.Instant;

class Telemetria {
    String idSatellite;
    int batteria;
    double tempCPU;
    boolean pannelliDispiegati;
    long timestamp;

    Telemetria(String idSatellite, int batteria, double tempCPU, boolean pannelliDispiegati) {
        this.idSatellite = idSatellite;
        this.batteria = batteria;
        this.tempCPU = tempCPU;
        this.pannelliDispiegati = pannelliDispiegati;
        this.timestamp = System.currentTimeMillis();
    }

    public void stampa() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Id_Satellite: " + idSatellite + 
            " | Livello Batteria: " + batteria + "%" +
            " | Temperatura CPU: " + tempCPU +  "°C" +
            " | Pannelli Dispiegati: " + pannelliDispiegati + 
            " | Ora ricezione: " + Instant.ofEpochMilli(this.timestamp));

        // Controllo temperatura
        if (tempCPU > 85.0) {
            System.out.println("🚨 ATTENZIONE: Surriscaldamento rilevato a bordo!");
        }
        
        // Controllo batteria (Sistemato e allineato)
        if (batteria < 0 || batteria > 100) {
            System.out.println("❌ Errore: Valore batteria non valido!");
        } else if (batteria < 15) {
            System.out.println("⚠️ ALLERTA: Livello batteria critico!");
        }
            
        System.out.println("--------------------------------------------------------------------------------");
    } // Chiude correttamente il metodo stampa
} // Chiude la classe Telemetria

public class Satellite { 
    public static void main(String[] args) {
        System.out.println("Inizializzazione Centro Controllo Missione a Terra...\n");

        Telemetria sat1 = new Telemetria("CUBESAT-01", 95, 32.5, true);
        Telemetria sat2 = new Telemetria("WEATHER-SAT-4", 12, 89.1, false);

        sat1.stampa();
        
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        
        sat2.stampa();
    }
}
