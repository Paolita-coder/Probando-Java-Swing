import javax.swing.*;
import java.awt.*;

public class ventana {
    JFrame ventanac;
    JLabel label, label1;
    JPanel panelA, subpanelA;
    JButton boton, boton1;
    JButton boton2, boton3;
    JTextField texto;

    void crearventana() {
        ventanac = new JFrame();
        ventanac.setTitle("mi ventana");
        ventanac.setSize(400, 400);
        ventanac.setVisible(true);
        ventanac.setDefaultCloseOperation(ventanac.EXIT_ON_CLOSE);
        ventanac.setLocationRelativeTo(null);

        label = new JLabel("hola");
        ventanac.setLayout(new BoxLayout(ventanac.getContentPane(), BoxLayout.Y_AXIS));

        label1 = new JLabel();
        label1.setText("como");

        ventanac.add(label);
        ventanac.add(label1);
        ventanac.add(panelA);
    }

    void panelA() {
        panelA = new JPanel();
        panelA.setBackground(Color.PINK);
        boton = new JButton("enviar");
        boton1 = new JButton("cancelar");


        panelA.add(boton);
        panelA.add(boton1);
        panelA.setLayout(new BoxLayout(panelA, BoxLayout.X_AXIS));
        texto=new JTextField(10);

        //subpanelA
        //creo un nuevo panel dentro del panelA
        //para organizar mejor los componentes
        //el subpanelA tendra un fondo amarillo y estara dentro del panelA
        //el subpanelA tendra un boton de enviar, un boton de cancelar y un campo de texto
        //el subpanelA tendra un layout null para poder colocar los componentes en cualquier lugar
        //el boton de enviar estara en la parte superior izquierda del subpanelA
        //el boton de cancelar estara debajo del boton de enviar
        //el campo de texto estara a la derecha del boton de enviar
        //el subpanelA se agregara al panelA para que se muestre en la ventana
        //el subpanelA se agregara al panelA para que se muestre en la ventana
        //el subpanelA se agregara al panelA para que se muestre en la ventana
        subpanelA = new JPanel();
        subpanelA.setBackground(Color.YELLOW);
        boton2 = new JButton("enviar");
        boton3 = new JButton("cancelar");
        texto=new JTextField(10);
        subpanelA.setLayout(null);
        boton2.setBounds(10, 20, 100, 50);
        boton3.setBounds(10, 70, 100, 150);
        texto.setBounds(150, 20, 100, 30);
        subpanelA.add(boton2);
        subpanelA.add(boton3);
        subpanelA.add(texto);

        panelA.add(subpanelA);//Aqui guardo el panel dentro de otro
    }

    ventana() {
        panelA();
        crearventana();
    }
}