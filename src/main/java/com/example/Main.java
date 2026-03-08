package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("-------- TEMA: VARIABLES Y CONSTANTES ---------");
        System.out.println("-- 1.Declaración y Asignación --");
        VariablesYConstantes.demostrarDeclaracionAsignacion();
        System.out.println("-- 2.Convenciones de Nombres --");
        VariablesYConstantes.demostrarConvencionesNombres();
        System.out.println("-- 3.Constantes --");
        VariablesYConstantes.demostrarConstantes();

        System.out.println("-------- TEMA: TIPO DE DATOS PRIMITIVOS---------");
        System.out.println("-- 1.Enteros --");
        TiposDeDatosPrimitivos.demostrarEnteros();
        System.out.println("-- 2.Flotantes --");
        TiposDeDatosPrimitivos.demostrarFlotantes();
        System.out.println("-- 3.Caracteres --");
        TiposDeDatosPrimitivos.demostrarCaracteres();
        System.out.println("-- 4.Booleanos --");
        TiposDeDatosPrimitivos.demostrarBooleanos();
        System.out.println("-- 5.Valores por Defecto --");
        TiposDeDatosPrimitivos.demostrarValoresPorDefecto();

        System.out.println("-------- TEMA: CONVERSION DE TIPOS ---------");
        System.out.println("-- 1.Casting Implícito --");
        ConversionDeTipos.demostrarCastingImplicito();
        System.out.println("-- 2.Casting Explícito --");
        ConversionDeTipos.demostrarCastingExplicito();
        System.out.println("-- 3.Pérdida de Precisión --");
        ConversionDeTipos.demostrarProblemasDePrecision();

        System.out.println("-------- TEMA: OPERADORES ---------");
        System.out.println("-- 1.Aritméticos --");
        Operadores.demostrarAritmeticos();
        System.out.println("-- 2.Incremento y Decremento --");
        Operadores.demostrarIncrementoDecremento();
        System.out.println("-- 3.Relacionales --");
        Operadores.demostrarRelacionales();
        System.out.println("-- 4.Lógicos --");
        Operadores.demostrarLogicos();
        System.out.println("-- 5.Asignación Compuesta --");
        Operadores.demostrarAsignacionCompuesta();
        System.out.println("-- 6.Operador Ternario --");
        Operadores.demostrarOperadorTernario();

        System.out.println("-------- TEMA: ENTRADA DE DATOS ---------");
        // EntradaDeDatos.leerVariosTipos();
        EntradaDeDatos.manejarSaltoDeLineaPendiente();

        System.out.println("-------- TEMA: ESTRUCTURAS CONDICIONALES ---------");
        EstructurasCondicionales.ejemploIf();
        EstructurasCondicionales.ejemploIfElse();
        EstructurasCondicionales.ejemploIfElseIfElse();
        EstructurasCondicionales.ejemploSwitch();
        EstructurasCondicionales.ejemploSwitchExpression();

        System.out.println("-------- TEMA: ESTRUCTURAS DE REPETICIÓN ---------");
        EstructurasDeRepeticion.ejemplowhile();
        EstructurasDeRepeticion.ejemploDowhile();
        EstructurasDeRepeticion.ejemploForClasico();
        EstructurasDeRepeticion.ejemploForAnidado();
        EstructurasDeRepeticion.ejemploBreakContinue();
        EstructurasDeRepeticion.ejemploEtiquetas();

        System.out.println("-------- TEMA: METODOS ESTATICOS ---------");
        MetodosEstaticosSimples.ejemploDeclaracionLlamada();
        MetodosEstaticosSimples.ejemploPasoParametros();
        MetodosEstaticosSimples.ejemploRetornoValores();
        MetodosEstaticosSimples.ejemploSobrecarga();

        System.out.println("-------- TEMA: ARRAYS UNIDIMENSIONALES ---------");
        ArreglosUnidimensionales.declararCrearInicializar();
        ArreglosUnidimensionales.mostrarLongitud();
        ArreglosUnidimensionales.recorrerConForClasico();
        ArreglosUnidimensionales.recorrerConForEach();
        ArreglosUnidimensionales.arrayComoParametroYRetorno();

        System.out.println("-------- TEMA: ARRAYS BIDIMENSIONALES ---------");
        ArreglosBidimensionales.declararCrearMatrices();
        ArreglosBidimensionales.recorrerMatriz();
        ArreglosBidimensionales.ejemploUsosTipicos();

        System.out.println("-------- TEMA: MANIPULACION DE CADENAS ---------");
        ManipulacionCadenas.demostrarConcatenacion();
        ManipulacionCadenas.demostrarMetodosUtiles();
        ManipulacionCadenas.demostrarInmutabilidad();
        ManipulacionCadenas.usarStringBuilder();

        System.out.println("-------- TEMA: MANEJO BASICO DE EXCEPCIONES ---------");
        ManejoBasicoExcepciones.ejemploTryCatchDivision();
        ManejoBasicoExcepciones.ejemploTryCatchInput();
        ManejoBasicoExcepciones.ejemploBloqueFinally();
        ManejoBasicoExcepciones.evitarCierrePrograma();
    }
}