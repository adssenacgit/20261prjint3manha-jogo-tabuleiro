package br.com.senac.rpg.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ameaca")
public class Ameaca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ameaca_id")
    private Integer id;

    @Column(name = "ameaca_status")
    private Integer status;

    @Column(name = "ameaca_nome")
    private String nome;

    @Column(name = "ameaca_tipo")
    private String tipo;

    @Column(name = "ameaca_nivel")
    private Integer nivel;

    @Column(name = "ameaca_vida")
    private Integer vida;

    @Column(name = "ameaca_descricao", columnDefinition = "TEXT")
    private String descricao;

    @Column(name = "ameaca_imagem", columnDefinition = "TEXT")
    private String imagem;

    @PrePersist
    public void prePersist() {
        if (status == null) status = StatusRegistro.ATIVO;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Integer getNivel() { return nivel; }
    public void setNivel(Integer nivel) { this.nivel = nivel; }
    public Integer getVida() { return vida; }
    public void setVida(Integer vida) { this.vida = vida; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }
}
