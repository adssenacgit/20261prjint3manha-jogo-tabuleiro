package br.com.senac.rpg.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "personagem")
public class Personagem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "personagem_id")
    private Integer id;

    @Column(name = "personagem_status")
    private Integer status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @Column(name = "personagem_nome")
    private String nome;

    @Column(name = "personagem_classe")
    private String classe;

    @Column(name = "personagem_nivel")
    private Integer nivel;

    @Column(name = "personagem_pontos_vida")
    private Integer pontosVida;

    @Column(name = "personagem_pontos_mana")
    private Integer pontosMana;

    @Column(name = "personagem_pontos_sonho")
    private Integer pontosSonho;

    @Column(name = "personagem_sanidade")
    private Integer sanidade;

    @Column(name = "personagem_historia", columnDefinition = "TEXT")
    private String historia;

    @Column(name = "personagem_imagem", columnDefinition = "TEXT")
    private String imagem;

    @PrePersist
    public void prePersist() {
        if (status == null) status = StatusRegistro.ATIVO;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getClasse() { return classe; }
    public void setClasse(String classe) { this.classe = classe; }
    public Integer getNivel() { return nivel; }
    public void setNivel(Integer nivel) { this.nivel = nivel; }
    public Integer getPontosVida() { return pontosVida; }
    public void setPontosVida(Integer pontosVida) { this.pontosVida = pontosVida; }
    public Integer getPontosMana() { return pontosMana; }
    public void setPontosMana(Integer pontosMana) { this.pontosMana = pontosMana; }
    public Integer getPontosSonho() { return pontosSonho; }
    public void setPontosSonho(Integer pontosSonho) { this.pontosSonho = pontosSonho; }
    public Integer getSanidade() { return sanidade; }
    public void setSanidade(Integer sanidade) { this.sanidade = sanidade; }
    public String getHistoria() { return historia; }
    public void setHistoria(String historia) { this.historia = historia; }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }
}
