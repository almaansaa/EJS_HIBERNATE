package EJS_HIBERNATE;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "localidades")
public class EJ1_Localidad {

    @Id
    @Column(name = "cod_loc")
    private String codLoc;

    private String nombre;

    private Integer censo;

    private Integer habitantes;

    @Column(name = "nom_prov")
    private String nomProv;

    public EJ1_Localidad() {
    }

    public EJ1_Localidad(String codLoc, String nombre, Integer censo, Integer habitantes, String nomProv) {
        this.codLoc = codLoc;
        this.nombre = nombre;
        this.censo = censo;
        this.habitantes = habitantes;
        this.nomProv = nomProv;
    }

    public String getCodLoc() {
        return codLoc;
    }

    public void setCodLoc(String codLoc) {
        this.codLoc = codLoc;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCenso() {
        return censo;
    }

    public void setCenso(Integer censo) {
        this.censo = censo;
    }

    public Integer getHabitantes() {
        return habitantes;
    }

    public void setHabitantes(Integer habitantes) {
        this.habitantes = habitantes;
    }

    public String getNomProv() {
        return nomProv;
    }

    public void setNomProv(String nomProv) {
        this.nomProv = nomProv;
    }

    @Override
    public String toString() {
        return "Localidad{" +
                "codLoc='" + codLoc + '\'' +
                ", nombre='" + nombre + '\'' +
                ", censo=" + censo +
                ", habitantes=" + habitantes +
                ", nomProv='" + nomProv + '\'' +
                '}';
    }
}
