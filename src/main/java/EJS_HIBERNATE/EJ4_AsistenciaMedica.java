package EJS_HIBERNATE;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import java.sql.Date;

@Entity
@Table(name = "asistencia_medica")
// Extra fuera del PDF: @NamedQuery no aparece en UD03_Correspondencia_Objeto_Relacional
@NamedQuery(
        name = "grandesGastos",
        query = "FROM AsistenciaMedica a WHERE a.coste >= 10000"
)
public class EJ4_AsistenciaMedica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAsistencia")
    private Integer idAsistencia;

    private Date fecha;
    private String descripcion;
    private Double coste;

    @ManyToOne
    @JoinColumn(name = "idSeguro")
    private Seguro seguro;

    public AsistenciaMedica(Date fecha, String descripcion, Double coste, EJ4_Seguro seguro) {
    }

    public AsistenciaMedica(Date fecha, String descripcion, Double coste, Seguro seguro) {
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.coste = coste;
        this.seguro = seguro;
    }

    public Integer getIdAsistencia() {
        return idAsistencia;
    }

    public void setIdAsistencia(Integer idAsistencia) {
        this.idAsistencia = idAsistencia;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getCoste() {
        return coste;
    }

    public void setCoste(Double coste) {
        this.coste = coste;
    }

    public Seguro getSeguro() {
        return seguro;
    }

    public void setSeguro(Seguro seguro) {
        this.seguro = seguro;
    }

    @Override
    public String toString() {
        return "AsistenciaMedica{" +
                "idAsistencia=" + idAsistencia +
                ", fecha=" + fecha +
                ", descripcion='" + descripcion + '\'' +
                ", coste=" + coste +
                '}';
    }
}
