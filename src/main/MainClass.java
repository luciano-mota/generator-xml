package main;

import model.Cliente;
import processadorxml.XMLProcessor;

public class MainClass {

    public static void main(String[] args) {

        Cliente c = new Cliente();
        c.setId(12345);
        c.setNome("Luciano");
        c.setEmail("luciano@gmail.com");
        c.setTelefone("1234567890");

        XMLProcessor xml = new XMLProcessor();
        //vou criar um determinado processador para converter de uma classe qualquer para xml
         try {
             System.out.println(xml.generateXML(c));
         } catch (Exception ex) {
             System.out.println("Deu ruim luciano");
             ex.printStackTrace();
         }
    }
}
