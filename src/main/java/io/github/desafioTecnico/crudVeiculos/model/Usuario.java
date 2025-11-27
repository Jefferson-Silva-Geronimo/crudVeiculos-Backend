package io.github.desafioTecnico.crudVeiculos.model;

import io.github.desafioTecnico.crudVeiculos.enums.Role;
import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String senha;

    @Enumerated(EnumType.STRING)
    private Role role;

    private boolean ativo = true;

    public Usuario(String email, String senha, Role role){
        this.email = email;
        this.senha = senha;
        this.role = role;
    }
    public Usuario(){}

    public Long getId(){
        return this.id;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getEmail(){
        return this.email;
    }
    public void setSenha(String senha){
        this.senha = senha;
    }
    public String getSenha(){
        return this.senha;
    }
    public void setRole(Role role){
        this.role = role;
    }
    public Role getRole(){
        return this.role;
    }
    public boolean isAtivo(){
        return this.ativo;
    }
    public void setAtivo(boolean ativo){
        this.ativo = ativo;
    }
}
