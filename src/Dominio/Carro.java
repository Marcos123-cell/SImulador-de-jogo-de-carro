package Dominio;

public class Carro {
    private String marca;
    private String modelo;
    private int velocidade;

    public Carro() {

    }

    public Carro(String marca, String modelo, int velocidade){
        this.marca = marca;
        this.modelo = modelo;
        this.velocidade = velocidade;

    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }

    public void acelerar(int valor){
        if(this.velocidade < 500){
            this.velocidade = this.velocidade + valor;
        }
        else{
            System.out.println("você chegou na velocidade Limite.");
        }
    }

    public void frear(int valor){
        if(this.velocidade > 0){
        this.velocidade = this.velocidade - valor;
        }
        else{
            System.out.println("Desse jeito você vai parar po.");
        }
    }

    public void exibirInfo(){
        System.out.println("\nCarro: " + this.modelo);
        System.out.println("Marca: " + this.marca);
        System.out.println("velocidade: " + this.velocidade);
    }


}
