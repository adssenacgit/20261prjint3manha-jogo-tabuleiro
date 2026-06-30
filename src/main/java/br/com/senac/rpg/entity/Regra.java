package br.com.senac.rpg.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "regra")
public class Regra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "regra_id")
    private Integer id;

    @Column(name = "regra_status")
    private Integer status;

    @Column(name = "regra_titulo")
    private String titulo;

    @Column(name = "regra_descricao", columnDefinition = "TEXT")
    private String descricao;

    @Column(name = "regra_categoria")
    private String categoria;

    @PrePersist
    public void prePersist() {
        if (status == null) status = StatusRegistro.ATIVO;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}
