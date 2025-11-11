package com.backlogin.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Produto {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @NotBlank
	    private String nome;

	    @NotBlank
	    private String descricao;

	    @NotNull
	    private Double precoCusto;

	    @NotNull
	    private Double precoVenda;

	    @NotNull
	    private Integer estoqueMinimo;

	    @NotBlank
	    private String marca;

	    @NotBlank
	    private String modelo;

	    @NotNull
	    private String uniMedida;

	    @NotBlank
	    private String categoria;
	    
	    public Produto() {
	    }

	    public Produto(String categoria, String uniMedida, String modelo, String marca, Integer estoqueMinimo, Double precoVenda, Double precoCusto, String descricao, String nome, Long id) {
	        this.uniMedida = uniMedida;
	        this.categoria = categoria;
	        this.modelo = modelo;
	        this.marca = marca;
	        this.estoqueMinimo = estoqueMinimo;
	        this.precoVenda = precoVenda;
	        this.precoCusto = precoCusto;
	        this.descricao = descricao;
	        this.nome = nome;
	        this.id = id;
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

		public String getDescricao() {
			return descricao;
		}

		public void setDescricao(String descricao) {
			this.descricao = descricao;
		}

		public Double getPrecoCusto() {
			return precoCusto;
		}

		public void setPrecoCusto(Double precoCusto) {
			this.precoCusto = precoCusto;
		}

		public Double getPrecoVenda() {
			return precoVenda;
		}

		public void setPrecoVenda(Double precoVenda) {
			this.precoVenda = precoVenda;
		}

		public Integer getEstoqueMinimo() {
			return estoqueMinimo;
		}

		public void setEstoqueMinimo(Integer estoqueMinimo) {
			this.estoqueMinimo = estoqueMinimo;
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

		public String getUniMedida() {
			return uniMedida;
		}

		public void setUniMedida(String uniMedida) {
			this.uniMedida = uniMedida;
		}

		public String getCategoria() {
			return categoria;
		}

		public void setCategoria(String categoria) {
			this.categoria = categoria;
		}
}
