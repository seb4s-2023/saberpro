package com.saberpro.model;

import jakarta.persistence.*;

@Entity
@Table(name = "resultados")
public class Resultado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "estudiante_id")
    private Estudiante estudiante;

    @Column(name = "numero_registro")
    private String numeroRegistro;

    private Integer puntaje;

    @Column(name = "puntaje_nivel")
    private String puntajeNivel;

    @Column(name = "comunicacion_escrita")
    private Integer comunicacionEscrita;

    @Column(name = "comunicacion_escrita_nivel")
    private String comunicacionEscritaNivel;

    @Column(name = "razonamiento_cuantitativo")
    private Integer razonamientoCuantitativo;

    @Column(name = "razonamiento_cuantitativo_nivel")
    private String razonamientoCuantitativoNivel;

    @Column(name = "lectura_critica")
    private Integer lecturaCritica;

    @Column(name = "lectura_critica_nivel")
    private String lecturaCriticaNivel;

    @Column(name = "competencias_ciudadanas")
    private Integer competenciasCiudadanas;

    @Column(name = "competencias_ciudadanas_nivel")
    private String competenciasCiudadanasNivel;

    @Column(name = "ingles")
    private Integer ingles;

    @Column(name = "ingles_nivel")
    private String inglesNivel;

    @Column(name = "nivel_ingles")
    private String nivelIngles;

    @Column(name = "formulacion_proyectos")
    private Integer formulacionProyectos;

    @Column(name = "formulacion_proyectos_nivel")
    private String formulacionProyectosNivel;

    @Column(name = "pensamiento_cientifico")
    private Integer pensamientoCientifico;

    @Column(name = "pensamiento_cientifico_nivel")
    private String pensamientoCientificoNivel;

    @Column(name = "diseno_software")
    private Integer disenoSoftware;

    @Column(name = "diseno_software_nivel")
    private String disenoSoftwareNivel;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Estudiante getEstudiante() { return estudiante; }
    public void setEstudiante(Estudiante estudiante) { this.estudiante = estudiante; }

    public String getNumeroRegistro() { return numeroRegistro; }
    public void setNumeroRegistro(String numeroRegistro) { this.numeroRegistro = numeroRegistro; }

    public Integer getPuntaje() { return puntaje; }
    public void setPuntaje(Integer puntaje) { this.puntaje = puntaje; }

    public String getPuntajeNivel() { return puntajeNivel; }
    public void setPuntajeNivel(String puntajeNivel) { this.puntajeNivel = puntajeNivel; }

    public Integer getComunicacionEscrita() { return comunicacionEscrita; }
    public void setComunicacionEscrita(Integer comunicacionEscrita) { this.comunicacionEscrita = comunicacionEscrita; }

    public String getComunicacionEscritaNivel() { return comunicacionEscritaNivel; }
    public void setComunicacionEscritaNivel(String comunicacionEscritaNivel) { this.comunicacionEscritaNivel = comunicacionEscritaNivel; }

    public Integer getRazonamientoCuantitativo() { return razonamientoCuantitativo; }
    public void setRazonamientoCuantitativo(Integer razonamientoCuantitativo) { this.razonamientoCuantitativo = razonamientoCuantitativo; }

    public String getRazonamientoCuantitativoNivel() { return razonamientoCuantitativoNivel; }
    public void setRazonamientoCuantitativoNivel(String razonamientoCuantitativoNivel) { this.razonamientoCuantitativoNivel = razonamientoCuantitativoNivel; }

    public Integer getLecturaCritica() { return lecturaCritica; }
    public void setLecturaCritica(Integer lecturaCritica) { this.lecturaCritica = lecturaCritica; }

    public String getLecturaCriticaNivel() { return lecturaCriticaNivel; }
    public void setLecturaCriticaNivel(String lecturaCriticaNivel) { this.lecturaCriticaNivel = lecturaCriticaNivel; }

    public Integer getCompetenciasCiudadanas() { return competenciasCiudadanas; }
    public void setCompetenciasCiudadanas(Integer competenciasCiudadanas) { this.competenciasCiudadanas = competenciasCiudadanas; }

    public String getCompetenciasCiudadanasNivel() { return competenciasCiudadanasNivel; }
    public void setCompetenciasCiudadanasNivel(String competenciasCiudadanasNivel) { this.competenciasCiudadanasNivel = competenciasCiudadanasNivel; }

    public Integer getIngles() { return ingles; }
    public void setIngles(Integer ingles) { this.ingles = ingles; }

    public String getInglesNivel() { return inglesNivel; }
    public void setInglesNivel(String inglesNivel) { this.inglesNivel = inglesNivel; }

    public String getNivelIngles() { return nivelIngles; }
    public void setNivelIngles(String nivelIngles) { this.nivelIngles = nivelIngles; }

    public Integer getFormulacionProyectos() { return formulacionProyectos; }
    public void setFormulacionProyectos(Integer formulacionProyectos) { this.formulacionProyectos = formulacionProyectos; }

    public String getFormulacionProyectosNivel() { return formulacionProyectosNivel; }
    public void setFormulacionProyectosNivel(String formulacionProyectosNivel) { this.formulacionProyectosNivel = formulacionProyectosNivel; }

    public Integer getPensamientoCientifico() { return pensamientoCientifico; }
    public void setPensamientoCientifico(Integer pensamientoCientifico) { this.pensamientoCientifico = pensamientoCientifico; }

    public String getPensamientoCientificoNivel() { return pensamientoCientificoNivel; }
    public void setPensamientoCientificoNivel(String pensamientoCientificoNivel) { this.pensamientoCientificoNivel = pensamientoCientificoNivel; }

    public Integer getDisenoSoftware() { return disenoSoftware; }
    public void setDisenoSoftware(Integer disenoSoftware) { this.disenoSoftware = disenoSoftware; }

    public String getDisenoSoftwareNivel() { return disenoSoftwareNivel; }
    public void setDisenoSoftwareNivel(String disenoSoftwareNivel) { this.disenoSoftwareNivel = disenoSoftwareNivel; }
}