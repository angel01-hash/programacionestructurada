public static void main(String[] args) {
        //declarar variables
     double promedio = 0.0, calif1 = 0.0,
             calif2 = 0.0, calif3 = 0.0;
     //solicitar las calificaciones y calcular el promedio
        calif1 = Double.parseDouble
                (JOptionPane.showInputDialog("Introduce la calificación 1"));
        calif2 = Double.parseDouble
                (JOptionPane.showInputDialog("Introduce la calificación 2"));
        calif3 = Double.parseDouble
                (JOptionPane.showInputDialog("Introduce la calificación 3"));
        promedio = (calif1 + calif2 + calif3)/3;

        if (promedio >=7.0){
            JOptionPane.showMessageDialog(null,
                    "Aprobado");
        }
    }