package application;

public class Main {
    public static void main(String[] args) {
        box <String> box= new box<>();
        box.guardar("Saia");
        String pegar = box.pegar();
        System.out.println("Caixa 1: " + pegar);
        }
    }