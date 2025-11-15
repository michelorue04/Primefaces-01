/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paginainicio;





import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import java.io.Serializable;

@Named("loginBean")
@RequestScoped
public class LoginBean implements Serializable {

    private String usuario;
    private String password;
    private String mensaje;

    public String iniciarSesion() {
        // Validación simple
        if("admin".equals(usuario) && "123".equals(password)) {
            mensaje = "Usuario creado correctamente";
            // Retorna el nombre de la página destino sin .xhtml
            return "Dato2?faces-redirect=true";
        } else {
            mensaje = "Usuario o contraseña incorrectos";
            return null; // Queda en la misma página
        }
    }

    // Getters y setters
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}
