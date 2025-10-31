package com.example.figuras.service;

import com.example.figuras.model.Figura;
import groovy.lang.GroovyClassLoader;
import org.codehaus.groovy.control.CompilerConfiguration;

import java.io.File;
import java.lang.reflect.Constructor;
import java.util.Map;

public class FiguraFactory {

    // Carpeta base donde están las clases Java
    private static final String BASE_PACKAGE = "com.example.figuras.model";

    /**
     * Crea una figura a partir de su nombre ("Circulo", "Rectangulo", etc.)
     * Si no existe en Java, intenta cargarla desde un script Groovy.
     */
    public static Figura crearFigura(String nombre, Map<String, Object> parametros) throws Exception {
        try {
            // Intenta cargar la clase Java por nombre
            Class<?> clazz = Class.forName(BASE_PACKAGE + "." + nombre);

            // Busca el constructor que coincida con la cantidad de parámetros
            Constructor<?> constructor = obtenerConstructor(clazz, parametros);

            // Obtiene los valores de los parámetros
            Object[] valores = parametros.values().toArray();

            return (Figura) constructor.newInstance(valores);

        } catch (ClassNotFoundException e) {
            // Si no existe, intenta cargar desde Groovy
            return cargarFiguraDesdeGroovy(nombre, parametros);
        }
    }

    /**
     * Encuentra un constructor basado en el número de parámetros.
     */
    private static Constructor<?> obtenerConstructor(Class<?> clazz, Map<String, Object> parametros) throws Exception {
        for (Constructor<?> c : clazz.getConstructors()) {
            if (c.getParameterCount() == parametros.size()) {
                return c;
            }
        }
        throw new NoSuchMethodException("No se encontró un constructor válido para " + clazz.getName());
    }

    /**
     * Carga una clase de figura definida en un script Groovy (por ejemplo, Pentagono.groovy).
     */
    private static Figura cargarFiguraDesdeGroovy(String nombre, Map<String, Object> parametros) throws Exception {
        String rutaScript = System.getProperty("user.dir") + File.separator + "scripts" + File.separator + nombre + ".groovy";
        System.out.println("🔍 Buscando script en: " + rutaScript);

        File scriptFile = new File(rutaScript);


        if (!scriptFile.exists() || !scriptFile.isFile()) {
            System.out.println("⚠️ No se pudo acceder al archivo: " + scriptFile.getAbsolutePath());
            throw new ClassNotFoundException("No se encontró la clase Java ni el script Groovy: " + nombre);
        } else {
            System.out.println("✅ Archivo encontrado correctamente: " + scriptFile.getAbsolutePath());
        }


        // Configurar y cargar el script
        CompilerConfiguration config = new CompilerConfiguration();
        GroovyClassLoader loader = new GroovyClassLoader(FiguraFactory.class.getClassLoader(), config);
        Class<?> groovyClass = loader.parseClass(scriptFile);

        // Instanciar usando el primer constructor encontrado
        Constructor<?> constructor = groovyClass.getConstructors()[0];
        Object[] valores = parametros.values().toArray();

        return (Figura) constructor.newInstance(valores);
    }
}
