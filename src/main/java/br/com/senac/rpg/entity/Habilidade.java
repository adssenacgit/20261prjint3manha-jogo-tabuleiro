package br.com.senac.rpg.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "habilidade")
public class Habilidade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "habilidade_id")
    private Integer id;

    @Column(name = "habilidade_status")
    private Integer status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "personagem_id")
    private Personagem personagem;

    @Column(name = "habilidade_nome")
    private String nome;

    @Column(name = "habilidade_tipo")
    private String tipo;

    @Column(name = "habilidade_descricao", columnDefinition = "TEXT")
    private String descricao;

    @Column(name = "habilidade_imagem", columnDefinition = "TEXT")
    private String imagem;

    @PrePersist
    public void prePersist() {
        if (status == null) status = StatusRegistro.ATIVO;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public Personagem getPersonagem() { return personagem; }
    public void setPersonagem(Personagem personagem) { this.personagem = personagem; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }
}
