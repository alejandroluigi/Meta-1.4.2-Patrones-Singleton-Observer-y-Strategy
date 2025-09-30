import java.util.*;

public class SistemaMonitoreoIoT {
    public static void main(String[] args) {

// TODO: Configurar el sistema completo
// 1. Obtener instancia del GestorSensores
        GestorSensores gestor = GestorSensores.obtenerInstancia();
// 2. Registrar sensores de diferentes tipos
        Sensor s1 = new Sensor("S1", "temperatura", 55.0, "Planta 1");
        Sensor s2 = new Sensor("S2", "vibracion", 2.5, "Turbina A");
        Sensor s3 = new Sensor("S3", "energia", 900.0, "Edificio Central");
        Sensor s4 = new Sensor("S4", "humedad", 40.0, "Bodega Norte");
        Sensor s5 = new Sensor("S5", "calidad_aire", 120.0, "Zona Externa");

        gestor.registrarSensor(s1);
        gestor.registrarSensor(s2);
        gestor.registrarSensor(s3);
        gestor.registrarSensor(s4);
        gestor.registrarSensor(s5);
// 3. Configurar observadores
        NotificadorAlertas notificador = NotificadorAlertas.obtenerInstancia();
        notificador.registrarObservador(new NotificadorEmail());
        notificador.registrarObservador(new NotificadorDashboard());
        notificador.registrarObservador(new NotificadorSMS());
        notificador.registrarObservador(new RegistradorLogs());
// 4. Probar diferentes estrategias de análisis
        System.out.println("\n=== Estrategia: Temperatura ===");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisTemperatura());
        gestor.actualizarValorSensor("S1", 85.0); // genera CRÍTICO
        gestor.actualizarValorSensor("S1", 65.0); // genera ADVERTENCIA

        System.out.println("\n=== Estrategia: Vibración ===");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisVibracion());
        gestor.actualizarValorSensor("S2", 4.0);  // ADVERTENCIA
        gestor.actualizarValorSensor("S2", 6.5);  // CRÍTICO

        System.out.println("\n=== Estrategia: Energía ===");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisEnergia());
        gestor.actualizarValorSensor("S3", 1200.0); // ADVERTENCIA

        System.out.println("\n=== Estrategia: Humedad ===");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisHumedad());
        gestor.actualizarValorSensor("S4", 15.0);  // BAJA
        gestor.actualizarValorSensor("S4", 85.0);  // EXCESIVA

        System.out.println("\n=== Estrategia: Calidad Aire ===");
        notificador.establecerEstrategiaAnalisis(new EstrategiaAnalisisCalidadAire());
        gestor.actualizarValorSensor("S5", 250.0); // CRÍTICO
// 5. Simular actualizaciones de sensores
        System.out.println("\n📊 Estadísticas del sistema:");
        Map<String, Object> stats = gestor.obtenerEstadisticas();
        stats.forEach((k, v) -> System.out.println(k + ": " + v));
    }
}
