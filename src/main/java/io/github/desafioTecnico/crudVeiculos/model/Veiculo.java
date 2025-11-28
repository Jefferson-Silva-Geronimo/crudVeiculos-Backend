package io.github.desafioTecnico.crudVeiculos.model;

import io.github.desafioTecnico.crudVeiculos.enums.StatusVenda;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "veiculos")
public class Veiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String marca;
    private String modelo;
    private int ano;
    private String placa;
    private Double preco;
    @Enumerated(EnumType.STRING)
    private StatusVenda status;

    public Veiculo(String marca, String modelo, int ano, String placa, Double preco, StatusVenda status){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.placa = placa;
        this.preco = preco;
        this.status = status;
    }
    public Veiculo(){}

    public Long getId(){
        return this.id;
    }
    public void setMarca(String marca){
        this.marca = marca;
    }
    public String getMarca(){
        return this.marca;
    }
    public void setModelo(String modelo){
        this.modelo = modelo;
    }
    public String getModelo(){
        return this.modelo;
    }
    public void setAno(int ano){
        this.ano = ano;
    }
    public int getAno(){
        return this.ano;
    }
    public void setPlaca(String placa){
        this.placa = placa;
    }
    public String getPlaca(){
        return this.placa;
    }
    public void setPreco(Double preco){
        this.preco = preco;
    }
    public Double getPreco(){
        return this.preco;
    }
    public void setStatusVenda(StatusVenda status){
        this.status = status;
    }
    public StatusVenda getStatusVenda(){
        return this.status;
    }
}
