package Test;

import ordenes.documentos.Documento;
import ordenes.ejecucion.OrdenNoValida;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ordenes.transferencia.OrdenDTO;

import java.util.List;

public class CajaNegra {
    @Test
    public void test1() throws Exception {
        OrdenDTO orden = new OrdenDTO("",1234,"12345","A1B2C","");
        List<Documento> documentos = orden.getDocumentos();
        Assertions.assertEquals(2,documentos.size());
        Assertions.assertNotNull(orden);
    }
    @Test
    public void test2() throws Exception {
        OrdenDTO orden = new OrdenDTO("456",1234,"12345","A1B2C","");
        List<Documento> documentos = orden.getDocumentos();
        Assertions.assertEquals(2,documentos.size());
        Assertions.assertNotNull(orden);
    }
    @Test
    public void test3() throws Exception {
        OrdenDTO orden = new OrdenDTO("999",1234,"12345","A1B2C","Talonario");
        List<Documento> documentos = orden.getDocumentos();
        Assertions.assertEquals(1,documentos.size());
        Assertions.assertNotNull(orden);
    }
    @Test
    public void test4() throws Exception {
        OrdenDTO orden = new OrdenDTO("321",1234,"12345","A1B2C","Movimientos");
        List<Documento> documentos = orden.getDocumentos();
        Assertions.assertEquals(1,documentos.size());
        Assertions.assertNotNull(orden);
    }
    @Test
    public void test5() throws Exception {
        OrdenDTO orden = new OrdenDTO("200",1000,"00000","AAAAA","");
        Assertions.assertNotNull(orden);
        Assertions.assertEquals(2,orden.getDocumentos().size());
    }
    @Test
    public void test6() throws Exception {
        OrdenDTO orden = new OrdenDTO("999",9999,"99999","ZZZZZ","");
        Assertions.assertNotNull(orden);
        Assertions.assertEquals(2,orden.getDocumentos().size());
    }
    @Test
    public void test7() throws Exception {
        OrdenDTO orden = new OrdenDTO("200",1255,"12345","A1B2C","Talonario");
        Assertions.assertNotNull(orden);
        Assertions.assertEquals(1,orden.getDocumentos().size());
    }
    @Test
    public void test8() throws Exception {
        OrdenDTO orden = new OrdenDTO("244",1234,"12345","A1B2C","Movimientos");
        Assertions.assertNotNull(orden);
        Assertions.assertEquals(1,orden.getDocumentos().size());
    }
    @Test
    public void test9() throws Exception {
        OrdenDTO orden = new OrdenDTO("",1234,"12345","A1B2C","Talonario");
        Assertions.assertNotNull(orden);
        Assertions.assertEquals(1,orden.getDocumentos().size());
    }
    @Test
    public void test10() throws Exception {
        OrdenDTO orden = new OrdenDTO("201",1234,"12121","AAAAA","");
        Assertions.assertNotNull(orden);
        Assertions.assertEquals(2,orden.getDocumentos().size());
    }
    @Test
    public void test11() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("199",1234,"12345","A1B2C",""));
    }
    @Test
    public void test12() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("200",999,"12345","A1B2C",""));
    }
    @Test
    public void test13() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("20",1234,"12345","A1B2C",""));
    }
    @Test
    public void test14() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("1000",1234,"12345","A1B2C",""));
    }
    @Test
    public void test15() {
        Assertions.assertThrows(NumberFormatException.class,
                () -> new OrdenDTO("ABC",1234,"12345","A1B2C",""));
    }
    @Test
    public void test16() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("200",123,"12345","A1B2C",""));
    }
    @Test
    public void test17() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("200",12345,"12345","A1B2C",""));
    }
    @Test
    public void test18() {
        Assertions.assertThrows(NumberFormatException.class,
                () -> new OrdenDTO("200",Integer.parseInt("ABCD"),"12345","A1B2C",""));
    }
    @Test
    public void test19() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("345",1234,"1234","A1B2C",""));
    }
    @Test
    public void test20() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("234",1234,"123456","A1B2C",""));
    }
    @Test
    public void test21() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("200",2444,"ABCDE","A1B2C",""));
    }
    @Test
    public void test22() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("200",1234,"12345","A1B2",""));
    }
    @Test
    public void test23() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("244",4444,"12345","A1B2C3",""));
    }
    @Test
    public void test24() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("200",4234,"12345","A1B-2",""));
    }
    @Test
    public void test25() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("234",1234,"12345","A1B2C","Saldo"));
    }
    @Test
    public void test26() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("200",1234,"12345","A1B2C","Movimientós"));
    }
    @Test
    public void test27() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("",1234,"12345","A1B2C","Talo nario"));
    }
    @Test
    public void test28() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("200",1234,"12345","A1B2C","talonario"));
    }
    @Test
    public void test29() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("200",1234,"12345","A1B2C","123"));
    }
    @Test
    public void test30() {
        Assertions.assertThrows(OrdenNoValida.class,
                () -> new OrdenDTO("100",200,"20000","1221","@#$%"));
    }
}
