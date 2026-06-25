package com.example.sena;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ModuleStructure {

    // ========= Keys de módulos =========
    public static final String INTRO = "INTRO";
    public static final String BASICO = "BASICO";
    public static final String INTERMEDIO = "INTERMEDIO";
    public static final String AVANZADO = "AVANZADO";

    // ========= Section IDs INTRO =========
    public static final String INTRO_ABECEDARIO = "INTRO_ABECEDARIO";
    public static final String INTRO_COLORES = "INTRO_COLORES";
    public static final String INTRO_NUMEROS = "INTRO_NUMEROS";
    public static final String INTRO_ALIMENTOS = "INTRO_ALIMENTOS";
    public static final String INTRO_ANIMALES = "INTRO_ANIMALES";
    public static final String INTRO_CUERPO = "INTRO_CUERPO";
    public static final String INTRO_VESTIMENTA = "INTRO_VESTIMENTA";

    // ========= Section IDs BÁSICO =========
    public static final String BAS_FAMILIA = "BAS_FAMILIA";
    public static final String BAS_PRONOMBRES = "BAS_PRONOMBRES";
    public static final String BAS_TIEMPO = "BAS_TIEMPO";
    public static final String BAS_SALUDOS = "BAS_SALUDOS";
    public static final String BAS_PALABRAS = "BAS_PALABRAS";
    public static final String BAS_VERBOS = "BAS_VERBOS";
    public static final String BAS_EMOCIONES = "BAS_EMOCIONES";

    // Compatibilidad con IDs viejos
    public static final String BAS_FRASES = "BAS_FRASES";
    public static final String BAS_LUGARES = "BAS_LUGARES";

    // ========= Section IDs INTERMEDIO =========
    public static final String INT_OFICIOS = "INT_OFICIOS";
    public static final String INT_ADJETIVOS = "INT_ADJETIVOS";
    public static final String INT_PREGUNTAS = "INT_PREGUNTAS";
    public static final String INT_NEG_AFIR = "INT_NEG_AFIR";
    public static final String INT_FRASES = "INT_FRASES";
    public static final String INT_TRANS_DIR = "INT_TRANS_DIR";
    public static final String INT_LUGARES = "INT_LUGARES";

    // Compatibilidad con IDs viejos
    public static final String INT_TIEMPO = "INT_TIEMPO";
    public static final String INT_EMOCIONES = "INT_EMOCIONES";
    public static final String INT_DIRECCIONES = "INT_DIRECCIONES";

    // ========= Section IDs AVANZADO =========
    public static final String AV_PREPOS = "AV_PREPOS";
    public static final String AV_CON_TEMP = "AV_CON_TEMP";
    public static final String AV_ADVERBIOS = "AV_ADVERBIOS";
    public static final String AV_COMP_CON = "AV_COMP_CON";
    public static final String AV_AMBIENTE = "AV_AMBIENTE";
    public static final String AV_NOTICIAS = "AV_NOTICIAS";

    // Compatibilidad con IDs viejos
    public static final String AVA_CONECTORES = "AVA_CONECTORES";
    public static final String AVA_OPINIONES = "AVA_OPINIONES";
    public static final String AVA_TRABAJO = "AVA_TRABAJO";
    public static final String AVA_SITUACIONES = "AVA_SITUACIONES";

    public static List<String> getSectionTitles(String moduleKey) {
        switch (safe(moduleKey)) {
            case INTRO:
                return Arrays.asList(
                        "Abecedario",
                        "Colores",
                        "Números",
                        "Alimentos",
                        "Animales",
                        "Cuerpo",
                        "Vestimenta"
                );

            case BASICO:
                return Arrays.asList(
                        "Familia",
                        "Pronombres",
                        "Semana / Mes / Año",
                        "Saludos",
                        "Palabras básicas",
                        "Verbos",
                        "Emociones y sentimientos"
                );

            case INTERMEDIO:
                return Arrays.asList(
                        "Oficios y profesiones",
                        "Adjetivos",
                        "Preguntas",
                        "Negaciones y afirmaciones",
                        "Frases cotidianas",
                        "Transporte y direcciones",
                        "Lugares"
                );

            case AVANZADO:
                return Arrays.asList(
                        "Preposiciones",
                        "Conectores temporales",
                        "Adverbios",
                        "Comparaciones y conectores",
                        "Medio ambiente",
                        "Noticias y eventos"
                );

            default:
                return new ArrayList<>();
        }
    }

    public static List<String> getSectionIds(String moduleKey) {
        switch (safe(moduleKey)) {
            case INTRO:
                return Arrays.asList(
                        INTRO_ABECEDARIO,
                        INTRO_COLORES,
                        INTRO_NUMEROS,
                        INTRO_ALIMENTOS,
                        INTRO_ANIMALES,
                        INTRO_CUERPO,
                        INTRO_VESTIMENTA
                );

            case BASICO:
                return Arrays.asList(
                        BAS_FAMILIA,
                        BAS_PRONOMBRES,
                        BAS_TIEMPO,
                        BAS_SALUDOS,
                        BAS_PALABRAS,
                        BAS_VERBOS,
                        BAS_EMOCIONES
                );

            case INTERMEDIO:
                return Arrays.asList(
                        INT_OFICIOS,
                        INT_ADJETIVOS,
                        INT_PREGUNTAS,
                        INT_NEG_AFIR,
                        INT_FRASES,
                        INT_TRANS_DIR,
                        INT_LUGARES
                );

            case AVANZADO:
                return Arrays.asList(
                        AV_PREPOS,
                        AV_CON_TEMP,
                        AV_ADVERBIOS,
                        AV_COMP_CON,
                        AV_AMBIENTE,
                        AV_NOTICIAS
                );

            default:
                return new ArrayList<>();
        }
    }

    public static List<ContenidoItem> getItems(String sectionId) {
        sectionId = safe(sectionId);

        switch (sectionId) {

            // ===================== INTRODUCCIÓN =====================

            case INTRO_ABECEDARIO: {
                List<ContenidoItem> list = new ArrayList<>();

                for (char c = 'A'; c <= 'Z'; c++) {
                    list.add(new ContenidoItem(
                            "ABC_" + c,
                            "Letra " + c,
                            "Seña en LSM para la letra " + c + ". Observa la posición de la mano y practica con calma.",
                            String.valueOf(Character.toLowerCase(c))
                    ));
                }

                return list;
            }

            case INTRO_COLORES:
                return Arrays.asList(
                        new ContenidoItem("COL_ROJO", "Rojo", "Seña en LSM para el color rojo.", "lsm_rojo"),
                        new ContenidoItem("COL_AZUL", "Azul", "Seña en LSM para el color azul.", "lsm_azul"),
                        new ContenidoItem("COL_VERDE", "Verde", "Seña en LSM para el color verde.", "lsm_verde"),
                        new ContenidoItem("COL_AMARILLO", "Amarillo", "Seña en LSM para el color amarillo.", "lsm_amarillo"),
                        new ContenidoItem("COL_NEGRO", "Negro", "Seña en LSM para el color negro.", "lsm_negro")
                );

            case INTRO_NUMEROS: {
                List<ContenidoItem> list = new ArrayList<>();

                for (int n = 1; n <= 10; n++) {
                    list.add(new ContenidoItem(
                            "NUM_" + n,
                            "Número " + n,
                            "Seña en LSM para el número " + n + ".",
                            "lsm_numero_" + n
                    ));
                }

                return list;
            }

            case INTRO_ALIMENTOS:
                return Arrays.asList(
                        new ContenidoItem("ALI_DESAYUNO", "Desayuno", "Seña relacionada con desayuno.", "lsm_desayuno"),
                        new ContenidoItem("ALI_COMIDA", "Comida", "Seña relacionada con comida.", "lsm_comida"),
                        new ContenidoItem("ALI_CENA", "Cena", "Seña relacionada con cena.", "lsm_cena"),
                        new ContenidoItem("ALI_MANZANA", "Manzana", "Seña en LSM para manzana.", "lsm_manzana"),
                        new ContenidoItem("ALI_PAN", "Pan", "Seña en LSM para pan.", "lsm_pan"),
                        new ContenidoItem("ALI_LECHE", "Leche", "Seña en LSM para leche.", "lsm_leche"),
                        new ContenidoItem("ALI_HUEVO", "Huevo", "Seña en LSM para huevo.", "lsm_huevo"),
                        new ContenidoItem("ALI_ARROZ", "Arroz", "Seña en LSM para arroz.", "lsm_arroz"),
                        new ContenidoItem("ALI_PESCADO", "Pescado", "Seña en LSM para pescado.", "lsm_pescado"),
                        new ContenidoItem("ALI_ENSALADA", "Ensalada", "Seña en LSM para ensalada.", "lsm_ensalada")
                );

            case INTRO_ANIMALES:
                return Arrays.asList(
                        new ContenidoItem("ANI_PERRO", "Perro", "Seña en LSM para perro.", "lsm_perro"),
                        new ContenidoItem("ANI_GATO", "Gato", "Seña en LSM para gato.", "lsm_gato"),
                        new ContenidoItem("ANI_VACA", "Vaca", "Seña en LSM para vaca.", "lsm_vaca"),
                        new ContenidoItem("ANI_CABALLO", "Caballo", "Seña en LSM para caballo.", "lsm_caballo"),
                        new ContenidoItem("ANI_POLLO", "Pollo", "Seña en LSM para pollo.", "lsm_pollo"),
                        new ContenidoItem("ANI_PATO", "Pato", "Seña en LSM para pato.", "lsm_pato"),
                        new ContenidoItem("ANI_CERDO", "Cerdo", "Seña en LSM para cerdo.", "lsm_cerdo"),
                        new ContenidoItem("ANI_OVEJA", "Oveja", "Seña en LSM para oveja.", "lsm_oveja"),
                        new ContenidoItem("ANI_LEON", "León", "Seña en LSM para león.", "lsm_leon"),
                        new ContenidoItem("ANI_ELEFANTE", "Elefante", "Seña en LSM para elefante.", "lsm_elefante")
                );

            case INTRO_CUERPO:
                return Arrays.asList(
                        new ContenidoItem("CUE_CABEZA", "Cabeza", "Seña en LSM para cabeza.", "lsm_cabeza"),
                        new ContenidoItem("CUE_OJO", "Ojo", "Seña en LSM para ojo.", "lsm_ojo"),
                        new ContenidoItem("CUE_BOCA", "Boca", "Seña en LSM para boca.", "lsm_boca"),
                        new ContenidoItem("CUE_NARIZ", "Nariz", "Seña en LSM para nariz.", "lsm_nariz"),
                        new ContenidoItem("CUE_OIDO", "Oído", "Seña en LSM para oído.", "lsm_oido"),
                        new ContenidoItem("CUE_MANO", "Mano", "Seña en LSM para mano.", "lsm_mano"),
                        new ContenidoItem("CUE_PIE", "Pie", "Seña en LSM para pie.", "lsm_pie"),
                        new ContenidoItem("CUE_BRAZO", "Brazo", "Seña en LSM para brazo.", "lsm_brazo"),
                        new ContenidoItem("CUE_PIERNA", "Pierna", "Seña en LSM para pierna.", "lsm_pierna"),
                        new ContenidoItem("CUE_ESPALDA", "Espalda", "Seña en LSM para espalda.", "lsm_espalda")
                );

            case INTRO_VESTIMENTA:
                return Arrays.asList(
                        new ContenidoItem("VES_CAMISA", "Camisa", "Seña en LSM para camisa.", "lsm_camisa"),
                        new ContenidoItem("VES_PANTALON", "Pantalón", "Seña en LSM para pantalón.", "lsm_pantalon"),
                        new ContenidoItem("VES_ZAPATOS", "Zapatos", "Seña en LSM para zapatos.", "lsm_zapatos"),
                        new ContenidoItem("VES_PLAYERA", "Playera", "Seña en LSM para playera.", "lsm_playera"),
                        new ContenidoItem("VES_SUETER", "Suéter", "Seña en LSM para suéter.", "lsm_sueter")
                );

            // ===================== BÁSICO =====================

            case BAS_FAMILIA:
                return Arrays.asList(
                        new ContenidoItem("FAM_MAMA", "Mamá", "Seña en LSM para mamá.", "lsm_mama"),
                        new ContenidoItem("FAM_PAPA", "Papá", "Seña en LSM para papá.", "lsm_papa"),
                        new ContenidoItem("FAM_HERMANO", "Hermano/a", "Seña en LSM para hermano o hermana.", "lsm_hermano"),
                        new ContenidoItem("FAM_ABUELO", "Abuelo/a", "Seña en LSM para abuelo o abuela.", "lsm_abuelo"),
                        new ContenidoItem("FAM_FAMILIA", "Familia", "Seña en LSM para familia.", "lsm_familia")
                );

            case BAS_PRONOMBRES:
                return Arrays.asList(
                        new ContenidoItem("PRO_YO", "Yo", "Seña en LSM para yo.", "lsm_yo"),
                        new ContenidoItem("PRO_TU", "Tú", "Seña en LSM para tú.", "lsm_tu"),
                        new ContenidoItem("PRO_ELLA_EL", "Él / Ella", "Seña en LSM para él o ella.", "lsm_el_ella"),
                        new ContenidoItem("PRO_NOSOTROS", "Nosotros", "Seña en LSM para nosotros.", "lsm_nosotros"),
                        new ContenidoItem("PRO_USTEDES", "Ustedes", "Seña en LSM para ustedes.", "lsm_ustedes")
                );

            case BAS_TIEMPO:
                return Arrays.asList(
                        new ContenidoItem("T_LUNES", "Lunes", "Seña en LSM para lunes.", "lsm_lunes"),
                        new ContenidoItem("T_SEMANA", "Semana", "Seña en LSM para semana.", "lsm_semana"),
                        new ContenidoItem("T_MES", "Mes", "Seña en LSM para mes.", "lsm_mes"),
                        new ContenidoItem("T_ANIO", "Año", "Seña en LSM para año.", "lsm_anio"),
                        new ContenidoItem("T_HOY", "Hoy", "Seña en LSM para hoy.", "lsm_hoy")
                );

            case BAS_SALUDOS:
                return Arrays.asList(
                        new ContenidoItem("SAL_HOLA", "Hola", "Seña en LSM para hola.", "lsm_hola"),
                        new ContenidoItem("SAL_ADIOS", "Adiós", "Seña en LSM para adiós.", "lsm_adios"),
                        new ContenidoItem("SAL_GRACIAS", "Gracias", "Seña en LSM para gracias.", "lsm_gracias"),
                        new ContenidoItem("SAL_PORFAVOR", "Por favor", "Seña en LSM para por favor.", "lsm_por_favor"),
                        new ContenidoItem("SAL_PERDON", "Perdón", "Seña en LSM para perdón.", "lsm_perdon")
                );

            case BAS_PALABRAS:
                return Arrays.asList(
                        new ContenidoItem("PAL_SI", "Sí", "Seña en LSM para sí.", "lsm_si"),
                        new ContenidoItem("PAL_NO", "No", "Seña en LSM para no.", "lsm_no"),
                        new ContenidoItem("PAL_BIEN", "Bien", "Seña en LSM para bien.", "lsm_bien"),
                        new ContenidoItem("PAL_MAL", "Mal", "Seña en LSM para mal.", "lsm_mal"),
                        new ContenidoItem("PAL_AYUDA", "Ayuda", "Seña en LSM para ayuda.", "lsm_ayuda")
                );

            case BAS_VERBOS:
                return Arrays.asList(
                        new ContenidoItem("VER_COMER", "Comer", "Seña en LSM para comer.", "lsm_comer"),
                        new ContenidoItem("VER_BEBER", "Beber", "Seña en LSM para beber.", "lsm_beber"),
                        new ContenidoItem("VER_IR", "Ir", "Seña en LSM para ir.", "lsm_ir"),
                        new ContenidoItem("VER_VER", "Ver", "Seña en LSM para ver.", "lsm_ver"),
                        new ContenidoItem("VER_APRENDER", "Aprender", "Seña en LSM para aprender.", "lsm_aprender")
                );

            case BAS_EMOCIONES:
                return Arrays.asList(
                        new ContenidoItem("EMO_FELIZ", "Feliz", "Seña en LSM para feliz.", "lsm_feliz"),
                        new ContenidoItem("EMO_TRISTE", "Triste", "Seña en LSM para triste.", "lsm_triste"),
                        new ContenidoItem("EMO_ENOJADO", "Enojado", "Seña en LSM para enojado.", "lsm_enojado"),
                        new ContenidoItem("EMO_CANSADO", "Cansado", "Seña en LSM para cansado.", "lsm_cansado"),
                        new ContenidoItem("EMO_NERVIOSO", "Nervioso", "Seña en LSM para nervioso.", "lsm_nervioso")
                );

            // Compatibilidad vieja
            case BAS_FRASES:
                return getItems(BAS_PALABRAS);

            case BAS_LUGARES:
                return Arrays.asList(
                        new ContenidoItem("LUG_CASA", "Casa", "Seña en LSM para casa.", "lsm_casa"),
                        new ContenidoItem("LUG_ESCUELA", "Escuela", "Seña en LSM para escuela.", "lsm_escuela"),
                        new ContenidoItem("LUG_TRABAJO", "Trabajo", "Seña en LSM para trabajo.", "lsm_trabajo"),
                        new ContenidoItem("LUG_PARQUE", "Parque", "Seña en LSM para parque.", "lsm_parque"),
                        new ContenidoItem("LUG_HOSPITAL", "Hospital", "Seña en LSM para hospital.", "lsm_hospital")
                );
            // ===================== INTERMEDIO =====================

            case INT_OFICIOS:
                return Arrays.asList(
                        new ContenidoItem("OFI_MAESTRO", "Maestro/a", "Seña en LSM para maestro o maestra.", "lsm_maestro"),
                        new ContenidoItem("OFI_DOCTOR", "Doctor/a", "Seña en LSM para doctor o doctora.", "lsm_doctor"),
                        new ContenidoItem("OFI_POLICIA", "Policía", "Seña en LSM para policía.", "lsm_policia"),
                        new ContenidoItem("OFI_COCINERO", "Cocinero/a", "Seña en LSM para cocinero o cocinera.", "lsm_cocinero"),
                        new ContenidoItem("OFI_ESTUDIANTE", "Estudiante", "Seña en LSM para estudiante.", "lsm_estudiante")
                );

            case INT_ADJETIVOS:
                return Arrays.asList(
                        new ContenidoItem("ADJ_GRANDE", "Grande", "Seña en LSM para grande.", "lsm_grande"),
                        new ContenidoItem("ADJ_PEQUENO", "Pequeño", "Seña en LSM para pequeño.", "lsm_pequeno"),
                        new ContenidoItem("ADJ_BONITO", "Bonito", "Seña en LSM para bonito.", "lsm_bonito"),
                        new ContenidoItem("ADJ_RAPIDO", "Rápido", "Seña en LSM para rápido.", "lsm_rapido"),
                        new ContenidoItem("ADJ_LENTO", "Lento", "Seña en LSM para lento.", "lsm_lento")
                );

            case INT_PREGUNTAS:
                return Arrays.asList(
                        new ContenidoItem("P_QUE", "¿Qué?", "Seña en LSM para qué.", "lsm_que"),
                        new ContenidoItem("P_QUIEN", "¿Quién?", "Seña en LSM para quién.", "lsm_quien"),
                        new ContenidoItem("P_DONDE", "¿Dónde?", "Seña en LSM para dónde.", "lsm_donde"),
                        new ContenidoItem("P_CUANDO", "¿Cuándo?", "Seña en LSM para cuándo.", "lsm_cuando"),
                        new ContenidoItem("P_PORQUE", "¿Por qué?", "Seña en LSM para por qué.", "lsm_porque")
                );

            case INT_NEG_AFIR:
                return Arrays.asList(
                        new ContenidoItem("NA_SI", "Sí", "Seña de afirmación para sí.", "lsm_si"),
                        new ContenidoItem("NA_NO", "No", "Seña de negación para no.", "lsm_no"),
                        new ContenidoItem("NA_TALVEZ", "Tal vez", "Seña en LSM para tal vez.", "lsm_tal_vez"),
                        new ContenidoItem("NA_CIERTO", "Cierto", "Seña en LSM para cierto.", "lsm_cierto"),
                        new ContenidoItem("NA_FALSO", "Falso", "Seña en LSM para falso.", "lsm_falso")
                );

            case INT_FRASES:
                return Arrays.asList(
                        new ContenidoItem("FRA_COMO_ESTAS", "¿Cómo estás?", "Frase cotidiana en LSM.", "lsm_como_estas"),
                        new ContenidoItem("FRA_ESTOY_BIEN", "Estoy bien", "Frase cotidiana en LSM.", "lsm_estoy_bien"),
                        new ContenidoItem("FRA_NO_ENTIENDO", "No entiendo", "Frase cotidiana en LSM.", "lsm_no_entiendo"),
                        new ContenidoItem("FRA_NOS_VEMOS", "Nos vemos", "Frase cotidiana en LSM.", "lsm_nos_vemos"),
                        new ContenidoItem("FRA_NECESITO_AYUDA", "Necesito ayuda", "Frase cotidiana en LSM.", "lsm_necesito_ayuda")
                );

            case INT_TRANS_DIR:
                return Arrays.asList(
                        new ContenidoItem("TD_CAMION", "Camión", "Seña en LSM para camión.", "lsm_camion"),
                        new ContenidoItem("TD_TAXI", "Taxi", "Seña en LSM para taxi.", "lsm_taxi"),
                        new ContenidoItem("TD_DERECHA", "Derecha", "Seña en LSM para derecha.", "lsm_derecha"),
                        new ContenidoItem("TD_IZQUIERDA", "Izquierda", "Seña en LSM para izquierda.", "lsm_izquierda"),
                        new ContenidoItem("TD_RECTO", "Recto", "Seña en LSM para recto.", "lsm_recto")
                );

            case INT_LUGARES:
                return Arrays.asList(
                        new ContenidoItem("LUG_CASA_INT", "Casa", "Seña en LSM para casa.", "lsm_casa"),
                        new ContenidoItem("LUG_ESCUELA_INT", "Escuela", "Seña en LSM para escuela.", "lsm_escuela"),
                        new ContenidoItem("LUG_HOSPITAL_INT", "Hospital", "Seña en LSM para hospital.", "lsm_hospital"),
                        new ContenidoItem("LUG_TIENDA_INT", "Tienda", "Seña en LSM para tienda.", "lsm_tienda"),
                        new ContenidoItem("LUG_PARQUE_INT", "Parque", "Seña en LSM para parque.", "lsm_parque")
                );

            // Compatibilidad vieja
            case INT_TIEMPO:
                return getItems(BAS_TIEMPO);

            case INT_EMOCIONES:
                return getItems(BAS_EMOCIONES);

            case INT_DIRECCIONES:
                return getItems(INT_TRANS_DIR);

            // ===================== AVANZADO =====================

            case AV_PREPOS:
                return Arrays.asList(
                        new ContenidoItem("PRE_EN", "En", "Preposición en LSM: en.", "lsm_en"),
                        new ContenidoItem("PRE_SOBRE", "Sobre", "Preposición en LSM: sobre.", "lsm_sobre"),
                        new ContenidoItem("PRE_DEBAJO", "Debajo", "Preposición en LSM: debajo.", "lsm_debajo"),
                        new ContenidoItem("PRE_ENTRE", "Entre", "Preposición en LSM: entre.", "lsm_entre"),
                        new ContenidoItem("PRE_CON", "Con", "Preposición en LSM: con.", "lsm_con")
                );

            case AV_CON_TEMP:
                return Arrays.asList(
                        new ContenidoItem("CT_ANTES", "Antes", "Conector temporal en LSM: antes.", "lsm_antes"),
                        new ContenidoItem("CT_DESPUES", "Después", "Conector temporal en LSM: después.", "lsm_despues"),
                        new ContenidoItem("CT_AHORA", "Ahora", "Conector temporal en LSM: ahora.", "lsm_ahora"),
                        new ContenidoItem("CT_LUEGO", "Luego", "Conector temporal en LSM: luego.", "lsm_luego"),
                        new ContenidoItem("CT_MIENTRAS", "Mientras", "Conector temporal en LSM: mientras.", "lsm_mientras")
                );

            case AV_ADVERBIOS:
                return Arrays.asList(
                        new ContenidoItem("ADV_RAPIDAMENTE", "Rápidamente", "Adverbio en LSM: rápidamente.", "lsm_rapidamente"),
                        new ContenidoItem("ADV_LENTAMENTE", "Lentamente", "Adverbio en LSM: lentamente.", "lsm_lentamente"),
                        new ContenidoItem("ADV_SIEMPRE", "Siempre", "Adverbio en LSM: siempre.", "lsm_siempre"),
                        new ContenidoItem("ADV_NUNCA", "Nunca", "Adverbio en LSM: nunca.", "lsm_nunca"),
                        new ContenidoItem("ADV_AQUI", "Aquí", "Adverbio en LSM: aquí.", "lsm_aqui")
                );

            case AV_COMP_CON:
                return Arrays.asList(
                        new ContenidoItem("CC_MAS_QUE", "Más que", "Comparación en LSM: más que.", "lsm_mas_que"),
                        new ContenidoItem("CC_MENOS_QUE", "Menos que", "Comparación en LSM: menos que.", "lsm_menos_que"),
                        new ContenidoItem("CC_IGUAL_QUE", "Igual que", "Comparación en LSM: igual que.", "lsm_igual_que"),
                        new ContenidoItem("CC_PERO", "Pero", "Conector en LSM: pero.", "lsm_pero"),
                        new ContenidoItem("CC_ENTONCES", "Entonces", "Conector en LSM: entonces.", "lsm_entonces")
                );

            case AV_AMBIENTE:
                return Arrays.asList(
                        new ContenidoItem("AMB_AGUA", "Agua", "Palabra relacionada con medio ambiente.", "lsm_agua"),
                        new ContenidoItem("AMB_AIRE", "Aire", "Palabra relacionada con medio ambiente.", "lsm_aire"),
                        new ContenidoItem("AMB_ARBOL", "Árbol", "Palabra relacionada con medio ambiente.", "lsm_arbol"),
                        new ContenidoItem("AMB_BASURA", "Basura", "Palabra relacionada con medio ambiente.", "lsm_basura"),
                        new ContenidoItem("AMB_RECICLAR", "Reciclar", "Palabra relacionada con medio ambiente.", "lsm_reciclar")
                );

            case AV_NOTICIAS:
                return Arrays.asList(
                        new ContenidoItem("NOT_NOTICIA", "Noticia", "Seña relacionada con noticia.", "lsm_noticia"),
                        new ContenidoItem("NOT_EVENTO", "Evento", "Seña relacionada con evento.", "lsm_evento"),
                        new ContenidoItem("NOT_IMPORTANTE", "Importante", "Seña relacionada con importante.", "lsm_importante"),
                        new ContenidoItem("NOT_COMUNIDAD", "Comunidad", "Seña relacionada con comunidad.", "lsm_comunidad"),
                        new ContenidoItem("NOT_INFORMACION", "Información", "Seña relacionada con información.", "lsm_informacion")
                );

            // Compatibilidad vieja
            case AVA_CONECTORES:
                return getItems(AV_COMP_CON);

            case AVA_OPINIONES:
                return Arrays.asList(
                        new ContenidoItem("OP_ME_GUSTA", "Me gusta", "Seña en LSM para me gusta.", "lsm_me_gusta"),
                        new ContenidoItem("OP_NO_ME_GUSTA", "No me gusta", "Seña en LSM para no me gusta.", "lsm_no_me_gusta"),
                        new ContenidoItem("OP_CREO", "Creo", "Seña en LSM para creo.", "lsm_creo"),
                        new ContenidoItem("OP_OPINION", "Opinión", "Seña en LSM para opinión.", "lsm_opinion"),
                        new ContenidoItem("OP_IMPORTANTE", "Importante", "Seña en LSM para importante.", "lsm_importante")
                );

            case AVA_TRABAJO:
                return Arrays.asList(
                        new ContenidoItem("TR_REUNION", "Reunión", "Seña en LSM para reunión.", "lsm_reunion"),
                        new ContenidoItem("TR_TAREA", "Tarea", "Seña en LSM para tarea.", "lsm_tarea"),
                        new ContenidoItem("TR_EXAMEN", "Examen", "Seña en LSM para examen.", "lsm_examen"),
                        new ContenidoItem("TR_PROYECTO", "Proyecto", "Seña en LSM para proyecto.", "lsm_proyecto"),
                        new ContenidoItem("TR_PRESENTAR", "Presentar", "Seña en LSM para presentar.", "lsm_presentar")
                );

            case AVA_SITUACIONES:
                return Arrays.asList(
                        new ContenidoItem("SIT_EMERGENCIA", "Emergencia", "Seña en LSM para emergencia.", "lsm_emergencia"),
                        new ContenidoItem("SIT_PELIGRO", "Peligro", "Seña en LSM para peligro.", "lsm_peligro"),
                        new ContenidoItem("SIT_MEDICO", "Médico", "Seña en LSM para médico.", "lsm_medico"),
                        new ContenidoItem("SIT_POLICIA", "Policía", "Seña en LSM para policía.", "lsm_policia"),
                        new ContenidoItem("SIT_AYUDA", "Necesito ayuda", "Seña en LSM para necesito ayuda.", "lsm_necesito_ayuda")
                );

            default:
                return new ArrayList<>();
        }
    }

    public static int getTotalItemsForModule(String moduleKey) {
        moduleKey = safe(moduleKey);
        List<String> sectionIds = getSectionIds(moduleKey);

        int total = 0;

        for (String sectionId : sectionIds) {
            total += getItems(sectionId).size();
        }

        return total;
    }

    public static int getTotalSectionsForModule(String moduleKey) {
        return getSectionIds(moduleKey).size();
    }

    public static boolean isPremiumModule(String moduleKey) {
        moduleKey = safe(moduleKey);
        return INTERMEDIO.equals(moduleKey) || AVANZADO.equals(moduleKey);
    }

    public static boolean isPremiumSection(String sectionId) {
        sectionId = safe(sectionId);

        return getSectionIds(INTERMEDIO).contains(sectionId)
                || getSectionIds(AVANZADO).contains(sectionId)
                || sectionId.startsWith("AVA_");
    }

    private static String safe(String s) {
        return s == null ? "" : s.trim().toUpperCase();
    }
}