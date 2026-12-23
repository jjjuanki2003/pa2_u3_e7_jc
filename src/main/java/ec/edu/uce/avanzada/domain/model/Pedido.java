package ec.edu.uce.avanzada.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedidos")
public class Pedido {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ped_id")
    private Integer id;
    @Column(name = "ped_numero_orden")
    private String numeroOrden;
    @Column(name = "ped_fecha_pedido")
    private LocalDateTime fechaPedido;
    @Column(name = "ped_total")
    private Double total;
    @Column(name = "ped_metodo_pago")
    private String metodoPago;
    @Column(name = "ped_direccion_envio")
    private String direccionEnvio;

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNumeroOrden() {
        return numeroOrden;
    }
    public void setNumeroOrden(String numeroOrden) {
        this.numeroOrden = numeroOrden;
    }
    public LocalDateTime getFechaPedido() {
        return fechaPedido;
    }
    public void setFechaPedido(LocalDateTime fechaPedido) {
        this.fechaPedido = fechaPedido;
    }
    public Double getTotal() {
        return total;
    }
    public void setTotal(Double total) {
        this.total = total;
    }
    public String getMetodoPago() {
        return metodoPago;
    }
    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }
    public String getDireccionEnvio() {
        return direccionEnvio;
    }
    public void setDireccionEnvio(String direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
    }

    @Override
    public String toString() {
        return "Pedido [id=" + id + ", numeroOrden=" + numeroOrden + ", fechaPedido=" + fechaPedido + ", total=" + total
                + ", metodoPago=" + metodoPago + ", direccionEnvio=" + direccionEnvio + "]";
    }

    
    

}
