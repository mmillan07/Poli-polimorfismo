/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package polimorfismo;

/**
 *
 * @author LENOVO
 */
class Animal{
    
    public void sonido(){
        System.out.println("Animal hace sonido");
    }
}

class Perro extends Animal{
    
    public void sonido(){
        System.out.println("Guau Guau Guau Guau");
    }
}

class Gato extends Animal{
    
    public void sonido(){
        System.out.println("Miau Miau Miau Miau");
    }
}

public class Polimorfismo {
    
      public static void main(String[] args){
          Animal chan = new Animal();
          
          chan.sonido();
          
          chan = new Perro();
          
          chan.sonido();
          
          chan = new Gato();
          
          chan.sonido();
      }
    
}

