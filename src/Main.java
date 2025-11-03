import java.util.ArrayList;

public class Main {

    public static void main(String[] args){

        Carro meuCarro = new Carro(modelo: "Fusca");
        Carro meuCarro1 = new Carro(modelo: "Sandero");
        Carro meuCarro2 = new Carro(modelo: "BMW");

        String result = meuCarro1.acelerar();
        meuCarro2.acelerar();
        meuCarro.acelerar();

    }
}

class Carro {

    String modelo;

    public Carro(String modelo) {
        this.modelo = modelo;
    }

    public String acelerar() {
        System.out.println("Acelerando o carro: " + this.modelo);
        return "oi";
    }

    public  String test() {
        System.out.println("oiiiiii o carro" + this.modelo);
        return  "oi";
    }
}

