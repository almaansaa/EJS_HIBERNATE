package EJS_HIBERNATE;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Cambios")
public class EJ2_Cambio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Integer id;

    @Column(name = "Tipo")
    private String tipo;

    @Column(name = "Matricula")
    private Integer matricula;

    @Column(name = "Incremento")
    private Integer incremento;

    public EJ2_Cambio() {
    }

    public EJ2_Cambio(String tipo, Integer matricula, Integer incremento) {
        this.tipo = tipo;
        this.matricula = matricula;
        this.incremento = incremento;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getMatricula() {
        return matricula;
    }

    public void setMatricula(Integer matricula) {
        this.matricula = matricula;
    }

    public Integer getIncremento() {
        return incremento;
    }

    public void setIncremento(Integer incremento) {
        this.incremento = incremento;
    }

    @Override
    public String toString() {
        return "Cambio{" +
                "id=" + id +
                ", tipo='" + tipo + '\'' +
                ", matricula=" + matricula +
                ", incremento=" + incremento +
                '}';
    }
}
