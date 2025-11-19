/*Sujeto a cambios futuros
14-11-2025
La contrasenia debe ir encriptada no en texto plano
*/
package org.example.repository.modelo;
import jakarta.persistence.*;
@Entity
@Table(name="usuarios")
public class User {

    @Id
    @GeneratedValue(generator = "seq_user", strategy=GenerationType.SEQUENCE)
    @SequenceGenerator(name="seq_user", sequenceName ="seq_user", allocationSize = 1)
    @Column(name="usu_id")
    private Integer id;
    @Column(name = "usu_nombre", nullable = false, length = 100)
    private String nombre;
    @Column(name = "usu_apellido", nullable = false, length = 100)
    private String apellido;


    @Column(name="usu_semestre")
    private String semestre;
    @Column(name = "usu_rol", nullable = false, length = 20)
    private String rol;// ADMIN, ESTUDIANTE, DOCENTE
    @Column(name = "usu_contrasenia", nullable = false, length = 255)
    private String contrasenia;

    @Column(name = "usu_correo", nullable = false, unique = true, length = 150)
    private String correo;

    //Constructores
    public User(Integer id, String nombre, String apellido,
                String semestre, String rol, String contrasenia,
                String correo) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.semestre = semestre;
        this.rol = rol;
        this.contrasenia = contrasenia;
        this.correo = correo;
    }

    public User() {

    }

    //Setters and Getters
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

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }



}
