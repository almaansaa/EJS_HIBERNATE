package EJS_HIBERNATE;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "retenciones")
public class EJ3_Retencion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "Nombre_Empleado")
    private String nombreEmpleado;

    @Column(name = "Nombre_Departamento")
    private String nombreDepartamento;

    @Column(name = "Salario_Bruto")
    private Double salarioBruto;

    @Column(name = "Retencion")
    private Double retencion;

    @Column(name = "Salario_Neto")
    private Double salarioNeto;

    public EJ3_Retencion() {
    }

    public EJ3_Retencion(String nombreEmpleado, String nombreDepartamento, Double salarioBruto, Double retencion, Double salarioNeto) {
        this.nombreEmpleado = nombreEmpleado;
        this.nombreDepartamento = nombreDepartamento;
        this.salarioBruto = salarioBruto;
        this.retencion = retencion;
        this.salarioNeto = salarioNeto;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }

    public String getNombreDepartamento() {
        return nombreDepartamento;
    }

    public void setNombreDepartamento(String nombreDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
    }

    public Double getSalarioBruto() {
        return salarioBruto;
    }

    public void setSalarioBruto(Double salarioBruto) {
        this.salarioBruto = salarioBruto;
    }

    public Double getRetencion() {
        return retencion;
    }

    public void setRetencion(Double retencion) {
        this.retencion = retencion;
    }

    public Double getSalarioNeto() {
        return salarioNeto;
    }

    public void setSalarioNeto(Double salarioNeto) {
        this.salarioNeto = salarioNeto;
    }

    @Override
    public String toString() {
        return "Retencion{" +
                "id=" + id +
                ", nombreEmpleado='" + nombreEmpleado + '\'' +
                ", nombreDepartamento='" + nombreDepartamento + '\'' +
                ", salarioBruto=" + salarioBruto +
                ", retencion=" + retencion +
                ", salarioNeto=" + salarioNeto +
                '}';
    }
}
