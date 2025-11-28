package io.github.desafioTecnico.crudVeiculos.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "vendas")
public class Venda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "veiculo_id")
    private Veiculo veiculo;

    @Column(nullable = false)
    private Double precoFinal;

    @Column(nullable = false)
    private LocalDateTime dataVenda;

    public Venda(){}

    public Venda(Cliente cliente, Veiculo veiculo, Double precoFinal, LocalDateTime dataVenda){
        this.cliente = cliente;
        this.veiculo = veiculo;
        this.precoFinal = precoFinal;
        this.dataVenda = dataVenda;
    }

    public Long getId(){
        return this.id;
    }
    public void setCliente(Cliente cliente){
        this.cliente = cliente;
    }
    public Cliente getCliente(){
        return this.cliente;
    }
    public void setVeiculo(Veiculo veiculo){
        this.veiculo = veiculo;
    }
    public Veiculo getVeiculo(){
        return this.veiculo;
    }
    public void setPrecoFinal(Double precoFinal){
        this.precoFinal = precoFinal;
    }
    public Double getPrecoFinal(){
        return this.precoFinal;
    }
    public void setDataVenda(LocalDateTime dataVenda){
        this.dataVenda = dataVenda;
    }
    public LocalDateTime getDataVenda(){
        return this.dataVenda;
    }
}
