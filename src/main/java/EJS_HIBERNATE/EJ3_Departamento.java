package EJS_HIBERNATE;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "departamento")
public class EJ3_Departamento {

    @Id
    @Column(name = "dept_no")
    private Integer deptNo;

    private String nombre;

    private String ubicacion;

    @OneToMany(mappedBy = "departamento")
    private List<EJ3_Empleado> empleados = new ArrayList<>();

    public EJ3_Departamento() {
    }

    public EJ3_Departamento(Integer deptNo, String nombre, String ubicacion) {
        this.deptNo = deptNo;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    public Integer getDeptNo() {
        return deptNo;
    }

    public void setDeptNo(Integer deptNo) {
        this.deptNo = deptNo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public List<EJ3_Empleado> getEmpleados() {
        return empleados;
    }

    public void setEmpleados(List<EJ3_Empleado> empleados) {
        this.empleados = empleados;
    }

    @Override
    public String toString() {
        return "Departamento{" +
                "deptNo=" + deptNo +
                ", nombre='" + nombre + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                '}';
    }
}
