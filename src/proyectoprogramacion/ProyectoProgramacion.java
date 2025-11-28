/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoprogramacion;
import java.util.InputMismatchException;
import java.util.Scanner;
/**
 *
 * @author elean
 */
    public class ProyectoProgramacion {
    public static void main(String[] args){

    Scanner leer=new Scanner(System.in);
    leer.useDelimiter("\n");

    //VARIABLES GENERALES
    boolean verdadero=false, numero_ID=false, letra_nombre=false, validar_edad=false, aceptar_genero=false;
    boolean repetir=false, error=false;
    String nombre="", identidad="", edad="", genero="", codigo="";
    String cancelar="", cancelar1="", cancelar2="", cancelar3="", answer="";
    int edad1=0, contador=1;
    double dolar=24.65, subtotal=0, impuesto=0, total=0, descuento=0;
    double subtotales=0, impuestos=0, descuentos=0, totales=0;
    String porcentaje="0%";
    String tipoDescuento="N/A", codigoCancelar="";
    String origen_destino="", asientoFacturado="";

    //ASIENTOS SPS-ROATÁN
    String silla_01="A1", silla_02="B1", silla_03="C1", silla_04="D1";
    String silla_05="A2", silla_06="B2", silla_07="C2", silla_08="D2";
    //VARIABLES SPS-ROATÁN
    int asientos_sps=0, cantidad_pasajeros_sps=0;
    String seleccion_sps=" ", numeroAsiento="";
    boolean silla01=true, silla02=true, silla03=true, silla04=true;
    boolean silla05=true, silla06=true, silla07=true, silla08=true;
    double precio_sps=165.7, montoRuta_sps=0, montoTotal_sps=0, costoRuta_sps=1200.7, costoTotal_sps=0;
    String origen_destino1="SAN PEDRO SULA → ROATÁN", datosRuta012="", listaPasajeros12="";
    double gananciaSPS=0, perdidaSPS=0;

    
    //ASIENTOS COMAYAGUA-ROATÁN
    String silla_09="A1", silla_10="B1", silla_11="C1", silla_12="D1";
    String silla_13="A2", silla_14="B2", silla_15="C2", silla_16="D2";
    String silla_17="A3", silla_18="B3", silla_19="C3", silla_20="D3";
    String silla_21="A4", silla_22="B4", silla_23="C4", silla_24="D4";
    //VARIABLES GENERALES COMAYAGUA-ROATÁN
    int asientos_xpl=0, cantidad_pasajeros_xpl=0;
    String seleccion_xpl=" ", numeroAsiento1="";
    boolean silla09=true, silla10=true, silla11=true, silla12=true;
    boolean silla13=true, silla14=true, silla15=true, silla16=true;
    boolean silla17=true, silla18=true, silla19=true, silla20=true;
    boolean silla21=true, silla22=true, silla23=true, silla24=true;
    double precio_xpl=278.9, montoRuta_xpl=0, montoTotal_xpl=0, costoRuta_xpl=4500, costoTotal_xpl=0;
    String origen_destino2="COMAYAGUA → ROATÁN", datosRuta013="", listaPasajeros13="";    
    double gananciaXPL=0, perdidaXPL=0;
    
    
    //ASIENTOS TEGUCIGALPA-SPS
    String silla_25="A1", silla_26="B1", silla_27="C1", silla_28="D1";
    String silla_29="A2", silla_30="B2", silla_31="C2", silla_32="D2";
    String silla_33="A3", silla_34="B3", silla_V1="  ", silla_V2="  ";
    //VARIABLES GENERALES TEGUCIGALPA-SPS
    int asientos_tgu=0, cantidad_pasajeros_tgu=0;
    String seleccion_tgu=" ", numeroAsiento2="";
    boolean silla25=true, silla26=true, silla27=true, silla28=true;
    boolean silla29=true, silla30=true, silla31=true, silla32=true;
    boolean silla33=true, silla34=true;
    double precio_tgu=125.8, montoRuta_tgu=0, montoTotal_tgu=0, costoRuta_tgu=1245.69, costoTotal_tgu=0;
    String origen_destino3="TEGUCIGALPA → SAN PEDRO SULA", datosRuta016="", listaPasajeros16="";    
    double gananciaTGU=0, perdidaTGU=0;
    
    
    //ASIENTOS CEIBA-ROATAN
    String silla_35="A1", silla_36="B1", silla_37="C1", silla_38="D1";
    String silla_39="A2", silla_40="B2", silla_41="C2", silla_42="D2";
    String silla_43="A3", silla_44="B3", silla_45="C3", silla_46="D3";
    String silla_47="A4", silla_48="B4", silla_49="C4", silla_50="D4";
    String silla_51="A5", silla_52="B5", silla_53="C5", silla_54="D5";       
    //VARIABLES GENERALES TEGUCIGALPA-SPS
    int asientos_lce=0, cantidad_pasajeros_lce=0;
    String seleccion_lce=" ", numeroAsiento3="";
    boolean silla35=true, silla36=true, silla37=true, silla38=true;
    boolean silla39=true, silla40=true, silla41=true, silla42=true;
    boolean silla43=true, silla44=true, silla45=true, silla46=true;
    boolean silla47=true, silla48=true, silla49=true, silla50=true;
    boolean silla51=true, silla52=true, silla53=true, silla54=true;
    double precio_lce=124.9, montoRuta_lce=0, montoTotal_lce=0, costoRuta_lce=2550.54, costoTotal_lce=0;
    String origen_destino4="CEIBA → ROATÁN", datosRuta019="", listaPasajeros19="";    
    double gananciaLCE=0, perdidaLCE=0;    


    int opcion=0;

    while (opcion!=4){
    System.out.println("····································");
    System.out.println("|           MENÚ PRINCIPAL         |");
    System.out.println("····································");
    System.out.println("¦            1) Boleteria          ¦");
    System.out.println("¦          2) Despachar Vuelo      ¦");
    System.out.println("¦            3) Reportes           ¦");
    System.out.println("¦          4) Cerrar Programa      ¦");
    System.out.println("····································");
    do{
        error=false;
        try{
    System.out.print("Ingrese una opción (1/2/3/4): ");
    opcion=leer.nextInt();
    break;
        }catch(InputMismatchException e){
            System.out.println("Ingrese un número válido :)"); 
            error=true;
            leer.nextLine();
        }        
    }while(error);

    switch (opcion){
    case 1: 
    int respuesta=0;        
    while (respuesta!=3){                
    System.out.println("\n");        
    System.out.println("····································");
    System.out.println("              BOLETERIA             ");
    System.out.println("····································");
    System.out.println("¦          1) Vender Ticket        ¦");
    System.out.println("¦         2) Cancelar Ticket       ¦");
    System.out.println("¦    3) Regresar al Menú Principal ¦");
    System.out.println("····································");
        do{
        error=false;
        try{
    System.out.print("Ingrese una opción (1/2/3/4): ");
    respuesta=leer.nextInt();
    break;
        }catch(InputMismatchException e){
            System.out.println("Ingrese un número válido :)"); 
            error=true;
            leer.nextLine();
        }        
    }while(error);

    OUTER:
    switch (respuesta) {
    case 1:
    System.out.println("\n");
    System.out.println("============================================================");
    System.out.println("                         VENDER BOLETO                      ");
    System.out.println("============================================================");
    System.out.println("| N# Vuelo     Origen            Destino           Precio  |");
    System.out.println("|__________________________________________________________|");
    System.out.println("¦  HN012      San Pedro Sula     Roatán            $165.7  ¦");
    System.out.println("¦  HN013      Comayagua          Roatán            $278.9  ¦");
    System.out.println("¦  HN016      Tegucigalpa        San Pedro Sula    $125.8  ¦");
    System.out.println("¦  HN019      Ceiba              Roatán            $124.9  ¦");
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.print("Ingrese número de vuelo: ");
    String numeroVuelo=leer.next().toUpperCase();

    switch (numeroVuelo) {
    case "HN012":
    while(repetir==false){
    System.out.println("\n");
    System.out.println("====================================");
    System.out.println("      SAN PERDO SULA »»» ROATÁN     ");
    System.out.println("===================================="); 
    System.out.println("");
    System.out.println("  DISPONIBILIDAD DE ASIENTOS  ");
    System.out.println("------------------------------"); 
    System.out.println("  "+silla_01+" || "+silla_02+" ||    || "+silla_03+" || "+silla_04);
    System.out.println("  "+silla_05+" || "+silla_06+" ||    || "+silla_07+" || "+silla_08);
    System.out.println("------------------------------");
    System.out.println("    ¡TENEMOS "+(8-asientos_sps)+" DISPONIBLES!");

    if (asientos_sps==8) {
    System.out.println("NO HAY BOLETOS, AVION LISTO PARA DESPACHAR");
    if(contador>1){
    System.out.println("");
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|              TOTAL POR TODO            |");
    System.out.println("|________________________________________|");
    System.out.println("| SUBTOTAL: L."+subtotales);
    System.out.println("| DESCUENTO: L."+descuentos);
    System.out.println("| IMPUESTO: L."+impuestos);
    System.out.println("| TOTAL A PAGAR: L."+totales);
    System.out.println("|________________________________________|");
    }                                    
    break;
    }
    else if(asientos_sps<=8){
    while(verdadero==false){                                        
    System.out.print("Seleccione un asiento: ");
    seleccion_sps=leer.next().toUpperCase();
    switch (seleccion_sps){
    case "A1": 
    if (silla01==true){
    silla_01="XX";
    codigo="SPS01";
    numeroAsiento="01";
    silla01=false;
    verdadero=true;
    asientos_sps++;
    } else if(silla01==false) {
    System.out.println("ASIENTO NO DISPONIBLE");  
    }
    break;
    case "B1":
    if (silla02==true){
    silla_02="XX";
    codigo="SPS02";
    numeroAsiento="02";
    silla02=false;
    verdadero=true;
    asientos_sps++;
    } else if(silla02==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "C1":
    if (silla03==true){
    silla_03="XX"; 
    codigo="SPS03";
    numeroAsiento="03";
    silla03=false;
    verdadero=true;
    asientos_sps++;
    } else if(silla03==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "D1": 
    if (silla04==true){
    silla_04="XX";
    codigo="SPS04";
    numeroAsiento="04";
    silla04=false;
    verdadero=true;
    asientos_sps++;
    } else if(silla04==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "A2": 
    if (silla05==true){
    silla_05="XX";
    codigo="SPS05";
    numeroAsiento="05";
    silla05=false;
    verdadero=true;
    asientos_sps++;
    } else if(silla05==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "B2": 
    if (silla06==true){
    silla_06="XX";
    codigo="SPS06";
    numeroAsiento="06";
    silla06=false;
    verdadero=true;
    asientos_sps++;
    } else if(silla06==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "C2": 
    if (silla07==true){
    silla_07="XX";
    codigo="SPS07";
    numeroAsiento="07";
    silla07=false;
    verdadero=true;
    asientos_sps++;
    } else if(silla07==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "D2":
    if (silla08==true){
    silla_08="XX";
    codigo="SPS08";
    numeroAsiento="08";
    silla08=false;
    verdadero=true;
    asientos_sps++;
    } else if(silla08==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    default:
    System.out.println("NO SE ENCUENTRA DICHO ASIENTO EN ESTE VUELO");
    break;
    }
    }
    verdadero=false;
    }
    System.out.println("\n_______________DATOS DEL PASAJERO_______________");
    System.out.println("Ejemplo 0000-0000-00000");
    while(numero_ID==false){                                    
    System.out.print("Número de Identidad: ");
    identidad=leer.next(); 
    if(identidad.matches("\\d{4}-\\d{4}-\\d{5}")) {                                                                        
    numero_ID=true;
    }}
    while(letra_nombre==false){
    System.out.print("Nombre Completo: ");
    nombre=leer.next().toUpperCase();
    if(nombre.matches("^[a-zA-Z\\s]+$")){
    letra_nombre=true;
    }}
    while(validar_edad==false){
    System.out.print("Edad: ");
    edad=leer.next();
    if(edad.matches("\\d+")) {
    validar_edad=true;
    }}
    while(aceptar_genero==false){
    System.out.print("Genero (F o M): ");
    genero=leer.next().toUpperCase();
    if (genero.length() == 1 && (genero.equalsIgnoreCase("f") || genero.equalsIgnoreCase("m"))) {
    if (genero.equalsIgnoreCase("f")) {
    aceptar_genero=true;
    genero="FEMENINO";
    } else {
    aceptar_genero=true;
    genero="MASCULINO";
    }}}                                    
    System.out.println("Asiento: "+seleccion_sps);
    System.out.print("Código de Vuelo: "+codigo);

    subtotal=precio_sps*dolar;
    impuesto=subtotal*0.07;
    edad1=Integer.parseInt(edad);
    if(edad1>65){
    descuento=subtotal*0.35;
    porcentaje="35%";
    tipoDescuento="Tercera Edad";
    }
    total=(subtotal+impuesto)-descuento;
    asientoFacturado=seleccion_sps;
    origen_destino=origen_destino1;
    System.out.println();
    System.out.println();
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|                 FACTURA                |");
    System.out.println("|________________________________________|");
    System.out.println(  "| Nombre del Cliente: "+nombre+
    "\n| Número de Identidad: "+identidad+
    "\n| Edad: "+edad+
    "\n| Genero: "+genero+                                            
    "\n| Número del Vuelo: "+numeroVuelo+
    "\n| Origen y Destino: "+origen_destino+
    "\n| Asiento: "+asientoFacturado+
    "\n| Codigo de Vuelo: "+codigo+
    "\n| Precio Unitario del Boleto: $"+precio_sps+
    "\n| Subtotal L."+subtotal+
    "\n| Descuento de "+porcentaje+" por "+tipoDescuento+" L."+descuento+
    "\n| Impuestos Aéreos del 7%: L."+impuesto+
    "\n| Total a Pagar: L."+total);
    System.out.println("|________________________________________|");
    subtotales=subtotal+subtotales;
    impuestos=impuesto+impuestos;
    descuentos=descuento+descuentos;
    totales=total+totales;
    descuento=0;
    porcentaje="0%";
    tipoDescuento="N/A";
    montoRuta_sps=total+montoRuta_sps;
    montoTotal_sps=total+montoTotal_sps; 
    listaPasajeros12+=codigo+"/"+"Asiento N°"+asientoFacturado+"."+nombre+"-"+identidad+"_"+edad+"?"+asientoFacturado+"|"+total+"&";                                
    cancelar=codigo+" / "+numeroVuelo+" / "+origen_destino+" / "+asientoFacturado+" * "+numeroAsiento+" - "+nombre+" - "+identidad+" - "+edad+" - "+asientoFacturado+"\n"+cancelar;
    numero_ID=false;
    letra_nombre=false;
    aceptar_genero=false;
    validar_edad=false;

    System.out.println("¿Desea hacer otra compra? (SI/NO): ");
    answer=leer.next().toUpperCase();
    if("SI".equalsIgnoreCase(answer) && asientos_sps>0){
    repetir=false;
    contador++;
    }else if (asientos_sps==8){
    System.out.println("NO HAY MÁS BOLETOS");
    if(contador>1){
    System.out.println("");
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|              TOTAL POR TODO            |");
    System.out.println("|________________________________________|");
    System.out.println("| SUBTOTAL: L."+subtotales);
    System.out.println("| DESCUENTO: L."+descuentos);
    System.out.println("| IMPUESTO: L."+impuestos);
    System.out.println("| TOTAL A PAGAR: L."+totales);
    System.out.println("|________________________________________|");
    }                                        
    repetir=true;
    }else if("NO".equalsIgnoreCase(answer)){
    if(contador>1){
    System.out.println("");
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|              TOTAL POR TODO            |");
    System.out.println("|________________________________________|");
    System.out.println("| SUBTOTAL: L."+subtotales);
    System.out.println("| DESCUENTO: L."+descuentos);
    System.out.println("| IMPUESTO: L."+impuestos);
    System.out.println("| TOTAL A PAGAR: L."+totales);
    System.out.println("|________________________________________|");
    }                                        
    repetir=true;
    }                                    
    //DATOS DE LA RUTA SPS-ROATÁN
    datosRuta012=codigo+" - "+numeroAsiento+" - "+nombre+" - "+identidad+" - "+asientoFacturado+"\n"+datosRuta012; 
    cantidad_pasajeros_sps++;
    }
    subtotales=0;
    impuestos=0;
    descuentos=0;
    totales=0;                                
    contador=1;                                
    repetir=false;   

    break;
    case "HN013":
    while(repetir==false){
    System.out.println("\n");
    System.out.println("====================================");
    System.out.println("        COMAYAGUA »»» ROATÁN        ");
    System.out.println("====================================");
    System.out.println("");
    System.out.println("  DISPONIBILIDAD DE ASIENTOS  ");
    System.out.println("------------------------------"); 
    System.out.println("  "+silla_09+" || "+silla_10+" ||    || "+silla_11+" || "+silla_12);
    System.out.println("  "+silla_13+" || "+silla_14+" ||    || "+silla_15+" || "+silla_16);
    System.out.println("  "+silla_17+" || "+silla_18+" ||    || "+silla_19+" || "+silla_20);
    System.out.println("  "+silla_21+" || "+silla_22+" ||    || "+silla_23+" || "+silla_24);                        
    System.out.println("------------------------------");
    System.out.println("    ¡TENEMOS "+(16-asientos_xpl)+" DISPONIBLES!");

    if (asientos_xpl==16) {
    System.out.println("NO HAY BOLETOS, AVION LISTO PARA DESPACHAR");
    if(contador>1){
    System.out.println("");
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|              TOTAL POR TODO            |");
    System.out.println("|________________________________________|");
    System.out.println("| SUBTOTAL: L."+subtotales);
    System.out.println("| DESCUENTO: L."+descuentos);
    System.out.println("| IMPUESTO: L."+impuestos);
    System.out.println("| TOTAL A PAGAR: L."+totales);
    System.out.println("|________________________________________|");
    }                                    
    break;
    }
    else if(asientos_xpl<=16){
    while(verdadero==false){                                        
    System.out.print("Seleccione un asiento: ");
    seleccion_xpl=leer.next().toUpperCase();
    switch (seleccion_xpl){
    case "A1": 
    if (silla09==true){
    silla_09="XX";
    codigo="XPL01";
    numeroAsiento1="01";
    silla09=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla09==false) {
    System.out.println("ASIENTO NO DISPONIBLE");  
    }
    break;
    case "B1":
    if (silla10==true){
    silla_10="XX";
    codigo="XPL02";
    numeroAsiento1="02";
    silla10=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla10==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "C1":
    if (silla11==true){
    silla_11="XX"; 
    codigo="XPL03";
    numeroAsiento1="03";
    silla11=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla11==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "D1": 
    if (silla12==true){
    silla_12="XX";
    codigo="XPL04";
    numeroAsiento1="04";
    silla12=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla12==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "A2": 
    if (silla13==true){
    silla_13="XX";
    codigo="XPL05";
    numeroAsiento1="05";
    silla13=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla13==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "B2": 
    if (silla14==true){
    silla_14="XX";
    codigo="XPL06";
    numeroAsiento1="06";
    silla14=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla14==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "C2": 
    if (silla15==true){
    silla_15="XX";
    codigo="XPL07";
    numeroAsiento1="07";
    silla15=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla15==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "D2":
    if (silla16==true){
    silla_16="XX";
    codigo="XPL08";
    numeroAsiento1="08";
    silla16=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla16==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "A3":
    if (silla17==true){
    silla_17="XX";
    codigo="XPL09";
    numeroAsiento1="09";
    silla17=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla17==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break; 
    case "B3": 
    if (silla18==true){
    silla_18="XX";
    codigo="XPL10";
    numeroAsiento1="10";
    silla18=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla18==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "C3": 
    if (silla19==true){
    silla_19="XX";
    codigo="XPL11";
    numeroAsiento1="11";
    silla19=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla19==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "D3":
    if (silla20==true){
    silla_20="XX";
    codigo="XPL12";
    numeroAsiento1="12";
    silla20=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla20==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "A4": 
    if (silla21==true){
    silla_21="XX";
    codigo="XPL13";
    numeroAsiento1="13";
    silla21=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla21==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;                        
    case "B4": 
    if (silla22==true){
    silla_22="XX";
    codigo="XPL14";
    numeroAsiento1="14";
    silla22=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla22==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "C4": 
    if (silla23==true){
    silla_23="XX";
    codigo="XPL15";
    numeroAsiento1="15";
    silla23=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla23==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "D4":
    if (silla24==true){
    silla_24="XX";
    codigo="XPL16";
    numeroAsiento1="16";
    silla24=false;
    verdadero=true;
    asientos_xpl++;
    } else if(silla24==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;                        
    default:
    System.out.println("NO SE ENCUENTRA DICHO ASIENTO EN ESTE VUELO");
    break;
    }
    }
    verdadero=false;
    }
    System.out.println("\n_______________DATOS DEL PASAJERO_______________");
    System.out.println("Ejemplo 0000-0000-00000");
    while(numero_ID==false){                                    
    System.out.print("Número de Identidad: ");
    identidad=leer.next(); 
    if(identidad.matches("\\d{4}-\\d{4}-\\d{5}")) {                                                                        
    numero_ID=true;
    }}
    while(letra_nombre==false){
    System.out.print("Nombre Completo: ");
    nombre=leer.next().toUpperCase();
    if(nombre.matches("^[a-zA-Z\\s]+$")){
    letra_nombre=true;
    }}
    while(validar_edad==false){
    System.out.print("Edad: ");
    edad=leer.next();
    if(edad.matches("\\d+")) {
    validar_edad=true;
    }}
    while(aceptar_genero==false){
    System.out.print("Genero (F o M): ");
    genero=leer.next().toUpperCase();
    if (genero.length() == 1 && (genero.equalsIgnoreCase("f") || genero.equalsIgnoreCase("m"))) {
    if (genero.equalsIgnoreCase("f")) {
    aceptar_genero=true;
    genero="FEMENINO";
    } else {
    aceptar_genero=true;
    genero="MASCULINO";
    }}}                                    
    System.out.println("Asiento: "+seleccion_xpl);
    System.out.print("Código de Vuelo: "+codigo);

    subtotal=precio_xpl*dolar;
    impuesto=subtotal*0.07;
    edad1=Integer.parseInt(edad);
    if(edad1>65){
    descuento=subtotal*0.35;
    porcentaje="35%";
    tipoDescuento="Tercera Edad";
    }
    total=(subtotal+impuesto)-descuento;
    asientoFacturado=seleccion_xpl;
    origen_destino=origen_destino2;
    System.out.println();
    System.out.println();
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|                 FACTURA                |");
    System.out.println("|________________________________________|");
    System.out.println(  "| Nombre del Cliente: "+nombre+
    "\n| Número de Identidad: "+identidad+
    "\n| Edad: "+edad+
    "\n| Genero: "+genero+                                            
    "\n| Número del Vuelo: "+numeroVuelo+
    "\n| Origen y Destino: "+origen_destino+
    "\n| Asiento: "+asientoFacturado+
    "\n| Codigo de Vuelo: "+codigo+
    "\n| Precio Unitario del Boleto: $"+precio_xpl+
    "\n| Subtotal L."+subtotal+
    "\n| Descuento de "+porcentaje+" por "+tipoDescuento+" L."+descuento+
    "\n| Impuestos Aéreos del 7%: L."+impuesto+
    "\n| Total a Pagar: L."+total);
    System.out.println("|________________________________________|");
    subtotales=subtotal+subtotales;
    impuestos=impuesto+impuestos;
    descuentos=descuento+descuentos;
    totales=total+totales;
    descuento=0;
    porcentaje="0%";
    tipoDescuento="N/A";
    montoRuta_xpl=total+montoRuta_xpl;
    montoTotal_xpl=total+montoTotal_xpl;
    listaPasajeros13+=codigo+"/"+"Asiento N°"+asientoFacturado+"."+nombre+"-"+identidad+"_"+edad+"?"+asientoFacturado+"|"+total+"&";                                
    cancelar1=codigo+" / "+numeroVuelo+" / "+origen_destino+" / "+asientoFacturado+" * "+numeroAsiento1+" - "+nombre+" - "+identidad+" - "+edad+" - "+asientoFacturado+"\n"+cancelar1;
    numero_ID=false;
    letra_nombre=false;
    aceptar_genero=false;
    validar_edad=false;

    System.out.println("¿Desea hacer otra compra? (SI/NO): ");
    answer=leer.next().toUpperCase();
    if("SI".equalsIgnoreCase(answer) && asientos_xpl>0){
    repetir=false;
    contador++;
    }else if (asientos_xpl==16){
    System.out.println("NO HAY MÁS BOLETOS");
    if(contador>1){
    System.out.println("");
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|              TOTAL POR TODO            |");
    System.out.println("|________________________________________|");
    System.out.println("| SUBTOTAL: L."+subtotales);
    System.out.println("| DESCUENTO: L."+descuentos);
    System.out.println("| IMPUESTO: L."+impuestos);
    System.out.println("| TOTAL A PAGAR: L."+totales);
    System.out.println("|________________________________________|");
    }                                        
    repetir=true;
    }else if("NO".equalsIgnoreCase(answer)){
    if(contador>1){
    System.out.println("");
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|              TOTAL POR TODO            |");
    System.out.println("|________________________________________|");
    System.out.println("| SUBTOTAL: L."+subtotales);
    System.out.println("| DESCUENTO: L."+descuentos);
    System.out.println("| IMPUESTO: L."+impuestos);
    System.out.println("| TOTAL A PAGAR: L."+totales);
    System.out.println("|________________________________________|");
    }                                        
    repetir=true;
    }                                    
    //DATOS DE LA RUTA COMAYAGUA-ROATÁN
    datosRuta013=codigo+" - "+numeroAsiento1+" - "+nombre+" - "+identidad+" - "+asientoFacturado+"\n"+datosRuta013; 
    cantidad_pasajeros_xpl++;
    }
    subtotales=0;
    impuestos=0;
    descuentos=0;
    totales=0;                                
    contador=1;                                
    repetir=false;                        

    break;
    case "HN016":
    while(repetir==false){
    System.out.println("\n");
    System.out.println("====================================");
    System.out.println("   TEGUCIGALPA »»» SAN PEDRO SULA   ");
    System.out.println("====================================");
    System.out.println("");
    System.out.println("  DISPONIBILIDAD DE ASIENTOS  ");
    System.out.println("------------------------------"); 
    System.out.println("  "+silla_25+" || "+silla_26+" ||    || "+silla_27+" || "+silla_28);
    System.out.println("  "+silla_29+" || "+silla_30+" ||    || "+silla_31+" || "+silla_32);
    System.out.println("  "+silla_33+" || "+silla_34+" ||    || "+silla_V1+" || "+silla_V2);    
    System.out.println("------------------------------");
    System.out.println("    ¡TENEMOS "+(10-asientos_tgu)+" DISPONIBLES!");

    if (asientos_tgu==10) {
    System.out.println("NO HAY BOLETOS, AVION LISTO PARA DESPACHAR");
    if(contador>1){
    System.out.println("");
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|              TOTAL POR TODO            |");
    System.out.println("|________________________________________|");
    System.out.println("| SUBTOTAL: L."+subtotales);
    System.out.println("| DESCUENTO: L."+descuentos);
    System.out.println("| IMPUESTO: L."+impuestos);
    System.out.println("| TOTAL A PAGAR: L."+totales);
    System.out.println("|________________________________________|");
    }                                    
    break;
    }
    else if(asientos_tgu<=8){
    while(verdadero==false){                                        
    System.out.print("Seleccione un asiento: ");
    seleccion_tgu=leer.next().toUpperCase();
    switch (seleccion_tgu){
    case "A1": 
    if (silla25==true){
    silla_25="XX";
    codigo="TGU01";
    numeroAsiento2="01";
    silla25=false;
    verdadero=true;
    asientos_tgu++;
    } else if(silla25==false) {
    System.out.println("ASIENTO NO DISPONIBLE");  
    }
    break;
    case "B1":
    if (silla26==true){
    silla_26="XX";
    codigo="TGU02";
    numeroAsiento2="02";
    silla26=false;
    verdadero=true;
    asientos_tgu++;
    } else if(silla26==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "C1":
    if (silla27==true){
    silla_27="XX"; 
    codigo="TGU03";
    numeroAsiento2="03";
    silla27=false;
    verdadero=true;
    asientos_tgu++;
    } else if(silla27==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "D1": 
    if (silla28==true){
    silla_28="XX";
    codigo="TGU04";
    numeroAsiento2="04";
    silla28=false;
    verdadero=true;
    asientos_tgu++;
    } else if(silla28==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "A2": 
    if (silla29==true){
    silla_29="XX";
    codigo="TGU05";
    numeroAsiento2="05";
    silla29=false;
    verdadero=true;
    asientos_tgu++;
    } else if(silla29==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "B2": 
    if (silla30==true){
    silla_30="XX";
    codigo="TGU06";
    numeroAsiento2="06";
    silla30=false;
    verdadero=true;
    asientos_tgu++;
    } else if(silla30==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "C2": 
    if (silla31==true){
    silla_31="XX";
    codigo="TGU07";
    numeroAsiento2="07";
    silla31=false;
    verdadero=true;
    asientos_tgu++;
    } else if(silla31==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "D2":
    if (silla32==true){
    silla_32="XX";
    codigo="TGU08";
    numeroAsiento2="08";
    silla32=false;
    verdadero=true;
    asientos_tgu++;
    } else if(silla32==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "A3":
    if (silla33==true){
    silla_34="XX";
    codigo="TGU09";
    numeroAsiento2="09";
    silla33=false;
    verdadero=true;
    asientos_tgu++;
    } else if(silla33==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "B3":
    if (silla34==true){
    silla_34="XX";
    codigo="TGU10";
    numeroAsiento2="10";
    silla34=false;
    verdadero=true;
    asientos_tgu++;
    } else if(silla34==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    default:
    System.out.println("NO SE ENCUENTRA DICHO ASIENTO EN ESTE VUELO");
    break;
    }
    }
    verdadero=false;
    }
    System.out.println("\n_______________DATOS DEL PASAJERO_______________");
    System.out.println("Ejemplo 0000-0000-00000");
    while(numero_ID==false){                                    
    System.out.print("Número de Identidad: ");
    identidad=leer.next(); 
    if(identidad.matches("\\d{4}-\\d{4}-\\d{5}")) {                                                                        
    numero_ID=true;
    }}
    while(letra_nombre==false){
    System.out.print("Nombre Completo: ");
    nombre=leer.next().toUpperCase();
    if(nombre.matches("^[a-zA-Z\\s]+$")){
    letra_nombre=true;
    }}
    while(validar_edad==false){
    System.out.print("Edad: ");
    edad=leer.next();
    if(edad.matches("\\d+")) {
    validar_edad=true;
    }}
    while(aceptar_genero==false){
    System.out.print("Genero (F o M): ");
    genero=leer.next().toUpperCase();
    if (genero.length() == 1 && (genero.equalsIgnoreCase("f") || genero.equalsIgnoreCase("m"))) {
    if (genero.equalsIgnoreCase("f")) {
    aceptar_genero=true;
    genero="FEMENINO";
    } else {
    aceptar_genero=true;
    genero="MASCULINO";
    }}}                                    
    System.out.println("Asiento: "+seleccion_tgu);
    System.out.print("Código de Vuelo: "+codigo);

    subtotal=precio_tgu*dolar;
    impuesto=subtotal*0.07;
    edad1=Integer.parseInt(edad);
    if(edad1>65){
    descuento=subtotal*0.35;
    porcentaje="35%";
    tipoDescuento="Tercera Edad";
    }
    total=(subtotal+impuesto)-descuento;
    asientoFacturado=seleccion_tgu;
    origen_destino=origen_destino3;
    System.out.println();
    System.out.println();
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|                 FACTURA                |");
    System.out.println("|________________________________________|");
    System.out.println(  "| Nombre del Cliente: "+nombre+
    "\n| Número de Identidad: "+identidad+
    "\n| Edad: "+edad+
    "\n| Genero: "+genero+                                            
    "\n| Número del Vuelo: "+numeroVuelo+
    "\n| Origen y Destino: "+origen_destino+
    "\n| Asiento: "+asientoFacturado+
    "\n| Codigo de Vuelo: "+codigo+
    "\n| Precio Unitario del Boleto: $"+precio_tgu+
    "\n| Subtotal L."+subtotal+
    "\n| Descuento de "+porcentaje+" por "+tipoDescuento+" L."+descuento+
    "\n| Impuestos Aéreos del 7%: L."+impuesto+
    "\n| Total a Pagar: L."+total);
    System.out.println("|________________________________________|");
    subtotales=subtotal+subtotales;
    impuestos=impuesto+impuestos;
    descuentos=descuento+descuentos;
    totales=total+totales;
    descuento=0;
    porcentaje="0%";
    tipoDescuento="N/A";
    montoRuta_tgu=total+montoRuta_tgu;
    montoTotal_tgu=total+montoTotal_tgu; 
    listaPasajeros16+=codigo+"/"+"Asiento N°"+asientoFacturado+"."+nombre+"-"+identidad+"_"+edad+"?"+asientoFacturado+"|"+total+"&";                                
    cancelar2=codigo+" / "+numeroVuelo+" / "+origen_destino+" / "+asientoFacturado+" * "+numeroAsiento2+" - "+nombre+" - "+identidad+" - "+edad+" - "+asientoFacturado+"\n"+cancelar;
    numero_ID=false;
    letra_nombre=false;
    aceptar_genero=false;
    validar_edad=false;

    System.out.println("¿Desea hacer otra compra? (SI/NO): ");
    answer=leer.next().toUpperCase();
    if("SI".equalsIgnoreCase(answer) && asientos_tgu>0){
    repetir=false;
    contador++;
    }else if (asientos_tgu==10){
    System.out.println("NO HAY MÁS BOLETOS");
    if(contador>1){
    System.out.println("");
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|              TOTAL POR TODO            |");
    System.out.println("|________________________________________|");
    System.out.println("| SUBTOTAL: L."+subtotales);
    System.out.println("| DESCUENTO: L."+descuentos);
    System.out.println("| IMPUESTO: L."+impuestos);
    System.out.println("| TOTAL A PAGAR: L."+totales);
    System.out.println("|________________________________________|");
    }                                        
    repetir=true;
    }else if("NO".equalsIgnoreCase(answer)){
    if(contador>1){
    System.out.println("");
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|              TOTAL POR TODO            |");
    System.out.println("|________________________________________|");
    System.out.println("| SUBTOTAL: L."+subtotales);
    System.out.println("| DESCUENTO: L."+descuentos);
    System.out.println("| IMPUESTO: L."+impuestos);
    System.out.println("| TOTAL A PAGAR: L."+totales);
    System.out.println("|________________________________________|");
    }                                        
    repetir=true;
    }                                    
    //DATOS DE LA RUTA COMAYAGUA-ROATÁN
    datosRuta016=codigo+" - "+numeroAsiento+" - "+nombre+" - "+identidad+" - "+asientoFacturado+"\n"+datosRuta012; 
    cantidad_pasajeros_tgu++;
    }
    subtotales=0;
    impuestos=0;
    descuentos=0;
    totales=0;                                
    contador=1;                                
    repetir=false;    
    
    
    break;
    case "HN019":
    while(repetir==false){
    System.out.println("\n");
    System.out.println("====================================");
    System.out.println("           CEIBA »»» ROATÁN         ");
    System.out.println("====================================");
    System.out.println("");
    System.out.println("  DISPONIBILIDAD DE ASIENTOS  ");
    System.out.println("------------------------------"); 
    System.out.println("  "+silla_35+" || "+silla_36+" ||    || "+silla_37+" || "+silla_38);
    System.out.println("  "+silla_39+" || "+silla_40+" ||    || "+silla_41+" || "+silla_42);
    System.out.println("  "+silla_43+" || "+silla_44+" ||    || "+silla_45+" || "+silla_46);
    System.out.println("  "+silla_47+" || "+silla_48+" ||    || "+silla_49+" || "+silla_50);
    System.out.println("  "+silla_51+" || "+silla_52+" ||    || "+silla_53+" || "+silla_54);        
    System.out.println("------------------------------");
    System.out.println("    ¡TENEMOS "+(20-asientos_lce)+" DISPONIBLES!");

    if (asientos_lce==20) {
    System.out.println("NO HAY BOLETOS, AVION LISTO PARA DESPACHAR");
    if(contador>1){
    System.out.println("");
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|              TOTAL POR TODO            |");
    System.out.println("|________________________________________|");
    System.out.println("| SUBTOTAL: L."+subtotales);
    System.out.println("| DESCUENTO: L."+descuentos);
    System.out.println("| IMPUESTO: L."+impuestos);
    System.out.println("| TOTAL A PAGAR: L."+totales);
    System.out.println("|________________________________________|");
    }                                    
    break;
    }
    else if(asientos_lce<=20){
    while(verdadero==false){                                        
    System.out.print("Seleccione un asiento: ");
    seleccion_lce=leer.next().toUpperCase();
    switch (seleccion_lce){
    case "A1": 
    if (silla35==true){
    silla_35="XX";
    codigo="LCE01";
    numeroAsiento3="01";
    silla35=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla35==false) {
    System.out.println("ASIENTO NO DISPONIBLE");  
    }
    break;
    case "B1":
    if (silla36==true){
    silla_36="XX";
    codigo="LCE02";
    numeroAsiento3="02";
    silla36=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla36==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "C1":
    if (silla37==true){
    silla_37="XX"; 
    codigo="LCE03";
    numeroAsiento3="03";
    silla37=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla37==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "D1": 
    if (silla38==true){
    silla_38="XX";
    codigo="LCE04";
    numeroAsiento3="04";
    silla38=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla38==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "A2": 
    if (silla39==true){
    silla_39="XX";
    codigo="LCE05";
    numeroAsiento3="05";
    silla39=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla39==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "B2": 
    if (silla40==true){
    silla_40="XX";
    codigo="LCE06";
    numeroAsiento3="06";
    silla40=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla40==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "C2": 
    if (silla41==true){
    silla_41="XX";
    codigo="LCE07";
    numeroAsiento3="07";
    silla41=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla41==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "D2":
    if (silla42==true){
    silla_42="XX";
    codigo="LCE08";
    numeroAsiento3="08";
    silla42=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla42==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "A3":
    if (silla43==true){
    silla_43="XX";
    codigo="LCE09";
    numeroAsiento3="09";
    silla43=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla43==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "B3":
    if (silla44==true){
    silla_44="XX";
    codigo="LCE10";
    numeroAsiento3="10";
    silla44=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla44==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "C3":
    if (silla45==true){
    silla_45="XX";
    codigo="LCE11";
    numeroAsiento3="11";
    silla45=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla45==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "D3":
    if (silla46==true){
    silla_46="XX";
    codigo="LCE12";
    numeroAsiento3="12";
    silla46=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla46==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "A4":
    if (silla47==true){
    silla_47="XX";
    codigo="LCE13";
    numeroAsiento3="13";
    silla47=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla47==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;  
    case "B4":
    if (silla48==true){
    silla_48="XX";
    codigo="LCE14";
    numeroAsiento3="14";
    silla42=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla48==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "C4":
    if (silla49==true){
    silla_49="XX";
    codigo="LCE15";
    numeroAsiento3="15";
    silla49=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla49==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "D4":
    if (silla50==true){
    silla_50="XX";
    codigo="LCE16";
    numeroAsiento3="16";
    silla50=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla50==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "A5":
    if (silla51==true){
    silla_51="XX";
    codigo="LCE17";
    numeroAsiento3="17";
    silla51=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla51==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "B5":
    if (silla52==true){
    silla_52="XX";
    codigo="LCE18";
    numeroAsiento3="18";
    silla52=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla52==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "C5":
    if (silla53==true){
    silla_53="XX";
    codigo="LCE19";
    numeroAsiento3="19";
    silla53=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla53==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;
    case "D5":
    if (silla54==true){
    silla_54="XX";
    codigo="LCE20";
    numeroAsiento3="20";
    silla54=false;
    verdadero=true;
    asientos_lce++;
    } else if(silla54==false) {
    System.out.println("ASIENTO NO DISPONIBLE"); 
    }                                            
    break;        
    default:
    System.out.println("NO SE ENCUENTRA DICHO ASIENTO EN ESTE VUELO");
    break;
    }
    }
    verdadero=false;
    }
    System.out.println("\n_______________DATOS DEL PASAJERO_______________");
    System.out.println("Ejemplo 0000-0000-00000");
    while(numero_ID==false){                                    
    System.out.print("Número de Identidad: ");
    identidad=leer.next(); 
    if(identidad.matches("\\d{4}-\\d{4}-\\d{5}")) {                                                                        
    numero_ID=true;
    }}
    while(letra_nombre==false){
    System.out.print("Nombre Completo: ");
    nombre=leer.next().toUpperCase();
    if(nombre.matches("^[a-zA-Z\\s]+$")){
    letra_nombre=true;
    }}
    while(validar_edad==false){
    System.out.print("Edad: ");
    edad=leer.next();
    if(edad.matches("\\d+")) {
    validar_edad=true;
    }}
    while(aceptar_genero==false){
    System.out.print("Genero (F o M): ");
    genero=leer.next().toUpperCase();
    if (genero.length() == 1 && (genero.equalsIgnoreCase("f") || genero.equalsIgnoreCase("m"))) {
    if (genero.equalsIgnoreCase("f")) {
    aceptar_genero=true;
    genero="FEMENINO";
    } else {
    aceptar_genero=true;
    genero="MASCULINO";
    }}}                                    
    System.out.println("Asiento: "+seleccion_lce);
    System.out.print("Código de Vuelo: "+codigo);

    subtotal=precio_lce*dolar;
    impuesto=subtotal*0.07;
    edad1=Integer.parseInt(edad);
    if(edad1>65){
    descuento=subtotal*0.35;
    porcentaje="35%";
    tipoDescuento="Tercera Edad";
    }
    total=(subtotal+impuesto)-descuento;
    asientoFacturado=seleccion_lce;
    origen_destino=origen_destino4;
    System.out.println();
    System.out.println();
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|                 FACTURA                |");
    System.out.println("|________________________________________|");
    System.out.println(  "| Nombre del Cliente: "+nombre+
    "\n| Número de Identidad: "+identidad+
    "\n| Edad: "+edad+
    "\n| Genero: "+genero+                                            
    "\n| Número del Vuelo: "+numeroVuelo+
    "\n| Origen y Destino: "+origen_destino+
    "\n| Asiento: "+asientoFacturado+
    "\n| Codigo de Vuelo: "+codigo+
    "\n| Precio Unitario del Boleto: $"+precio_sps+
    "\n| Subtotal L."+subtotal+
    "\n| Descuento de "+porcentaje+" por "+tipoDescuento+" L."+descuento+
    "\n| Impuestos Aéreos del 7%: L."+impuesto+
    "\n| Total a Pagar: L."+total);
    System.out.println("|________________________________________|");
    subtotales=subtotal+subtotales;
    impuestos=impuesto+impuestos;
    descuentos=descuento+descuentos;
    totales=total+totales;
    descuento=0;
    porcentaje="0%";
    tipoDescuento="N/A";
    montoRuta_lce=total+montoRuta_lce;
    montoTotal_lce=total+montoTotal_lce; 
    listaPasajeros19+=codigo+"/"+"Asiento N°"+asientoFacturado+"."+nombre+"-"+identidad+"_"+edad+"?"+asientoFacturado+"|"+total+"&";                                
    cancelar3=codigo+" / "+numeroVuelo+" / "+origen_destino+" / "+asientoFacturado+" * "+numeroAsiento3+" - "+nombre+" - "+identidad+" - "+edad+" - "+asientoFacturado+"\n"+cancelar;
    numero_ID=false;
    letra_nombre=false;
    aceptar_genero=false;
    validar_edad=false;

    System.out.println("¿Desea hacer otra compra? (SI/NO): ");
    answer=leer.next().toUpperCase();
    if("SI".equalsIgnoreCase(answer) && asientos_lce>0){
    repetir=false;
    contador++;
    }else if (asientos_lce==20){
    System.out.println("NO HAY MÁS BOLETOS");
    if(contador>1){
    System.out.println("");
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|              TOTAL POR TODO            |");
    System.out.println("|________________________________________|");
    System.out.println("| SUBTOTAL: L."+subtotales);
    System.out.println("| DESCUENTO: L."+descuentos);
    System.out.println("| IMPUESTO: L."+impuestos);
    System.out.println("| TOTAL A PAGAR: L."+totales);
    System.out.println("|________________________________________|");
    }                                        
    repetir=true;
    }else if("NO".equalsIgnoreCase(answer)){
    if(contador>1){
    System.out.println("");
    System.out.println("|¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯|");
    System.out.println("|              TOTAL POR TODO            |");
    System.out.println("|________________________________________|");
    System.out.println("| SUBTOTAL: L."+subtotales);
    System.out.println("| DESCUENTO: L."+descuentos);
    System.out.println("| IMPUESTO: L."+impuestos);
    System.out.println("| TOTAL A PAGAR: L."+totales);
    System.out.println("|________________________________________|");
    }                                        
    repetir=true;
    }                                    
    //DATOS DE LA RUTA 
    datosRuta019=codigo+" - "+numeroAsiento+" - "+nombre+" - "+identidad+" - "+asientoFacturado+"\n"+datosRuta012; 
    cantidad_pasajeros_lce++;
    }
    subtotales=0;
    impuestos=0;
    descuentos=0;
    totales=0;                                
    contador=1;                                
    repetir=false;    

    break;
    default:
    System.out.println("» NÚMERO DE VUELO INVÁLIDO «");
    break;
    }
    break;
    
    case 2:
    System.out.println("\n");
    System.out.println("==============================================");
    System.out.println("                CANCELAR BOLETO               ");
    System.out.println("==============================================");
    System.out.println("_______________________________________________");
    System.out.println("‖ • HN012 - "+origen_destino1+"          "+"• ‖");
    System.out.println("‖ • HN013 - "+origen_destino2+"               "+"• ‖");
    System.out.println("‖ • HN016 - "+origen_destino3+"     "+"• ‖");
    System.out.println("‖ • HN019 - "+origen_destino4+"                   "+"• ‖");
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");            
    System.out.print("Ingrese el Número de Vuelo: ");
    String answers=leer.next().toUpperCase();

    switch(answers){
    case "HN012":
    System.out.print("Ingrese su código de vuelo a cancelar (MAYUSCULAS): "); //Un codigo debe ser original y no modificable
    codigoCancelar = leer.next();

    // Buscar el vuelo a cancelar en la cadena 'cancelar'
    int indice = cancelar.indexOf(codigoCancelar);
    if (indice != -1) {
    int next = cancelar.indexOf("\n", indice);
    if (next != -1) {
    String vueloCancelado = cancelar.substring(indice, next);
    String[] infoVuelo = vueloCancelado.split(" / ");

    numeroVuelo = infoVuelo[1];
    origen_destino = infoVuelo[2];
    asientoFacturado = infoVuelo[3];
    int espacioIndex = asientoFacturado.indexOf(" * ");
    if (espacioIndex != -1) {
    asientoFacturado = asientoFacturado.substring(0, espacioIndex);
    }

    // Imprimir la información del vuelo a cancelar
    System.out.println("----------------------------------------------");
    System.out.println("Número de Vuelo: " + numeroVuelo);
    System.out.println("Origen y Destino: " + origen_destino);
    System.out.println("Asiento del Pasajero: " + asientoFacturado);
    System.out.println("----------------------------------------------");

    // Preguntar al usuario si realmente desea cancelar el vuelo
    System.out.print("¿Desea cancelar este vuelo? (SI/NO): ");
    String respuestas = leer.next().toUpperCase();
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
    if ("SI".equals(respuestas)) {
    // Eliminar el vuelo cancelado de la cadena 'cancelar'
    cancelar = cancelar.replace(vueloCancelado + "\n", "");

    int index2=listaPasajeros12.indexOf(codigo);
    int index7=listaPasajeros12.indexOf("&", index2);
    String Boleto = listaPasajeros12.substring(index2, index7);


    int index4 = Boleto.indexOf( "°");
    int index5 = Boleto.indexOf(".");
    int index6 = Boleto.indexOf("|") ;

    if (index4!= -1 && index5!= -1 && index6!= -1) {
    String asientoFacturadoCancelar= Boleto.substring(index4+1, index5);

    double totalCancelar=Double.parseDouble(Boleto.substring(index6+1, index7-1)); 

    /*System.out.print("Numero de vuelo:"+codigoCancelar+ "\n"+
    "Origen: "+ origen + "\n"+
    "Destino: " + destino + "\n" +
    "Asiento del Pasajero:" + asientoFacturado);*/

    /*System.out.println( "\nDesea cancelar este boleto?");
    String respuestas=leer.next();
    if (respuestas.equalsIgnoreCase ( "si")) {*/

    int index = listaPasajeros12.indexOf(codigoCancelar);
    if (index != -1) {
    int finalLinea= listaPasajeros12.indexOf("\n", index);
    if (finalLinea != -1) {
    String resultado=listaPasajeros12.substring (index, finalLinea);

    // Se remueve de la lista de listaPasajeros12
    listaPasajeros12=listaPasajeros12.replace(resultado + "\n", ""); 
    }
    }
    montoTotal_sps=montoTotal_sps-totalCancelar;        
    }                    

    //La actualización de los asientos
    //HN012
    if("SPS01".equals(codigoCancelar)){
    silla_01="A1";
    silla01=true;
    cantidad_pasajeros_sps--;
    asientos_sps--;
    } else if("SPS02".equals(codigoCancelar)){
    silla_02="B1";
    silla02=true;
    cantidad_pasajeros_sps--;
    asientos_sps--;
    } else if("SPS03".equals(codigoCancelar)){
    silla_03="C1";
    silla03=true;
    cantidad_pasajeros_sps--;
    asientos_sps--;
    } else if("SPS04".equals(codigoCancelar)){
    silla_04="D1";
    silla04=true;
    cantidad_pasajeros_sps--;  
    asientos_sps--;
    } else if("SPS05".equals(codigoCancelar)){
    silla_05="A2";
    silla05=true;
    cantidad_pasajeros_sps--;
    asientos_sps--;
    } else if("SPS06".equals(codigoCancelar)){
    silla_06="B2";
    silla06=true;
    cantidad_pasajeros_sps--;
    asientos_sps--;
    } else if("SPS07".equals(codigoCancelar)){
    silla_07="C2";
    silla07=true;
    cantidad_pasajeros_sps--;
    asientos_sps--;
    } else if("SPS08".equals(codigoCancelar)){
    silla_08="D2";
    silla08=true;
    cantidad_pasajeros_sps--;
    asientos_sps--;
    }

    System.out.println("Vuelo con código " + codigoCancelar + " ha sido cancelado exitosamente.");
    }else {
    System.out.println("La cancelación del vuelo ha sido cancelada.");
    }
    } else {
    System.out.println("No se pudo encontrar el vuelo con código " + codigoCancelar);
    }
    } else {
    System.out.println("No se pudo encontrar el vuelo con código " + codigoCancelar);
    }
    break;
    case "HN013":
    System.out.print("Ingrese su código de vuelo a cancelar (MAYUSCULAS): "); //Un codigo debe ser original y no modificable
    codigoCancelar = leer.next();

    // Buscar el vuelo a cancelar en la cadena 'cancelar'
    int indice1 = cancelar1.indexOf(codigoCancelar);
    if (indice1 != -1) {
    int next1 = cancelar1.indexOf("\n", indice1);
    if (next1 != -1) {
    String vueloCancelado1 = cancelar1.substring(indice1, next1);
    String[] infoVuelo1 = vueloCancelado1.split(" / ");

    numeroVuelo = infoVuelo1[1];
    origen_destino = infoVuelo1[2];
    asientoFacturado = infoVuelo1[3];
    int espacioIndex = asientoFacturado.indexOf(" * ");
    if (espacioIndex != -1) {
    asientoFacturado = asientoFacturado.substring(0, espacioIndex);
    }

    // Imprimir la información del vuelo a cancelar
    System.out.println("----------------------------------------------");
    System.out.println("Número de Vuelo: " + numeroVuelo);
    System.out.println("Origen y Destino: " + origen_destino);
    System.out.println("Asiento del Pasajero: " + asientoFacturado);
    System.out.println("----------------------------------------------");

    // Preguntar al usuario si realmente desea cancelar el vuelo
    System.out.print("¿Desea cancelar este vuelo? (SI/NO): ");
    String respuestas = leer.next().toUpperCase();
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");

    if ("SI".equals(respuestas)) {
    // Eliminar el vuelo cancelado de la cadena 'cancelar'
    cancelar1 = cancelar1.replace(vueloCancelado1 + "\n", "");


    int index2=listaPasajeros13.indexOf(codigo);
    int index7=listaPasajeros13.indexOf("&", index2);
    String Boleto = listaPasajeros13.substring(index2, index7);


    int index4 = Boleto.indexOf( "°");
    int index5 = Boleto.indexOf(".");
    int index6 = Boleto.indexOf("|") ;

    if (index4!= -1 && index5!= -1 && index6!= -1) {
    String asientoFacturadoCancelar= Boleto.substring(index4+1, index5);

    double totalCancelar=Double.parseDouble(Boleto.substring(index6+1, index7-1)); 

    /*System.out.print("Numero de vuelo:"+codigoCancelar+ "\n"+
    "Origen: "+ origen + "\n"+
    "Destino: " + destino + "\n" +
    "Asiento del Pasajero:" + asientoFacturado);*/

    /*System.out.println( "\nDesea cancelar este boleto?");
    String respuestas=leer.next();
    if (respuestas.equalsIgnoreCase ( "si")) {*/

    int index = listaPasajeros13.indexOf(codigoCancelar);
    if (index != -1) {
    int finalLinea= listaPasajeros13.indexOf("\n", index);
    if (finalLinea != -1) {
    String resultado=listaPasajeros13.substring (index, finalLinea);

    // Se remueve de la lista de listaPasajeros12
    listaPasajeros13=listaPasajeros13.replace(resultado + "\n", ""); 
    }
    }
    montoTotal_xpl=montoTotal_xpl-totalCancelar;        
    }
    //La actualización de los asientos
    //HN013
    if("XPL01".equals(codigoCancelar)){
    silla_09="A1";
    silla09=true;
    cantidad_pasajeros_xpl--;
    asientos_xpl--;
    } else if("XPL02".equals(codigoCancelar)){
    silla_10="B1";
    silla10=true;
    cantidad_pasajeros_xpl--;
    asientos_xpl--;
    } else if("XPL03".equals(codigoCancelar)){
    silla_11="C1";
    silla11=true;
    cantidad_pasajeros_xpl--;
    asientos_xpl--;
    } else if("XPL04".equals(codigoCancelar)){
    silla_12="D1";
    silla12=true;
    cantidad_pasajeros_xpl--;  
    asientos_xpl--;
    } else if("XPL05".equals(codigoCancelar)){
    silla_13="A2";
    silla13=true;
    cantidad_pasajeros_xpl--;
    asientos_xpl--;
    } else if("XPL06".equals(codigoCancelar)){
    silla_14="B2";
    silla14=true;
    cantidad_pasajeros_xpl--;
    asientos_xpl++;
    } else if("XPL07".equals(codigoCancelar)){
    silla_15="C2";
    silla15=true;
    cantidad_pasajeros_sps--;
    asientos_sps--;
    } else if("XPL08".equals(codigoCancelar)){
    silla_16="D2";
    silla16=true;
    cantidad_pasajeros_sps--;
    asientos_sps--;
    } else if("XPL09".equals(codigoCancelar)){
    silla_17="A3";
    silla17=true;
    cantidad_pasajeros_xpl--;
    asientos_xpl--;
    } else if("XPL10".equals(codigoCancelar)){
    silla_18="B3";
    silla18=true;
    cantidad_pasajeros_xpl--;
    asientos_xpl--;
    } else if("XPL11".equals(codigoCancelar)){
    silla_19="C3";
    silla19=true;
    cantidad_pasajeros_xpl--;
    asientos_xpl--;
    } else if("XPL12".equals(codigoCancelar)){
    silla_20="D3";
    silla20=true;
    cantidad_pasajeros_xpl--;  
    asientos_xpl--;
    } else if("XPL13".equals(codigoCancelar)){
    silla_21="A4";
    silla21=true;
    cantidad_pasajeros_xpl--;
    asientos_xpl--;
    } else if("XPL14".equals(codigoCancelar)){
    silla_22="B4";
    silla22=true;
    cantidad_pasajeros_xpl--;
    asientos_xpl++;
    } else if("XPL15".equals(codigoCancelar)){
    silla_23="C4";
    silla23=true;
    cantidad_pasajeros_sps--;
    asientos_sps--;
    } else if("XPL16".equals(codigoCancelar)){
    silla_24="D4";
    silla24=true;
    cantidad_pasajeros_sps--;
    asientos_sps--;
    }
    System.out.println("Vuelo con código " + codigoCancelar + " ha sido cancelado exitosamente.");
    } else {
    System.out.println("La cancelación del vuelo ha sido cancelada.");
    }
    } else {
    System.out.println("No se pudo encontrar el vuelo con código " + codigoCancelar);
    }
    } else {
    System.out.println("No se pudo encontrar el vuelo con código " + codigoCancelar);
    }                    
    break;
    case "HN016":
    System.out.print("Ingrese su código de vuelo a cancelar (MAYUSCULAS): "); //Un codigo debe ser original y no modificable
    codigoCancelar = leer.next();

    // Buscar el vuelo a cancelar en la cadena 'cancelar'
    int indice2 = cancelar2.indexOf(codigoCancelar);
    if (indice2 != -1) {
    int next2 = cancelar2.indexOf("\n", indice2);
    if (next2 != -1) {
    String vueloCancelado2 = cancelar2.substring(indice2, next2);
    String[] infoVuelo2 = vueloCancelado2.split(" / ");

    numeroVuelo = infoVuelo2[1];
    origen_destino = infoVuelo2[2];
    asientoFacturado = infoVuelo2[3];
    int espacioIndex2 = asientoFacturado.indexOf(" * ");
    if (espacioIndex2 != -1) {
    asientoFacturado = asientoFacturado.substring(0, espacioIndex2);
    }

    // Imprimir la información del vuelo a cancelar
    System.out.println("----------------------------------------------");
    System.out.println("Número de Vuelo: " + numeroVuelo);
    System.out.println("Origen y Destino: " + origen_destino);
    System.out.println("Asiento del Pasajero: " + asientoFacturado);
    System.out.println("----------------------------------------------");

    // Preguntar al usuario si realmente desea cancelar el vuelo
    System.out.print("¿Desea cancelar este vuelo? (SI/NO): ");
    String respuestas = leer.next().toUpperCase();
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
    if ("SI".equals(respuestas)) {
    // Eliminar el vuelo cancelado de la cadena 'cancelar'
    cancelar2 = cancelar2.replace(vueloCancelado2 + "\n", "");

    int index2=listaPasajeros16.indexOf(codigo);
    int index7=listaPasajeros16.indexOf("&", index2);
    String Boleto = listaPasajeros16.substring(index2, index7);


    int index4 = Boleto.indexOf( "°");
    int index5 = Boleto.indexOf(".");
    int index6 = Boleto.indexOf("|") ;

    if (index4!= -1 && index5!= -1 && index6!= -1) {
    String asientoFacturadoCancelar= Boleto.substring(index4+1, index5);

    double totalCancelar=Double.parseDouble(Boleto.substring(index6+1, index7-1)); 

    /*System.out.print("Numero de vuelo:"+codigoCancelar+ "\n"+
    "Origen: "+ origen + "\n"+
    "Destino: " + destino + "\n" +
    "Asiento del Pasajero:" + asientoFacturado);*/

    /*System.out.println( "\nDesea cancelar este boleto?");
    String respuestas=leer.next();
    if (respuestas.equalsIgnoreCase ( "si")) {*/

    int index = listaPasajeros16.indexOf(codigoCancelar);
    if (index != -1) {
    int finalLinea= listaPasajeros16.indexOf("\n", index);
    if (finalLinea != -1) {
    String resultado=listaPasajeros16.substring (index, finalLinea);

    // Se remueve de la lista de listaPasajeros12
    listaPasajeros16=listaPasajeros16.replace(resultado + "\n", ""); 
    }
    }
    montoTotal_tgu=montoTotal_tgu-totalCancelar;        
    }                    

    //La actualización de los asientos
    //HN012
    if("TGU01".equals(codigoCancelar)){
    silla_25="A1";
    silla25=true;
    cantidad_pasajeros_tgu--;
    asientos_tgu--;
    } else if("TGU02".equals(codigoCancelar)){
    silla_26="B1";
    silla26=true;
    cantidad_pasajeros_tgu--;
    asientos_tgu--;
    } else if("TGU03".equals(codigoCancelar)){
    silla_27="C1";
    silla27=true;
    cantidad_pasajeros_tgu--;
    asientos_tgu--;
    } else if("TGU04".equals(codigoCancelar)){
    silla_28="D1";
    silla28=true;
    cantidad_pasajeros_tgu--;  
    asientos_tgu--;
    } else if("TGU05".equals(codigoCancelar)){
    silla_29="A2";
    silla29=true;
    cantidad_pasajeros_tgu--;
    asientos_tgu--;
    } else if("TGU06".equals(codigoCancelar)){
    silla_30="B2";
    silla30=true;
    cantidad_pasajeros_tgu--;
    asientos_tgu--;
    } else if("TGU07".equals(codigoCancelar)){
    silla_31="C2";
    silla31=true;
    cantidad_pasajeros_tgu--;
    asientos_tgu--;
    } else if("TGU08".equals(codigoCancelar)){
    silla_32="D2";
    silla32=true;
    cantidad_pasajeros_tgu--;
    asientos_tgu--;
    } else if("TGU09".equals(codigoCancelar)){
    silla_33="A3";
    silla33=true;
    cantidad_pasajeros_tgu--;
    asientos_tgu--;
    } else if("TGU10".equals(codigoCancelar)){
    silla_34="B3";
    silla34=true;
    cantidad_pasajeros_tgu--;
    asientos_tgu--;
    }

    System.out.println("Vuelo con código " + codigoCancelar + " ha sido cancelado exitosamente.");
    }else {
    System.out.println("La cancelación del vuelo ha sido cancelada.");
    }
    } else {
    System.out.println("No se pudo encontrar el vuelo con código " + codigoCancelar);
    }
    } else {
    System.out.println("No se pudo encontrar el vuelo con código " + codigoCancelar);
    }        
        break;
    case "HN019": 
    System.out.print("Ingrese su código de vuelo a cancelar (MAYUSCULAS): "); //Un codigo debe ser original y no modificable
    codigoCancelar = leer.next();

    // Buscar el vuelo a cancelar en la cadena 'cancelar'
    int indice3 = cancelar3.indexOf(codigoCancelar);
    if (indice3 != -1) {
    int next3 = cancelar3.indexOf("\n", indice3);
    if (next3 != -1) {
    String vueloCancelado3 = cancelar3.substring(indice3, next3);
    String[] infoVuelo3 = vueloCancelado3.split(" / ");

    numeroVuelo = infoVuelo3[1];
    origen_destino = infoVuelo3[2];
    asientoFacturado = infoVuelo3[3];
    int espacioIndex3 = asientoFacturado.indexOf(" * ");
    if (espacioIndex3 != -1) {
    asientoFacturado = asientoFacturado.substring(0, espacioIndex3);
    }

    // Imprimir la información del vuelo a cancelar
    System.out.println("----------------------------------------------");
    System.out.println("Número de Vuelo: " + numeroVuelo);
    System.out.println("Origen y Destino: " + origen_destino);
    System.out.println("Asiento del Pasajero: " + asientoFacturado);
    System.out.println("----------------------------------------------");

    // Preguntar al usuario si realmente desea cancelar el vuelo
    System.out.print("¿Desea cancelar este vuelo? (SI/NO): ");
    String respuestas = leer.next().toUpperCase();
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
    if ("SI".equals(respuestas)) {
    // Eliminar el vuelo cancelado de la cadena 'cancelar'
    cancelar3 = cancelar3.replace(vueloCancelado3 + "\n", "");

    int index2=listaPasajeros12.indexOf(codigo);
    int index7=listaPasajeros12.indexOf("&", index2);
    String Boleto = listaPasajeros12.substring(index2, index7);


    int index4 = Boleto.indexOf( "°");
    int index5 = Boleto.indexOf(".");
    int index6 = Boleto.indexOf("|") ;

    if (index4!= -1 && index5!= -1 && index6!= -1) {
    String asientoFacturadoCancelar= Boleto.substring(index4+1, index5);

    double totalCancelar=Double.parseDouble(Boleto.substring(index6+1, index7-1)); 

    /*System.out.print("Numero de vuelo:"+codigoCancelar+ "\n"+
    "Origen: "+ origen + "\n"+
    "Destino: " + destino + "\n" +
    "Asiento del Pasajero:" + asientoFacturado);*/

    /*System.out.println( "\nDesea cancelar este boleto?");
    String respuestas=leer.next();
    if (respuestas.equalsIgnoreCase ( "si")) {*/

    int index = listaPasajeros19.indexOf(codigoCancelar);
    if (index != -1) {
    int finalLinea= listaPasajeros19.indexOf("\n", index);
    if (finalLinea != -1) {
    String resultado=listaPasajeros19.substring (index, finalLinea);

    // Se remueve de la lista de listaPasajeros12
    listaPasajeros12=listaPasajeros19.replace(resultado + "\n", ""); 
    }
    }
    montoTotal_lce=montoTotal_lce-totalCancelar;        
    }                    

    //La actualización de los asientos
    //HN019
    if("LCE01".equals(codigoCancelar)){
    silla_35="A1";
    silla35=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE02".equals(codigoCancelar)){
    silla_36="B1";
    silla36=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE03".equals(codigoCancelar)){
    silla_37="C1";
    silla37=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE04".equals(codigoCancelar)){
    silla_38="D1";
    silla38=true;
    cantidad_pasajeros_lce--;  
    asientos_lce--;
    } else if("LCE05".equals(codigoCancelar)){
    silla_39="A2";
    silla39=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE06".equals(codigoCancelar)){
    silla_40="B2";
    silla40=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE07".equals(codigoCancelar)){
    silla_41="C2";
    silla41=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE08".equals(codigoCancelar)){
    silla_42="D2";
    silla42=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE09".equals(codigoCancelar)){
    silla_43="A3";
    silla43=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE10".equals(codigoCancelar)){
    silla_44="B3";
    silla44=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE11".equals(codigoCancelar)){
    silla_45="C3";
    silla45=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE12".equals(codigoCancelar)){
    silla_46="D3";
    silla46=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE13".equals(codigoCancelar)){
    silla_47="A4";
    silla47=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE14".equals(codigoCancelar)){
    silla_48="B4";
    silla48=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE15".equals(codigoCancelar)){
    silla_49="C4";
    silla49=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE16".equals(codigoCancelar)){
    silla_50="D4";
    silla50=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE17".equals(codigoCancelar)){
    silla_51="A5";
    silla51=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE18".equals(codigoCancelar)){
    silla_52="B5";
    silla52=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE19".equals(codigoCancelar)){
    silla_53="C5";
    silla53=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    } else if("LCE20".equals(codigoCancelar)){
    silla_54="D5";
    silla54=true;
    cantidad_pasajeros_lce--;
    asientos_lce--;
    }

    System.out.println("Vuelo con código " + codigoCancelar + " ha sido cancelado exitosamente.");
    }else {
    System.out.println("La cancelación del vuelo ha sido cancelada.");
    }
    } else {
    System.out.println("No se pudo encontrar el vuelo con código " + codigoCancelar);
    }
    } else {
    System.out.println("No se pudo encontrar el vuelo con código " + codigoCancelar);
    }        
        break;
    }
    break;
    }
    }
    System.out.println(" ");
    System.out.println("====================================");
    System.out.println("   REGRESANDO AL MENÚ PRINCICPAL   ");
    System.out.println("====================================");
    System.out.println(" ");        
    break;
    case 2:
    System.out.println("\n");                
    System.out.println("····································");
    System.out.println("           DESPACHAR VUELO          ");
    System.out.println("····································");
    System.out.println("_______________________________________________");
    System.out.println("‖ • HN012 - "+origen_destino1+"          "+"• ‖");
    System.out.println("‖ • HN013 - "+origen_destino2+"               "+"• ‖");
    System.out.println("‖ • HN016 - "+origen_destino3+"     "+"• ‖");
    System.out.println("‖ • HN019 - "+origen_destino4+"                   "+"• ‖");
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
    System.out.print("Ingrese vuelo: ");
    String despacharRuta=leer.next().toUpperCase();
    if("HN012".equalsIgnoreCase(despacharRuta)){
    if(asientos_sps>0){
    System.out.println("___________________________________________________");
    System.out.println("     DESPACHANDO VUELO "+origen_destino1              );
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
    System.out.println("Se compraron "+asientos_sps+" boletos en este vuelo.");
    if(8-asientos_sps>=0){
    System.out.println("El MONTO TOTAL fue de: $."+(montoRuta_sps/24.65));
    }
    if((montoRuta_sps/24.65)>costoRuta_sps){
    System.out.println("La GANANCIA fue de: $."+((montoRuta_sps/24.65)-costoRuta_sps));
    gananciaSPS=((montoRuta_sps/24.65)-costoRuta_sps)+gananciaSPS;
    }else{
    System.out.println("La PERDIDA fue de: $."+(costoRuta_sps-(montoRuta_sps/24.65)));
    perdidaSPS=(costoRuta_sps-(montoRuta_sps/24.65))+perdidaSPS;
    } 
    costoTotal_sps=costoRuta_sps+costoTotal_sps;
    silla_01="A1"; 
    silla_02="B1"; 
    silla_03="C1"; 
    silla_04="D1";
    silla_05="A2"; 
    silla_06="B2"; 
    silla_07="C2"; 
    silla_08="D2";
    silla01=true; 
    silla02=true; 
    silla03=true; 
    silla04=true;
    silla05=true; 
    silla06=true; 
    silla07=true; 
    silla08=true;                    

    asientos_sps=0;
    montoRuta_sps=0;
    }else if(asientos_sps==0){
    System.out.println("El MONTO TOTAL es de: $.0");
    System.out.println("El avión no puede despegar sin pasajeros.");
    System.out.println("");
    break;
    }
    }else if("HN013".equalsIgnoreCase(despacharRuta)){
    if(asientos_xpl>0){
    System.out.println("___________________________________________________");
    System.out.println("      DESPACHANDO VUELO "+origen_destino2);
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
    System.out.println("Se compraron "+asientos_xpl+" boletos en este vuelo.");
    if(16-asientos_xpl>=0){
    System.out.println("El MONTO TOTAL fue de: $."+(montoRuta_xpl/24.65));
    }
    if((montoRuta_xpl/24.65)>costoRuta_xpl){
    System.out.println("La GANANCIA fue de: $."+((montoRuta_xpl/24.65)-costoRuta_xpl));
    gananciaXPL=((montoRuta_xpl/24.65)-costoRuta_xpl)+gananciaXPL;
    }else{
    System.out.println("La PERDIDA fue de: $."+(costoRuta_xpl-(montoRuta_xpl/24.65)));
    perdidaXPL=(costoRuta_xpl-(montoRuta_xpl/24.65))+perdidaXPL;
    } 
    costoTotal_xpl=costoRuta_xpl+costoTotal_xpl;
    silla_09="A1"; 
    silla_10="B1"; 
    silla_11="C1"; 
    silla_12="D1";
    silla_13="A2"; 
    silla_14="B2"; 
    silla_15="C2"; 
    silla_16="D2";
    silla_17="A3"; 
    silla_18="B3"; 
    silla_19="C3"; 
    silla_20="D3";
    silla_21="A4"; 
    silla_22="B4"; 
    silla_23="C4"; 
    silla_24="D4";
    silla09=true; 
    silla10=true; 
    silla11=true; 
    silla12=true;
    silla13=true; 
    silla14=true; 
    silla15=true; 
    silla16=true;
    silla17=true; 
    silla18=true; 
    silla19=true; 
    silla20=true;
    silla21=true; 
    silla22=true; 
    silla23=true; 
    silla24=true;            

    asientos_xpl=0;
    montoRuta_xpl=0;
    }else if(asientos_xpl==0){
    System.out.println("El MONTO TOTAL es de: $.0");
    System.out.println("El avión no puede despegar sin pasajeros.");
    System.out.println("");
    break;
    }            
    }else if("HN016".equalsIgnoreCase(despacharRuta)){
    if(asientos_tgu>0){
    System.out.println("___________________________________________________");
    System.out.println("     DESPACHANDO VUELO "+origen_destino3              );
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
    System.out.println("Se compraron "+asientos_tgu+" boletos en este vuelo.");
    if(10-asientos_tgu>=0){
    System.out.println("El MONTO TOTAL fue de: $."+(montoRuta_tgu/24.65));
    }
    if((montoRuta_tgu/24.65)>costoRuta_tgu){
    System.out.println("La GANANCIA fue de: $."+((montoRuta_tgu/24.65)-costoRuta_tgu));
    gananciaTGU=((montoRuta_tgu/24.65)-costoRuta_tgu)+gananciaTGU;
    }else{
    System.out.println("La PERDIDA fue de: $."+(costoRuta_tgu-(montoRuta_tgu/24.65)));
    perdidaTGU=(costoRuta_tgu-(montoRuta_tgu/24.65))+perdidaTGU;
    } 
    costoTotal_tgu=costoRuta_tgu+costoTotal_tgu;
    silla_25="A1"; 
    silla_26="B1"; 
    silla_27="C1"; 
    silla_28="D1";
    silla_29="A2"; 
    silla_30="B2"; 
    silla_31="C2"; 
    silla_32="D2";
    silla_33="A3";
    silla_34="B3";    
    silla25=true; 
    silla26=true; 
    silla27=true; 
    silla28=true;
    silla29=true; 
    silla30=true; 
    silla31=true; 
    silla32=true; 
    silla33=true; 
    silla34=true;

    asientos_tgu=0;
    montoRuta_tgu=0;
    }else if(asientos_tgu==0){
    System.out.println("El MONTO TOTAL es de: $.0");
    System.out.println("El avión no puede despegar sin pasajeros.");
    System.out.println("");
    break;
    }               

    }else if("HN019".equalsIgnoreCase(despacharRuta)){
    if(asientos_lce>0){
    System.out.println("___________________________________________________");
    System.out.println("     DESPACHANDO VUELO "+origen_destino4              );
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
    System.out.println("Se compraron "+asientos_lce+" boletos en este vuelo.");
    if(20-asientos_lce>=0){
    System.out.println("El MONTO TOTAL fue de: $."+(montoRuta_lce/24.65));
    }
    if((montoRuta_lce/24.65)>costoRuta_lce){
    System.out.println("La GANANCIA fue de: $."+((montoRuta_lce/24.65)-costoRuta_lce));
    gananciaLCE=((montoRuta_lce/24.65)-costoRuta_lce)+gananciaLCE;
    }else{
    System.out.println("La PERDIDA fue de: $."+(costoRuta_lce-(montoRuta_lce/24.65)));
    perdidaLCE=(costoRuta_lce-(montoRuta_lce/24.65))+perdidaLCE;
    } 
    costoTotal_lce=costoRuta_lce+costoTotal_lce;
    silla_35="A1"; 
    silla_36="B1"; 
    silla_37="C1"; 
    silla_38="D1";
    silla_39="A2"; 
    silla_40="B2"; 
    silla_41="C2"; 
    silla_42="D2";
    silla_43="A3"; 
    silla_44="B3"; 
    silla_45="C3"; 
    silla_46="D3";
    silla_47="A4"; 
    silla_48="B4"; 
    silla_49="C4"; 
    silla_50="D4";
    silla_51="A5"; 
    silla_52="B5"; 
    silla_53="C5"; 
    silla_54="D5";    
    silla35=true; 
    silla36=true; 
    silla37=true; 
    silla38=true;
    silla39=true; 
    silla40=true; 
    silla41=true; 
    silla42=true;
    silla43=true; 
    silla44=true; 
    silla45=true; 
    silla46=true;
    silla47=true; 
    silla48=true; 
    silla49=true; 
    silla50=true;
    silla51=true; 
    silla52=true; 
    silla53=true; 
    silla54=true;                    

    asientos_lce=0;
    montoRuta_lce=0;
    }else if(asientos_lce==0){
    System.out.println("El MONTO TOTAL es de: $.0");
    System.out.println("El avión no puede despegar sin pasajeros.");
    System.out.println("");
    break;
    }        

    }else{
    System.out.println("EL NÚMERO DE VUELO INGRESADO NO EXISTE");
    }
    System.out.println("");
    break;

    case 3:
    int opcion2=0;
    while(opcion2!=4){                
    System.out.println("\n");          
    System.out.println("····································");
    System.out.println("               REPORTES             ");
    System.out.println("····································");
    System.out.println("¦      1) Estadisticas Generales   ¦");
    System.out.println("¦      2) Estadisticas por Ruta    ¦");
    System.out.println("¦      3) Listado de Pasajeros     ¦");
    System.out.println("¦   4) Regresar al Menú Principal  ¦");
    System.out.println("····································");
        do{
        error=false;
        try{
    System.out.print("Ingrese una opción (1/2/3/4): ");
    opcion2=leer.nextInt();  
    break;
        }catch(InputMismatchException e){
            System.out.println("Ingrese un número válido :)"); 
            error=true;
            leer.nextLine();
        }        
    }while(error);
    
    switch(opcion2){
    case 1: 
    System.out.println("»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»");
    System.out.println("          • ESTADISTICAS GENERALES •         ");
    System.out.println("«««««««««««««««««««««««««««««««««««««««««««««");
    System.out.println("_____________________________________________");
    System.out.println("| Rutas Disponibles: ");
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");

    System.out.println(" • HN012 - "+origen_destino1);
    System.out.println(" • HN013 - "+origen_destino2);
    System.out.println(" • HN016 - "+origen_destino3);
    System.out.println(" • HN019 - "+origen_destino4);

    System.out.println("_____________________________________________");
    System.out.println("| Cantidad de Boletos Históricos Vendidos: ");
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
    System.out.println("| HN012: "+cantidad_pasajeros_sps+
    "\n| HN013: "+cantidad_pasajeros_xpl+
    "\n| HN016: "+cantidad_pasajeros_tgu+
    "\n| HN019: "+cantidad_pasajeros_lce); 
        System.out.println("| Total: "+(cantidad_pasajeros_sps+cantidad_pasajeros_xpl+cantidad_pasajeros_tgu+cantidad_pasajeros_lce));
    System.out.println("_____________________________________________");
    System.out.println("| Monto Histórico Ingresado: ");
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
    System.out.println("| HN012: $."+(montoTotal_sps/24.65)+
    "\n| HN013: $."+(montoTotal_xpl/24.65)+
    "\n| HN016: $."+(montoTotal_tgu/24.65)+
    "\n| HN019: $."+(montoTotal_lce/24.65));
        System.out.println("| Total: $."+((montoTotal_sps/24.65)+(montoTotal_xpl/24.65)+(montoTotal_tgu/24.65)+(montoTotal_lce/24.65)));
    System.out.println("_____________________________________________");
    System.out.println("| Costo Histórico Ingresado: ");
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");
    System.out.println("| HN012: $."+costoTotal_sps+
    "\n| HN013: $."+costoTotal_xpl+
    "\n| HN016: $."+costoTotal_tgu+
    "\n| HN019: $."+costoTotal_lce); 
        System.out.println("| Total: $."+(costoTotal_sps+costoTotal_xpl+costoTotal_tgu+costoTotal_lce));
    System.out.println("_____________________________________________");
    System.out.println("| Ruta MÁS Rentable: ");
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");

    if(gananciaSPS>gananciaXPL && gananciaSPS>gananciaTGU && gananciaSPS>gananciaLCE){
        System.out.println("Ruta más Rentable: "+origen_destino1+" con $."+gananciaSPS);
    } else if(gananciaXPL>gananciaTGU && gananciaXPL>gananciaLCE){
        System.out.println("Ruta más Rentable: "+origen_destino2+" con $."+gananciaXPL);
    } else if(gananciaTGU>gananciaXPL){
        System.out.println("Ruta más Rentable: "+origen_destino3+" con $."+gananciaTGU);
    } else {
        System.out.println("Ruta más Rentable: "+origen_destino4+" con $."+gananciaLCE);
    }

    System.out.println("»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»");
    break;
    case 2:
    System.out.println("»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»");
    System.out.println("          • ESTADISTICA POR RUTA •         ");
    System.out.println("«««««««««««««««««««««««««««««««««««««««««««««"); 
    System.out.println("_______________________________________________");
    System.out.println("‖ • HN012 - "+origen_destino1+"          "+"• ‖");
    System.out.println("‖ • HN013 - "+origen_destino2+"               "+"• ‖");
    System.out.println("‖ • HN016 - "+origen_destino3+"     "+"• ‖");
    System.out.println("‖ • HN019 - "+origen_destino4+"                   "+"• ‖");
    System.out.println("¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯¯");        
    System.out.print("Ingrese el Vuelo que desea ver: ");
        String vueloStats=leer.next().toUpperCase();
        
    if("HN012".equalsIgnoreCase(vueloStats)){
        System.out.println("―――――――――――――――――――――――――――――");
        System.out.println(origen_destino1                                 );
        System.out.println("―――――――――――――――――――――――――――――");
        System.out.println("• Cantidad de Boletos Vendidos: "+cantidad_pasajeros_sps);
        System.out.println("• Monto Ingresado: $."+(montoTotal_sps/24.65));
        System.out.println("• Costo Incurrido: $."+costoTotal_sps);
        System.out.println("• Ganancia $."+gananciaSPS);
        System.out.println("• Perdida $."+perdidaSPS);
        System.out.println("―――――――――――――――――――――――――――――");
        break;
    } else if("HN013".equalsIgnoreCase(vueloStats)){
        System.out.println("―――――――――――――――――――――――――――――");
        System.out.println(origen_destino2                                 );
        System.out.println("―――――――――――――――――――――――――――――");
        System.out.println("• Cantidad de Boletos Vendidos: "+cantidad_pasajeros_xpl);
        System.out.println("• Monto Ingresado: $."+(montoTotal_xpl/24.65));
        System.out.println("• Costo Incurrido: $."+costoTotal_xpl);
        System.out.println("• Ganancia $."+gananciaXPL);
        System.out.println("• Perdida $."+perdidaXPL);
        System.out.println("―――――――――――――――――――――――――――――");
        break;
    } else if("HN016".equalsIgnoreCase(vueloStats)){
        System.out.println("―――――――――――――――――――――――――――――");
        System.out.println(origen_destino3                                 );
        System.out.println("―――――――――――――――――――――――――――――");
        System.out.println("• Cantidad de Boletos Vendidos: "+cantidad_pasajeros_tgu);
        System.out.println("• Monto Ingresado: $."+(montoTotal_tgu/24.65));
        System.out.println("• Costo Incurrido: $."+costoTotal_tgu);
        System.out.println("• Ganancia $."+gananciaTGU);
        System.out.println("• Perdida $."+perdidaTGU);
        System.out.println("―――――――――――――――――――――――――――――");
        break;
    } else if("HN019".equalsIgnoreCase(vueloStats)){
        System.out.println("―――――――――――――――――――――――――――――");
        System.out.println(origen_destino4                                 );
        System.out.println("―――――――――――――――――――――――――――――");
        System.out.println("• Cantidad de Boletos Vendidos: "+cantidad_pasajeros_lce);
        System.out.println("• Monto Ingresado: $."+(montoTotal_lce/24.65));
        System.out.println("• Costo Incurrido: $."+costoTotal_lce);
        System.out.println("• Ganancia $."+gananciaLCE);
        System.out.println("• Perdida $."+perdidaLCE);
        System.out.println("―――――――――――――――――――――――――――――");
        break;
    } else{
        System.out.println("»NÚMERO DE VUELO INCORRECTO«");
    } 
    break;
    case 3: 
    System.out.println("»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»»");
    System.out.println("           • LISTADO DE PASAJEROS •         ");
    System.out.println("«««««««««««««««««««««««««««««««««««««««««««««"); 
    System.out.println("\n");
    System.out.println("=============================================");
    System.out.println("          SAN PERDO SULA »»» ROATÁN          ");
    System.out.println("=============================================");
    System.out.println("N. ASIENTO - N. PASAJERO - N. IDENTIDAD - EDAD - ASIENTO");
    int index=0;
    while (index < cancelar.length()) {
    int nextIndex = cancelar.indexOf("\n", index);
    if (nextIndex == -1) {
    nextIndex = cancelar.length();
    }
    String linea = cancelar.substring(index, nextIndex);

    int espacioIndex = linea.indexOf(" * ");
    if (espacioIndex != -1) {
    String datosSinCodigo = linea.substring(espacioIndex + 3);
    System.out.println(datosSinCodigo);
    }
    index = nextIndex + 1;
    }

    System.out.println("Total Pasajeros: "+cantidad_pasajeros_sps);
    System.out.println("\n");
    System.out.println("=============================================");
    System.out.println("             COMAYAGUA »»» ROATÁN           ");
    System.out.println("=============================================");
    System.out.println("N. ASIENTO - N. PASAJERO - N. IDENTIDAD - EDAD - ASIENTO");
    int index1=0;
    while (index1 < cancelar1.length()) {
    int nextIndex1 = cancelar1.indexOf("\n", index1);
    if (nextIndex1 == -1) {
    nextIndex1 = cancelar1.length();
    }
    String linea1 = cancelar1.substring(index1, nextIndex1);

    int espacioIndex1 = linea1.indexOf(" * ");
    if (espacioIndex1 != -1) {
    String datosSinCodigo1 = linea1.substring(espacioIndex1 + 3);
    System.out.println(datosSinCodigo1);
    }
    index1 = nextIndex1 + 1;
    }

    System.out.println("Total Pasajeros: "+cantidad_pasajeros_xpl);        
    System.out.println("\n");
    System.out.println("=============================================");
    System.out.println("       TEGUCIGALPA »»» SAN PEDRO SULA          ");
    System.out.println("=============================================");
    System.out.println("N. ASIENTO - N. PASAJERO - N. IDENTIDAD - EDAD - ASIENTO");
    int index2=0;
    while (index2 < cancelar2.length()) {
    int nextIndex2 = cancelar2.indexOf("\n", index2);
    if (nextIndex2 == -1) {
    nextIndex2 = cancelar2.length();
    }
    String linea1 = cancelar2.substring(index2, nextIndex2);

    int espacioIndex2 = linea1.indexOf(" * ");
    if (espacioIndex2 != -1) {
    String datosSinCodigo2 = linea1.substring(espacioIndex2 + 3);
    System.out.println(datosSinCodigo2);
    }
    index2 = nextIndex2 + 1;
    } 
    System.out.println("Total Pasajeros: "+cantidad_pasajeros_tgu);            
    System.out.println("\n");
    System.out.println("=============================================");
    System.out.println("               CEIBA »»» ROATÁN              ");
    System.out.println("============================================="); 
    System.out.println("N. ASIENTO - N. PASAJERO - N. IDENTIDAD - EDAD - ASIENTO");
    int index3=0;
    while (index3 < cancelar3.length()) {
    int nextIndex3 = cancelar3.indexOf("\n", index3);
    if (nextIndex3 == -1) {
    nextIndex3 = cancelar3.length();
    }
    String linea = cancelar3.substring(index3, nextIndex3);

    int espacioIndex3 = linea.indexOf(" * ");
    if (espacioIndex3 != -1) {
    String datosSinCodigo3 = linea.substring(espacioIndex3 + 3);
    System.out.println(datosSinCodigo3);
    }
    index = nextIndex3 + 1;
    }

    System.out.println("Total Pasajeros: "+cantidad_pasajeros_lce);    
    break;
    case 4: break;
    default:
    System.out.println("» NÚMERO INVÁLIDO «");
    break;        


    }
    }
    System.out.println(" ");
    System.out.println("====================================");
    System.out.println("   REGRESANDO AL MENÚ PRINCICPAL   ");
    System.out.println("====================================");
    System.out.println(" ");        
    break;        

    }          
    }
    System.out.println("\n");
    System.out.println("····································");
    System.out.println("            CERRAR PROGRAMA         ");
    System.out.println("····································");
    System.out.println("\n»¡EL PROGRAMA SE HA CERRADO CON ÉXITO!«");

    }

    }