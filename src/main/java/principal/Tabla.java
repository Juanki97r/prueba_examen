package principal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.awt.BorderLayout;
import java.io.File;
import java.io.IOException;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import modelos.Precipitaciones;

public class Tabla extends JFrame{
    // Modelo de tabla para gestionar los datos
    private DefaultTableModel tableModel;
    
    // Tabla que muestra los datos
    private JTable tabla;

    private JButton btonCargar;
    
    

   

    /**
     * Constructor que inicializa el JFrame y carga los datos.
     * 
     * @param title Título de la ventana
     */
    public Tabla(String title) {
        // Llama al constructor de JFrame con el título
        super(title);
        
        // Inicializa los atributos
        inicializarComponentes();

        btonCargar = new JButton("Cargar");
       add(btonCargar, BorderLayout.SOUTH);
       btonCargar.addActionListener(e -> cargarDatos("precipitacionesBadajoz.json"));
        
        
        // Configura el JFrame después de inicializar componentes
        configurarFrame();
    }

    /**
     * Inicializa los componentes de la tabla:
     * - Define las columnas de la tabla
     * - Crea el modelo de tabla
     * - Crea la JTable con el modelo
     * - Añade la tabla a un JScrollPane para permitir scroll
     */
    private void inicializarComponentes() {
        // Array con los nombres de las columnas de la tabla
        // Cada posición representa una columna en el mismo orden
        String[] columnas = {
            "Fecha",           // Columna 0: vehicleMake
            "Estación Meteorológica",          // Columna 1: vehicleModel
            "Provincia",             // Columna 2: vehicleYear
            "Precipitación"             // Columna 3: vehicleVin
                   
        };
         
        
        // Crea un DefaultTableModel con las columnas definidas
        // Este modelo gestiona los datos de la tabla (filas y columnas)
        tableModel = new DefaultTableModel(columnas, 0) {
            // Override para hacer las celdas no editables
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Todas las celdas son de solo lectura
            }
        };

        // Crea la JTable con el modelo definido
        // JTable es el componente visual que muestra la tabla
        tabla = new JTable(tableModel);

        // Ajusta el ancho de las columnas para mejor visualización
        // Columna VIN más ancha porque suele tener códigos largos
        tabla.getColumnModel().getColumn(3).setPreferredWidth(180);
        
    }

    /**
     * Configura las propiedades del JFrame:
     * - Tamaño por defecto
     * - Posición al center
     * - Operación de cierre
     * - Añade el JScrollPane con la tabla
     */
    private void configurarFrame() {
        // Establece el tamaño de la ventana: ancho 900, alto 400 píxeles
        setSize(900, 400);

        // Centra la ventana en la pantalla
        setLocationRelativeTo(null);

        // Define que ocurre al cerrar la ventana:
        // EXIT_ON_CLOSE = terminar la aplicación al cerrar la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Crea un JScrollPane que contiene la tabla
        // JScrollPane proporciona barras de desplazamiento automáticas
        // cuando el contenido de la tabla excede el área visible
        JScrollPane scrollPane = new JScrollPane(tabla);

        // Añade el JScrollPane al centro del BorderLayout
        // BorderLayout.CENTER hace que ocupe todo el espacio disponible
        add(scrollPane, BorderLayout.CENTER);
    }

    public  void cargarDatos(String ruta){

         List<Precipitaciones> catalogo = new ArrayList<>();
        try{ // Crea un mapeador de objetos a JSON
        ObjectMapper mapeador = new ObjectMapper();
        // Permite a mapeador usar fechas según java time
        mapeador.registerModule(new JavaTimeModule());
        // Lee el catálogo de vehículos desde el fichero JSON y lo guarda en una lista de objetos de tipo Vehiculo
            catalogo = mapeador.readValue(new File(ruta),
                    mapeador.getTypeFactory().constructCollectionType(List.class, Precipitaciones.class));

        } catch (IOException e) {
            // Manejo de excepciones: muestra el error si no se puede leer el archivo
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Nose pudo leer el archivo JSON");
        }  



        for (Precipitaciones p : catalogo) {
            
            Object[] fila = {
                p.getFecha(),
                p.getEstacionMeteorologica(),
                p.getProvincia(),
                p.getPrecipitacion()
                
            };
           tableModel.addRow(fila);
        } 


    }
}