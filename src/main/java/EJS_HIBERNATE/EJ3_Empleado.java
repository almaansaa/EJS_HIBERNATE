package EJS_HIBERNATE;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "empleado")
public class EJ3_Empleado {

    @Id
    @Column(name = "emp_no")
    private String empNo;

    private String nombre;

    private Integer salario;

    @ManyToOne
    @JoinColumn(name = "dept_no")
    private EJ3_Departamento departamento;

    public EJ3_Empleado() {
    }

    public EJ3_Empleado(String empNo, String nombre, Integer salario, EJ3_Departamento departamento) {
        this.empNo = empNo;
        this.nombre = nombre;
        this.salario = salario;
        this.departamento = departamento;
    }

    public String getEmpNo() {
        return empNo;
    }

    public void setEmpNo(String empNo) {
        this.empNo = empNo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getSalario() {
        return salario;
    }

    public void setSalario(Integer salario) {
        this.salario = salario;
    }

    public EJ3_Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(EJ3_Departamento departamento) {
        this.departamento = departamento;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "empNo='" + empNo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", salario=" + salario +
                ", departamento=" + departamento +
                '}';
    }
}
