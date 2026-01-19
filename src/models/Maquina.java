package models;

import java.util.List;

public class Maquina implements Comparable<Maquina>{
    private String nombre;
    private String ip;
    private List<Integer> codigos;
    private int subred;
    private int riesgo;
    
    public Maquina(String nombre, String ip, List<Integer> codigos) {
        this.nombre = nombre;
        this.ip = ip;
        this.codigos = codigos;
        this.subred = calcularSubRed();
    }

    private int calcularSubRed(){
        String[] octetos = ip.split("\\.");
        String subred = octetos[2];
        return Integer.parseInt(subred);
    }

    private int calcularRiesgo(){
        return 0;
    }

    public String getNombre() {
        return nombre;
    }

    public String getIp() {
        return ip;
    }

    public List<Integer> getCodigos() {
        return codigos;
    }

    public void setSubred(int subred) {
        this.subred = subred;
    }

    public void setReisgo(int reisgo) {
        this.riesgo = reisgo;
    }

    

    @Override
    public int compareTo(Maquina o) {
        //Comparar subredes
        return Integer.compare(this.subred, o.getSubred());
    }

    public int getSubred() {
        return subred;
    }

    public int getRiesgo() {
        return riesgo;
    }

    
}
