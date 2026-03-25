package org.example.repository.modelo;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
public class User {

    @Id
    @GeneratedValue(generator = "seq_user", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "seq_user", sequenceName = "seq_user", allocationSize = 1)
    @Column(name = "usu_id")
    private Integer id;

    @Column(name = "usu_nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "usu_apellido", nullable = false, length = 100)
    private String apellido;

    @Column(name = "usu_semestre")
    private String semestre;

    @Column(name = "usu_rol", nullable = false, length = 20)
    private String rol;

    @Column(name = "usu_contrasenia", nullable = false, length = 255)
    private String contrasenia;

    @Column(name = "usu_correo", nullable = false, unique = true, length = 150)
    private String correo;

    @Column(name = "usu_email_verificado")
    private Boolean emailVerificado = false;

    @Column(name = "usu_estado", length = 40)
    private String estado;

    @Column(name = "usu_verification_token", length = 255)
    private String verificationToken;

    @Column(name = "usu_verification_expira")
    private LocalDateTime verificationExpira;

    @Column(name = "usu_aprobado_por")
    private Integer aprobadoPor;

    @Column(name = "usu_aprobado_at")
    private LocalDateTime aprobadoAt;

    @Column(name = "usu_rechazo_motivo", length = 255)
    private String rechazoMotivo;

    @Column(name = "usu_comentario", length = 500)
    private String comentario;

    @Column(name = "usu_reset_token", length = 255)
    private String resetToken;

    @Column(name = "usu_reset_expira")
    private LocalDateTime resetExpira;

    public User() {
    }

    public User(
            Integer id,
            String nombre,
            String apellido,
            String semestre,
            String rol,
            String contrasenia,
            String correo,
            Boolean emailVerificado,
            String estado,
            String verificationToken,
            LocalDateTime verificationExpira,
            Integer aprobadoPor,
            LocalDateTime aprobadoAt,
            String rechazoMotivo,
            String comentario,
            String resetToken,
            LocalDateTime resetExpira
    ) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.semestre = semestre;
        this.rol = rol;
        this.contrasenia = contrasenia;
        this.correo = correo;
        this.emailVerificado = emailVerificado;
        this.estado = estado;
        this.verificationToken = verificationToken;
        this.verificationExpira = verificationExpira;
        this.aprobadoPor = aprobadoPor;
        this.aprobadoAt = aprobadoAt;
        this.rechazoMotivo = rechazoMotivo;
        this.comentario = comentario;
        this.resetToken = resetToken;
        this.resetExpira = resetExpira;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Boolean getEmailVerificado() {
        return emailVerificado;
    }

    public void setEmailVerificado(Boolean emailVerificado) {
        this.emailVerificado = emailVerificado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getVerificationToken() {
        return verificationToken;
    }

    public void setVerificationToken(String verificationToken) {
        this.verificationToken = verificationToken;
    }

    public LocalDateTime getVerificationExpira() {
        return verificationExpira;
    }

    public void setVerificationExpira(LocalDateTime verificationExpira) {
        this.verificationExpira = verificationExpira;
    }

    public Integer getAprobadoPor() {
        return aprobadoPor;
    }

    public void setAprobadoPor(Integer aprobadoPor) {
        this.aprobadoPor = aprobadoPor;
    }

    public LocalDateTime getAprobadoAt() {
        return aprobadoAt;
    }

    public void setAprobadoAt(LocalDateTime aprobadoAt) {
        this.aprobadoAt = aprobadoAt;
    }

    public String getRechazoMotivo() {
        return rechazoMotivo;
    }

    public void setRechazoMotivo(String rechazoMotivo) {
        this.rechazoMotivo = rechazoMotivo;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public String getResetToken() {
        return resetToken;
    }

    public void setResetToken(String resetToken) {
        this.resetToken = resetToken;
    }

    public LocalDateTime getResetExpira() {
        return resetExpira;
    }

    public void setResetExpira(LocalDateTime resetExpira) {
        this.resetExpira = resetExpira;
    }
}