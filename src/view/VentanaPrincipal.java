package view;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import controller.VehiculoController;
import model.Vehiculo;
import observer.Observer;
import factory.VehiculoFactory;

/**
 * Vista principal del patrón MVC
 * Interfaz gráfica con Swing - Campos dinámicos según tipo de vehículo
 */
public class VentanaPrincipal extends JFrame implements Observer, ActionListener, ListSelectionListener {
    // Componentes del panel izquierdo (formulario)
    private JButton botonCarro;
    private JButton botonMoto;
    private JButton botonBicicleta;
    private String tipoSeleccionado; // null, "Carro", "Moto", "Bicicleta"
    private JPanel panelCampos;
    private JButton botonCrear;
    
    // Campos dinámicos (se muestran/ocultan según el tipo)
    // Campos para Carro
    private JLabel labelMarcaCarro;
    private JTextField campoMarcaCarro;
    private JLabel labelAñoCarro;
    private JTextField campoAñoCarro;
    private JLabel labelCapacidad;
    private JTextField campoCapacidad;
    private JLabel labelTransmision;
    private JComboBox<String> comboTransmision;
    
    // Campos para Moto
    private JLabel labelMarcaMoto;
    private JTextField campoMarcaMoto;
    private JLabel labelAñoMoto;
    private JTextField campoAñoMoto;
    private JLabel labelColorMoto;
    private JTextField campoColorMoto;
    
    // Campos para Bicicleta
    private JLabel labelColorBici;
    private JTextField campoColorBici;
    private JLabel labelTipoBici;
    private JTextField campoTipoBici;
    private JLabel labelMarcaBici;
    private JTextField campoMarcaBici;
    
    // Componentes del panel derecho (lista)
    private JList<String> listaVehiculos;
    private DefaultListModel<String> modeloLista;
    
    // Componente del panel inferior (descripción)
    private JTextArea areaDescripcion;
    
    // Controller
    private VehiculoController controller;
    
    // Lista de vehículos para referencia
    private java.util.List<Vehiculo> vehiculos;

    public VentanaPrincipal() {
        super("Sistema de Gestión de Vehículos");
        
        controller = new VehiculoController();
        vehiculos = controller.getVehiculos();
        
        // Registrar esta ventana como observador
        controller.getObservable().agregarObservador(this);
        
        configurarVentana();
        crearComponentes();
        organizarLayout();
        deshabilitarCampos(); // Inicialmente los campos están deshabilitados
    }

    private void configurarVentana() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    private void crearComponentes() {
        // Panel izquierdo - Formulario
        JPanel panelIzquierdo = new JPanel();
        panelIzquierdo.setBorder(BorderFactory.createTitledBorder("Crear Vehículo"));
        panelIzquierdo.setLayout(new BorderLayout(5, 5));

        // Panel superior con botones de tipo
        JPanel panelTipo = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelTipo.setBorder(BorderFactory.createTitledBorder("Seleccione Tipo de Vehículo"));
        
        botonCarro = new JButton("Carro");
        botonMoto = new JButton("Moto");
        botonBicicleta = new JButton("Bicicleta");
        
        // Configurar botones
        botonCarro.setPreferredSize(new Dimension(80, 30));
        botonMoto.setPreferredSize(new Dimension(80, 30));
        botonBicicleta.setPreferredSize(new Dimension(80, 30));
        
        // Configurar para que el color de fondo funcione
        botonCarro.setOpaque(false);
        botonMoto.setOpaque(false);
        botonBicicleta.setOpaque(false);
        
        // Agregar listeners
        botonCarro.addActionListener(e -> seleccionarTipo("Carro"));
        botonMoto.addActionListener(e -> seleccionarTipo("Moto"));
        botonBicicleta.addActionListener(e -> seleccionarTipo("Bicicleta"));
        
        panelTipo.add(botonCarro);
        panelTipo.add(botonMoto);
        panelTipo.add(botonBicicleta);
        
        panelIzquierdo.add(panelTipo, BorderLayout.NORTH);
        
        tipoSeleccionado = null; // Inicialmente ningún tipo seleccionado

        // Panel de campos dinámicos
        panelCampos = new JPanel();
        panelCampos.setLayout(new GridBagLayout());
        crearCamposDinamicos();
        panelIzquierdo.add(panelCampos, BorderLayout.CENTER);

        // Botón crear
        botonCrear = new JButton("Crear Vehículo");
        botonCrear.addActionListener(this);
        botonCrear.setPreferredSize(new Dimension(200, 35));
        JPanel panelBoton = new JPanel();
        panelBoton.add(botonCrear);
        panelIzquierdo.add(panelBoton, BorderLayout.SOUTH);

        // Panel derecho - Lista (más estrecha)
        JPanel panelDerecho = new JPanel(new BorderLayout());
        panelDerecho.setBorder(BorderFactory.createTitledBorder("Lista de Vehículos"));
        
        modeloLista = new DefaultListModel<>();
        listaVehiculos = new JList<>(modeloLista);
        listaVehiculos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaVehiculos.addListSelectionListener(this);
        
        JScrollPane scrollLista = new JScrollPane(listaVehiculos);
        scrollLista.setPreferredSize(new Dimension(200, 400)); // Más estrecha
        panelDerecho.add(scrollLista, BorderLayout.CENTER);

        // Panel inferior - Descripción
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBorder(BorderFactory.createTitledBorder("Descripción del Vehículo Seleccionado"));
        areaDescripcion = new JTextArea(6, 50);
        areaDescripcion.setEditable(false);
        areaDescripcion.setFont(new Font("Arial", Font.PLAIN, 14));
        areaDescripcion.setBackground(Color.WHITE);
        areaDescripcion.setLineWrap(true);
        areaDescripcion.setWrapStyleWord(true);
        JScrollPane scrollDescripcion = new JScrollPane(areaDescripcion);
        panelInferior.add(scrollDescripcion, BorderLayout.CENTER);

        // Agregar paneles a la ventana
        add(panelIzquierdo, BorderLayout.WEST);
        add(panelDerecho, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);
    }

    private void crearCamposDinamicos() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Campos para Carro
        gbc.gridx = 0; gbc.gridy = 0;
        labelMarcaCarro = new JLabel("Marca:");
        campoMarcaCarro = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 1;
        labelAñoCarro = new JLabel("Año:");
        campoAñoCarro = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 2;
        labelCapacidad = new JLabel("Capacidad de Asientos:");
        campoCapacidad = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 3;
        labelTransmision = new JLabel("Transmisión:");
        comboTransmision = new JComboBox<>(new String[]{"Automático", "Sincrónico"});
        comboTransmision.setPreferredSize(new Dimension(150, 25));

        // Campos para Moto
        gbc.gridx = 0; gbc.gridy = 0;
        labelMarcaMoto = new JLabel("Marca:");
        campoMarcaMoto = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 1;
        labelAñoMoto = new JLabel("Año:");
        campoAñoMoto = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 2;
        labelColorMoto = new JLabel("Color:");
        campoColorMoto = new JTextField(15);

        // Campos para Bicicleta
        gbc.gridx = 0; gbc.gridy = 0;
        labelColorBici = new JLabel("Color:");
        campoColorBici = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 1;
        labelTipoBici = new JLabel("Tipo:");
        campoTipoBici = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 2;
        labelMarcaBici = new JLabel("Marca:");
        campoMarcaBici = new JTextField(15);
    }

    private void actualizarCampos() {
        panelCampos.removeAll();
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        if (tipoSeleccionado == null) {
            // Mostrar mensaje si no hay tipo seleccionado
            JLabel mensaje = new JLabel("Seleccione un tipo de vehículo");
            mensaje.setForeground(Color.GRAY);
            mensaje.setFont(new Font("Arial", Font.ITALIC, 12));
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 2;
            panelCampos.add(mensaje, gbc);
            panelCampos.revalidate();
            panelCampos.repaint();
            return;
        }

        if ("Carro".equals(tipoSeleccionado)) {
            gbc.gridx = 0; gbc.gridy = 0;
            panelCampos.add(labelMarcaCarro, gbc);
            gbc.gridx = 1;
            panelCampos.add(campoMarcaCarro, gbc);

            gbc.gridx = 0; gbc.gridy = 1;
            panelCampos.add(labelAñoCarro, gbc);
            gbc.gridx = 1;
            panelCampos.add(campoAñoCarro, gbc);

            gbc.gridx = 0; gbc.gridy = 2;
            panelCampos.add(labelCapacidad, gbc);
            gbc.gridx = 1;
            panelCampos.add(campoCapacidad, gbc);

            gbc.gridx = 0; gbc.gridy = 3;
            panelCampos.add(labelTransmision, gbc);
            gbc.gridx = 1;
            panelCampos.add(comboTransmision, gbc);
        } else if ("Moto".equals(tipoSeleccionado)) {
            gbc.gridx = 0; gbc.gridy = 0;
            panelCampos.add(labelMarcaMoto, gbc);
            gbc.gridx = 1;
            panelCampos.add(campoMarcaMoto, gbc);

            gbc.gridx = 0; gbc.gridy = 1;
            panelCampos.add(labelAñoMoto, gbc);
            gbc.gridx = 1;
            panelCampos.add(campoAñoMoto, gbc);

            gbc.gridx = 0; gbc.gridy = 2;
            panelCampos.add(labelColorMoto, gbc);
            gbc.gridx = 1;
            panelCampos.add(campoColorMoto, gbc);
        } else if ("Bicicleta".equals(tipoSeleccionado)) {
            gbc.gridx = 0; gbc.gridy = 0;
            panelCampos.add(labelColorBici, gbc);
            gbc.gridx = 1;
            panelCampos.add(campoColorBici, gbc);

            gbc.gridx = 0; gbc.gridy = 1;
            panelCampos.add(labelTipoBici, gbc);
            gbc.gridx = 1;
            panelCampos.add(campoTipoBici, gbc);

            gbc.gridx = 0; gbc.gridy = 2;
            panelCampos.add(labelMarcaBici, gbc);
            gbc.gridx = 1;
            panelCampos.add(campoMarcaBici, gbc);
        }

        panelCampos.revalidate();
        panelCampos.repaint();
    }

    private void organizarLayout() {
        JPanel panelIzq = (JPanel) getContentPane().getComponent(0);
        panelIzq.setPreferredSize(new Dimension(350, 0));
    }

    /**
     * Selecciona un tipo de vehículo y actualiza la interfaz
     */
    private void seleccionarTipo(String tipo) {
        tipoSeleccionado = tipo;
        
        // Resetear colores y opacidad de todos los botones
        botonCarro.setBackground(null);
        botonCarro.setOpaque(false);
        botonMoto.setBackground(null);
        botonMoto.setOpaque(false);
        botonBicicleta.setBackground(null);
        botonBicicleta.setOpaque(false);
        
        // Poner en verde el botón seleccionado
        if ("Carro".equals(tipo)) {
            botonCarro.setBackground(Color.GREEN);
            botonCarro.setOpaque(true);
        } else if ("Moto".equals(tipo)) {
            botonMoto.setBackground(Color.GREEN);
            botonMoto.setOpaque(true);
        } else if ("Bicicleta".equals(tipo)) {
            botonBicicleta.setBackground(Color.GREEN);
            botonBicicleta.setOpaque(true);
        }
        
        // Actualizar campos y habilitarlos
        actualizarCampos();
        habilitarCampos();
    }

    /**
     * Habilita los campos de entrada según el tipo seleccionado
     */
    private void habilitarCampos() {
        if ("Carro".equals(tipoSeleccionado)) {
            campoMarcaCarro.setEnabled(true);
            campoAñoCarro.setEnabled(true);
            campoCapacidad.setEnabled(true);
            comboTransmision.setEnabled(true);
        } else if ("Moto".equals(tipoSeleccionado)) {
            campoMarcaMoto.setEnabled(true);
            campoAñoMoto.setEnabled(true);
            campoColorMoto.setEnabled(true);
        } else if ("Bicicleta".equals(tipoSeleccionado)) {
            campoColorBici.setEnabled(true);
            campoTipoBici.setEnabled(true);
            campoMarcaBici.setEnabled(true);
        }
    }

    /**
     * Deshabilita todos los campos de entrada
     */
    private void deshabilitarCampos() {
        campoMarcaCarro.setEnabled(false);
        campoAñoCarro.setEnabled(false);
        campoCapacidad.setEnabled(false);
        comboTransmision.setEnabled(false);
        campoMarcaMoto.setEnabled(false);
        campoAñoMoto.setEnabled(false);
        campoColorMoto.setEnabled(false);
        campoColorBici.setEnabled(false);
        campoTipoBici.setEnabled(false);
        campoMarcaBici.setEnabled(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == botonCrear) {
            crearVehiculo();
        }
    }

    private void crearVehiculo() {
        if (tipoSeleccionado == null) {
            JOptionPane.showMessageDialog(this, 
                "Por favor seleccione un tipo de vehículo primero", 
                "Error", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        Vehiculo vehiculo = null;

        try {
            if ("Carro".equals(tipoSeleccionado)) {
                // Validar campos de carro
                if (campoMarcaCarro.getText().trim().isEmpty() ||
                    campoAñoCarro.getText().trim().isEmpty() ||
                    campoCapacidad.getText().trim().isEmpty()) {
                    throw new IllegalArgumentException("Por favor complete todos los campos");
                }

                int año = Integer.parseInt(campoAñoCarro.getText().trim());
                int capacidad = Integer.parseInt(campoCapacidad.getText().trim());
                String transmision = (String) comboTransmision.getSelectedItem();

                if (año < 1900 || año > 2100) {
                    throw new IllegalArgumentException("Año debe estar entre 1900 y 2100");
                }
                if (capacidad < 1 || capacidad > 50) {
                    throw new IllegalArgumentException("Capacidad debe ser entre 1 y 50");
                }

                vehiculo = controller.crearCarro(
                    campoMarcaCarro.getText().trim(),
                    año,
                    capacidad,
                    transmision
                );

                // Limpiar campos y deshabilitarlos
                campoMarcaCarro.setText("");
                campoAñoCarro.setText("");
                campoCapacidad.setText("");
                deshabilitarCampos();
                // Resetear selección
                tipoSeleccionado = null;
                botonCarro.setBackground(null);
                botonCarro.setOpaque(false);

            } else if ("Moto".equals(tipoSeleccionado)) {
                // Validar campos de moto
                if (campoMarcaMoto.getText().trim().isEmpty() ||
                    campoAñoMoto.getText().trim().isEmpty() ||
                    campoColorMoto.getText().trim().isEmpty()) {
                    throw new IllegalArgumentException("Por favor complete todos los campos");
                }

                int año = Integer.parseInt(campoAñoMoto.getText().trim());
                if (año < 1900 || año > 2100) {
                    throw new IllegalArgumentException("Año debe estar entre 1900 y 2100");
                }

                vehiculo = controller.crearMoto(
                    campoMarcaMoto.getText().trim(),
                    año,
                    campoColorMoto.getText().trim()
                );

                // Limpiar campos y deshabilitarlos
                campoMarcaMoto.setText("");
                campoAñoMoto.setText("");
                campoColorMoto.setText("");
                deshabilitarCampos();
                // Resetear selección
                tipoSeleccionado = null;
                botonMoto.setBackground(null);
                botonMoto.setOpaque(false);

            } else if ("Bicicleta".equals(tipoSeleccionado)) {
                // Validar campos de bicicleta
                if (campoColorBici.getText().trim().isEmpty() ||
                    campoTipoBici.getText().trim().isEmpty() ||
                    campoMarcaBici.getText().trim().isEmpty()) {
                    throw new IllegalArgumentException("Por favor complete todos los campos");
                }

                vehiculo = controller.crearBicicleta(
                    campoColorBici.getText().trim(),
                    campoTipoBici.getText().trim(),
                    campoMarcaBici.getText().trim()
                );

                // Limpiar campos y deshabilitarlos
                campoColorBici.setText("");
                campoTipoBici.setText("");
                campoMarcaBici.setText("");
                deshabilitarCampos();
                // Resetear selección
                tipoSeleccionado = null;
                botonBicicleta.setBackground(null);
                botonBicicleta.setOpaque(false);
            }
            
            // Actualizar panel de campos para mostrar mensaje
            actualizarCampos();

            if (vehiculo != null) {
                JOptionPane.showMessageDialog(this, 
                    "Vehículo creado exitosamente!", 
                    "Éxito", 
                    JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Por favor ingrese valores numéricos válidos", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, 
                ex.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) {
            int indice = listaVehiculos.getSelectedIndex();
            if (indice >= 0) {
                controller.seleccionarVehiculo(indice);
            }
        }
    }

    // Implementación de Observer
    @Override
    public void vehiculoCreado(Vehiculo vehiculo) {
        vehiculos = controller.getVehiculos();
        modeloLista.addElement(vehiculo.toString());
    }

    @Override
    public void vehiculoSeleccionado(Vehiculo vehiculo) {
        if (vehiculo != null) {
            areaDescripcion.setText(vehiculo.getDescripcion());
        }
    }
}
