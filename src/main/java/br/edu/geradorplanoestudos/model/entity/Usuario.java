package br.edu.geradorplanoestudos.model.entity;

import io.quarkus.security.jpa.Password;
import io.quarkus.security.jpa.Roles;
import io.quarkus.security.jpa.UserDefinition;
import io.quarkus.security.jpa.Username;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

@Entity
@Table(name = "Usuários")
@UserDefinition
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String nome;

    @Email
    @Column(nullable = false, unique = true)
    @Username
    private String email;

    @Roles
    private String roles;

    @Column(nullable = false)
    @Password
    private String senhaHash;

    @Column(updatable = false)
    private LocalDateTime data_criação;
    private LocalDateTime data_atualização;

    @PrePersist()
    public void onCreate(){
        this.data_criação = LocalDateTime.now();
    }

    @PreUpdate()
    public void onUpdate(){
        this.data_atualização = LocalDateTime.now();
    }

    public Usuario() {}

    public Usuario(Long id, String nome, String email, String roles, String senhaHash) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.roles = roles;
        this.senhaHash = senhaHash;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }

    public String getSenhaHash() {
        return senhaHash;
    }

    public void setSenhaHash(String senhaHash) {
        this.senhaHash = senhaHash;
    }

    public LocalDateTime getData_criação() {
        return data_criação;
    }

    public void setData_criação(LocalDateTime data_criação) {
        this.data_criação = data_criação;
    }

    public LocalDateTime getData_atualização() {
        return data_atualização;
    }

    public void setData_atualização(LocalDateTime data_atualização) {
        this.data_atualização = data_atualização;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario that = (Usuario) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
