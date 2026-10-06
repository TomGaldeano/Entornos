package ordenes.transferencia;

import ordenes.documentos.Documento;
import ordenes.documentos.Movimientos;
import ordenes.documentos.Talon;
import ordenes.ejecucion.OrdenNoValida;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class OrdenDTO {
    private final String ALPHANUMERIC_PATTERN = "^[a-zA-Z0-9]+$";
    private String banco;
    private int sucursal;
    private int cuenta;
    private String clave;
    private String tipoOrden;

    public OrdenDTO(String banco, int sucursal, int cuenta, String clave, String tipoOrden) throws OrdenNoValida {
        this.setBanco(banco);
        this.setSucursal(sucursal);
        this.setCuenta(cuenta);
        this.setClave(clave);
        this.setTipoOrden(tipoOrden);
    }

    public String getBanco() {
        return banco;
    }
    public void setBanco(String banco) throws OrdenNoValida {
        int banco_int;
        if (banco.isEmpty() || banco.length() == 3){
            if (banco.isEmpty()) {
                this.banco = banco;
            }else{
                banco_int = Integer.parseInt(banco);
                if (banco_int > 199){
                    this.banco = banco;
                }else{
                    throw new OrdenNoValida("codigo de banco debe ser menos de 100");
                }
            }


        }else{
            throw new OrdenNoValida("banco invalido");
        }

    }

    public int getSucursal() {
        return sucursal;
    }

    public void setSucursal(int sucursal) throws OrdenNoValida {
        if  (sucursal < 1000 || sucursal > 9999){
            throw new OrdenNoValida("la sucursal debe ser un valor entre 1000 y 9999");
        }
        this.sucursal = sucursal;
    }

    public int getCuenta() {
        return cuenta;
    }

    public void setCuenta(int cuenta) throws OrdenNoValida {
        if  (sucursal < 1 || sucursal > 9999){
            throw new OrdenNoValida("la sucursal debe ser un valor entre 1000 y 9999");
        }
        S
        if ()
        this.cuenta = cuenta;
    }

    public String getClave() {
        return clave;
    }
    public void setClave(String clave) throws OrdenNoValida {
        if (clave.length() != 5){
            throw new OrdenNoValida("la clave debe ser de cinco elementos");
        }else {
            if (clave.matches(ALPHANUMERIC_PATTERN)){
                this.clave = clave;
            }else {
                throw new OrdenNoValida("debe ser un codigo alfanumerico");
            }

        }
    }

    public String getTipoOrden() {
        return tipoOrden;
    }

    public void setTipoOrden(String tipoOrden) throws OrdenNoValida {
        if  (tipoOrden.isEmpty() || tipoOrden.equals("Talonario") || tipoOrden.equals("Movimientos")){
            this.tipoOrden = tipoOrden;
        }else {
            throw new OrdenNoValida("Tipo de orden no valida");
        }
    }

    public List<Documento> getDocumentos() {
        List<Documento> documentos = new ArrayList<>();
        if (this.tipoOrden.equals("Talonario")){
            documentos.add(new Talon());
        } else if (this.tipoOrden.equals("Movimientos")) {
            documentos.add(new Movimientos());
        }else{
            documentos.add(new Talon());
            documentos.add(new Movimientos());
        }
        return new SolicitudDTO(documentos).getDocumentos();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrdenDTO ordenDTO = (OrdenDTO) o;
        return sucursal == ordenDTO.sucursal && cuenta == ordenDTO.cuenta && Objects.equals(banco, ordenDTO.banco) && Objects.equals(clave, ordenDTO.clave) && Objects.equals(tipoOrden, ordenDTO.tipoOrden);
    }

    @Override
    public int hashCode() {
        return Objects.hash(banco, sucursal, cuenta, clave, tipoOrden);
    }

    @Override
    public String toString() {
        return "OrdenDTO{" +
                "banco='" + banco + '\'' +
                ", sucursal=" + sucursal +
                ", cuenta=" + cuenta +
                ", clave='" + clave + '\'' +
                ", tipoOrden='" + tipoOrden + '\'' +
                '}';
    }
}
