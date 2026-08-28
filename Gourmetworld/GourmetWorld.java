package Gourmetworld;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Objects;

public class GourmetWorld {

    private JPanel mainpanel;
    private JComboBox comboBox1;
    private JSpinner spinner1;
    private JList list1;
    private JCheckBox papasCheckBox;
    private JCheckBox quesoAdicionalCheckBox;
    private JCheckBox salsaEspecialCheckBox;
    private JButton agregarButton;
    private JButton eliminarButton;
    private JButton confirmarButton;
    private JTextField textField1;
    private JLabel selecionado;
    private JLabel precio;
    private JLabel calorias;
    private JLabel Subtotal;
    private JTextArea textArea1;


    String[] entradas = {"churros", "arepitas"};
    int[] entradas_precio = {5000, 3000};
    int[] entradas_calorías = {200, 100};
    String[] descripcion_entradas = {"Churros: Masa frita crujiente espolvoreada con azúcar y canela. (Harina de trigo, agua, azúcar, canela, aceite).", "Arepitas: Pequeñas tortas de maíz asadas a la plancha. (Harina de maíz precocida, agua, sal, mantequilla)."};
    String[] recomendacion_entradas = {"Acompañar con una porción pequeña de salsa de chocolate amargo caliente.", "Servir con un toque de suero costeño o queso campesino rallado encima."};

    String[] platos_fuertes = {"churrasco", "milanesa"};
    int[] platos_precio = {40000, 25000};
    int[] platos_calorías = {1000, 1200};
    String[] descripcion_platos = {
            "Churrasco: Corte tierno de carne de res asado a la parrilla en su propio jugo. (Carne de res, sal marina, un toque de aceite).",
            "Milanesa: Filete de carne apanado y frito hasta quedar dorado y crujiente. (Filete de carne, huevo, miga de pan, especias, aceite)."
    };
    String[] recomendacion_platos = {
            "Acompañar con salsa chimichurri artesanal, papas fritas o ensalada fresca de la casa.",
            "Servir con una rodaja de limón fresco por encima y acompañar con puré de papa o arroz blanco."
    };
    String[] bebidas = {"agua", "jugo"};
    int[] bebidas_precio = {4000, 10000};
    int[] bebidas_calorías = {0, 300};
    String[] descripcion_bebidas = {
            "Agua: Bebida natural, purificada y refrescante, ideal para una hidratación ligera. (Agua potable purificada).",
            "Jugo: Bebida natural preparada con pulpa de fruta fresca y endulzada al gusto. (Pulpa de fruta natural, agua, azúcar)."
    };
    String[] recomendacion_bebidas = {
            "Servir bien fría, opcionalmente con una rodaja de limón o unas hojas de menta fresca.",
            "Servir con abundante hielo y consumir inmediatamente para disfrutar de la frescura de la fruta."
    };


    //GLOBALES

    String mensaje_concatenado_actual;
    ArrayList<String> mensaje_subtotal = new ArrayList();
    String mensaje_mostrado_factura = ""; //es el String que se imprimirá cada vez que se ejecute "AñADIR" este siempre se reinicia y se le vuelve a añadir todo despues de dalir a a AÑADIR
    String opcion; //ComboBox
    int precio_actual;
    int subtotal_actual; // subtotal del plato seleccionado actual
    int subtotal; //subtotal de la suma de los anteriores
    int subtotal_descuento; ////subtotal de la suma de los anteriores. pero en caso que haya descuento
    ArrayList<Integer> total_lista = new ArrayList(); //son porciones extras dadas al plato actual, aumentando su subtotal
    int indice; // indice del plato actual
    int porciones; // Jspinner
    String plato; // plato actual
    String cupon_mensaje = ""; //Es el mensaje del cupon que se muestra en el mensaje de agregar en caso que se muestre el cupón.
    double cupon_valor = 0;
    String mensaje_final;
    int calorias_actual;
    int caloris_total;


    ArrayList<String> extras_lista = new ArrayList(); //son porciones extras dadas al plato actual, aumentando su subtotal
    String extras_texto = "";
    int papas = 0;
    int salsas = 0;
    int queso = 0;

    ArrayList<Integer> lista_calorias = new ArrayList(); //la lista donde se guardaran las calorías temporales del TICKET
    //metodos
    public void actualizar_subtotal(){
         porciones = (Integer) spinner1.getValue();
         subtotal_actual = (precio_actual * porciones) + papas + salsas + queso;
        System.out.println("Subtotal del precio actual: "+subtotal_actual);
//         subtotal = subtotal_actual;
//        System.out.println("Subtotal antes de sumar: "+subtotal);

        String subtotal_texto = Integer.toString(subtotal_actual) ;
        Subtotal.setText("Subtotal: "+ subtotal_texto);
    }

    public void sumar_subtotal(){
        System.out.println(total_lista);
        subtotal = 0;
        for (int precio : total_lista){
            subtotal += precio;
        }

        System.out.println("Subtotal sumado: "+subtotal);
        subtotal_descuento = (int) (subtotal-(subtotal_actual * cupon_valor));
        System.out.println("Subtotal sumado con descuento: "+subtotal_descuento);

    }
// funcion que muestra el mensaje cuando se agrega un producto. muestra el producto agregado, los productos anteriores, el subtotal, total, y calorías.
    public void mostrar_mensaje(){

        sumar_subtotal();


        mensaje_mostrado_factura = ""; //es el String que se imprimirá cada vez que se ejecute "AñADIR" este siempre se reinicia y se le vuelve a añadir todo despues de dalir a a AÑADIR
        mensaje_concatenado_actual ="\n"+"* Producto X" +porciones+": " + plato
                +"\n"+
                "Extra: " + extras_texto
                +"\n"+
                "Subtotal: "+ subtotal_actual; // es la variable que guarda el plato y su subtotal actual
        mensaje_subtotal.add(mensaje_concatenado_actual); // lo añade a mensaje subtotal



        for (String mensaje : mensaje_subtotal){
            mensaje_mostrado_factura += mensaje;

        }
        mensaje_final = mensaje_mostrado_factura +
                "\n" +
                "------------------------"+
                "\n" +
                "Total: "+subtotal+"\n"+
                cupon_mensaje+"\n"+
                "Calorías: "+caloris_total;

        JOptionPane.showMessageDialog(null, mensaje_final);



    } // FIN FUNCION

    //es la funcion que actualiza calorías al momento de agregar
    public void  actualizar_calorias(int[] plato_caloria_actual){
        //Sumar las calorias actuales
        calorias_actual = plato_caloria_actual[indice] * porciones;
        lista_calorias.add(calorias_actual);
        caloris_total = 0; //se reinicia para que no acomule las calorías anteriores
        for (int caloria : lista_calorias){

            caloris_total += caloria;
            }
        System.out.println(lista_calorias);
    }


    public GourmetWorld() {

    //Bloquear text area
        textArea1.setFocusable(false);


    // Spinner modelo
        SpinnerNumberModel modelo_spinner = new SpinnerNumberModel(0, 0, 100, 1);
        spinner1.setModel(modelo_spinner);

        //logica combobox
        comboBox1.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {



                opcion = comboBox1.getSelectedItem().toString();
                DefaultListModel<String> modelo = new DefaultListModel<>();
                list1.setModel(modelo);

                switch (opcion) {

                    case "entradas":
                        papasCheckBox.setEnabled(false);
                        salsaEspecialCheckBox.setEnabled(false);
                        quesoAdicionalCheckBox.setEnabled(false);

                        papasCheckBox.setSelected(false);
                        salsaEspecialCheckBox.setSelected(false);
                        quesoAdicionalCheckBox.setSelected(false);

                        for (int i = 0; i < entradas.length; i++) {
                            modelo.addElement(entradas[i]);

                        }
                        break;

                    case "platos fuertes":
                        papasCheckBox.setEnabled(true);
                        quesoAdicionalCheckBox.setEnabled(true);
                        salsaEspecialCheckBox.setEnabled(true);

                        for (int i = 0; i < platos_fuertes.length; i++) {
                            modelo.addElement(platos_fuertes[i]);

                        }
                        break;

                    case "bebidas":
                        papasCheckBox.setEnabled(false);
                        quesoAdicionalCheckBox.setEnabled(false);
                        salsaEspecialCheckBox.setEnabled(false);

                        papasCheckBox.setSelected(false);
                        salsaEspecialCheckBox.setSelected(false);
                        quesoAdicionalCheckBox.setSelected(false);
                        for (int i = 0; i < bebidas.length; i++) {
                            modelo.addElement(bebidas[i]);

                        }
                        break;
                }

            }
        });
        comboBox1.setSelectedIndex(1);

        //EVENTOS MOUSE

        //COMPROBAR SELECCIONADO O NO
        list1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                indice = list1.locationToIndex(e.getPoint());
                plato = (String) list1.getModel().getElementAt(indice);
                selecionado.setText("Seleccionado: "+plato);

                if (opcion == "entradas") {
                    precio_actual = entradas_precio[indice];
                    precio.setText("Precio: " + entradas_precio[indice]);
                    calorias.setText("Calorías: " + entradas_calorías[indice]);

                    actualizar_subtotal();
                }

                if (opcion == "platos fuertes") {
                    precio_actual = platos_precio[indice];
                    precio.setText("Precio: " + platos_precio[indice]);
                    calorias.setText("Calorías: " + platos_calorías[indice]);

                    actualizar_subtotal();
                }

                if (opcion == "bebidas") {
                    precio_actual = bebidas_precio[indice];
                    precio.setText("Precio: " + bebidas_precio[indice]);
                    calorias.setText("Calorías: " + bebidas_calorías[indice]);

                    actualizar_subtotal();
                }
            }
        });


        // evento click del mouse para la descripcion
        list1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);

                if (e.getClickCount() == 2) {
                    if (opcion == "entradas") {
                        JOptionPane.showMessageDialog(null,
                                "Descripcion: " + descripcion_entradas[indice] + "\n" +
                                        "Recomendacion: " + recomendacion_entradas[indice]);

                    }

                    if (opcion == "platos fuertes") {
                        JOptionPane.showMessageDialog(null,
                                "Descripcion: " + descripcion_platos[indice] + "\n" +
                                        "Recomendacion: " + recomendacion_platos[indice]);
                    }

                    if (opcion == "bebidas") {
                        JOptionPane.showMessageDialog(null,
                                "Descripcion: " + descripcion_bebidas[indice] + "\n" +
                                        "Recomendacion: " + recomendacion_bebidas[indice]);
                    }
                }
            }
        });



        //BOTONES

        //AGREGAR

        agregarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                System.out.println(plato
//                        +"\n"+ porciones
//                        +"\n"+ subtotal_actual
//                        +"\n"+subtotal);

                if (plato == null && porciones == 0){
                    JOptionPane.showMessageDialog(null, "No hay seleccionado ningún plato");
                } else if (plato == null) {
                    JOptionPane.showMessageDialog(null, "selecciona algún plato");

                }
                else if (porciones == 0) {
                    JOptionPane.showMessageDialog(null, "selecciona la cantidad de porciones");

                }else {
                    if (opcion == "entradas") {
                        total_lista.add(subtotal_actual);
                        actualizar_calorias(entradas_calorías);
                        mostrar_mensaje();
                        actualizar_subtotal();
                    }

                    if (opcion == "platos fuertes") {
                        total_lista.add(subtotal_actual);
                        actualizar_calorias(platos_calorías);
                        mostrar_mensaje();
                        actualizar_subtotal();
                    }

                    if (opcion == "bebidas") {
                        total_lista.add(subtotal_actual);
                        actualizar_calorias(bebidas_calorías);
                        mostrar_mensaje();
                        actualizar_subtotal();
                    }

                }

            }
        });

        //ELIMINAR
        eliminarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                mensaje_subtotal.removeLast();
                lista_calorias.removeLast();
                total_lista.removeLast();
                JOptionPane.showMessageDialog(null, "Eliminado: " + mensaje_concatenado_actual);
                actualizar_subtotal();



            }
        });

        //CONFIRMAR
        confirmarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                JOptionPane.showMessageDialog(null, "*** PEDIDO FINAL *** "+ "\n" + "-------------------------"+  "\n" +mensaje_final);
            }
        });

        //SPINNER
        spinner1.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                actualizar_subtotal();

            }
        });

// CUPON (KEY)

        textField1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String cupon = "GOURMET15";
                String usuario = textField1.getText();
                System.out.println(usuario);
                System.out.println(cupon);
                if (usuario.equals(cupon)){
                    JOptionPane.showMessageDialog(null, "Cupón Valido");
                    cupon_mensaje = "Cupón: " + cupon;
                    cupon_valor = 0.15;
                    actualizar_subtotal();
                }
                else {
                    JOptionPane.showMessageDialog(null, "Cupón invalido" ,"¡Upps! ¡ha habido un problema!", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

//CHECKBOXES


        papasCheckBox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                papas = 5000;
                if (papasCheckBox.isSelected() && plato == null) {

                    JOptionPane.showMessageDialog(null, "Debes selecionar un plato primero");
                    papasCheckBox.setSelected(false);
                    papas = 0;
                    return;
                }
                if (e.getStateChange() == ItemEvent.SELECTED && plato != null) {
                    actualizar_subtotal();
                    extras_lista.add("papas, ");
                    System.out.println("Lista: "+extras_lista);

                    extras_texto = "";
                    for (String extra : extras_lista) {

                        extras_texto += extra;

                    }
                    papas = papas * porciones;
                    actualizar_subtotal();
                    System.out.println(papas);
                }

                if (e.getStateChange() != ItemEvent.SELECTED && plato != null) {

                    extras_lista.remove("papas, ");
                    System.out.println("lista: "+extras_lista);
                    extras_texto = "";
                    for (String extra : extras_lista) {
                        extras_texto += extra;

                    }

                papas = papas * porciones;
                papas -= papas;
                actualizar_subtotal();

                System.out.println(papas);

                }

            }
        });
        quesoAdicionalCheckBox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {

                queso = 3000;
                if (quesoAdicionalCheckBox.isSelected() && plato == null) {

                    JOptionPane.showMessageDialog(null, "Debes selecionar un plato primero");
                    quesoAdicionalCheckBox.setSelected(false);
                    queso = 0;
                    System.out.println(queso);
                    return;
                }

                if (e.getStateChange() == ItemEvent.SELECTED && plato != null) {
                    System.out.println("seleccionado");

                    extras_lista.add("queso, ");
                    System.out.println("Lista: "+extras_lista);
                    extras_texto = "";
                    for (String extra : extras_lista) {
                        extras_texto += extra;
                        System.out.println("texto: "+extras_texto);
                    }
                    queso = queso * porciones;
                    actualizar_subtotal();
                    System.out.println(papas);
                }

                if (e.getStateChange() != ItemEvent.SELECTED && plato != null) {

                    extras_lista.remove("queso, ");
                    System.out.println("Lista: "+extras_lista);

                    extras_texto = "";
                    for (String extra : extras_lista) {

                        extras_texto += extra;

                    }
                    queso = queso * porciones;
                    queso -= queso;
                    actualizar_subtotal();

                    System.out.println(queso);

                }
            }
        });

        salsaEspecialCheckBox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {

                salsas = 2000;
                if (salsaEspecialCheckBox.isSelected() && plato == null) {

                    JOptionPane.showMessageDialog(null, "Debes selecionar un plato primero");
                    quesoAdicionalCheckBox.setSelected(false);
                    salsas = 0;

                    return;
                }

                if (e.getStateChange() == ItemEvent.SELECTED && plato != null) {

                    extras_lista.add("salsas, ");
                    System.out.println("Lista: "+extras_lista);
                    extras_texto = "";
                    for (String extra : extras_lista) {
                        extras_texto += extra;

                    }
                    salsas = salsas * porciones;
                    actualizar_subtotal();
                    System.out.println(papas);
                }

                if (e.getStateChange() != ItemEvent.SELECTED && plato != null) {

                    extras_lista.remove("salsas, ");
                    System.out.println("Lista: "+extras_lista);
                    extras_texto = "";
                    for (String extra : extras_lista) {
                        extras_texto += extra;

                    }
                    salsas = salsas * porciones;
                    salsas -= salsas;
                    actualizar_subtotal();

                    System.out.println(salsas);

                }
            }

        });

    } //FIN CONSTRUCTOR

    public static void main(String[] args) {
        // creamos el marco
        JFrame frame = new JFrame("Gourmetworld - Comida Gourmet");
        // unir panel con el marco
        frame.setContentPane(new GourmetWorld().mainpanel);
        // Al cerrar la ventana se debe cerrar el programa
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // hacemos visible el marco
        frame.setVisible(true);
        // ajustamos elementos
        frame.pack();
        // ajustamos el tamaño
        frame.setSize(750, 750);
        // para no reajustar el tamaño
        frame.setResizable(false);
    }
}
