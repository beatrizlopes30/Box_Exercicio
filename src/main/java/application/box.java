package application;

import java.util.*;

public class box <T>{
    private T itens;

    void guardar (T itens){
        this.itens = itens;
    }
    public T pegar (){
        return this.itens;
    }

    @Override
    public String toString() {
        return "box{" +
                "itens=" + itens +
                '}';
    }
}