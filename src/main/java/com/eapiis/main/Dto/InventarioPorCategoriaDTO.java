package com.eapiis.main.Dto;

public class InventarioPorCategoriaDTO {

    private String categoria;
    private String codigo;
    private String descripcion;
    private String ambiente;
    private String estado;

    public InventarioPorCategoriaDTO(String categoria, String codigo, String descripcion, String ambiente, String estado) {
        this.categoria = categoria;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.ambiente = ambiente;
        this.estado = estado;
    }

    // Getters y Setters
    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(String ambiente) {
        this.ambiente = ambiente;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
