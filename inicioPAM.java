import java.util.Scanner;

class inicioPAM {

    public void reglamentoPOO() {
        System.out.println("Reglamento POO");
        System.out.println("1. Se requiere el 80% de asistencia para tener derecho a evaluación parcial y 90% de trabajos en clase.");
        System.out.println("2. Se permite 10 minutos de tolerancia y si el alumno llega después de ese tiempo puede permanecer en clase, pero no se tomará la asistencia (solamente en los horarios de inicio: 7:00 am y 1:00 pm).");
        System.out.println("3. Las justificaciones deben solicitarse mediante el correo institucional con un plazo máximo de 24 horas posterior a la falta en clase mediante correo del tutor(a), siempre dentro de la fecha límite permitida, de lo contrario no se aceptarán, únicamente se aceptarán recetas médicas y citatorios jurídicos (de forma física deben ser presentados al tutor para validación y de forma posterior enviados).");
        System.out.println("4. Las tareas y trabajos deberán subirse al Classroom de forma individual y no se recibirán de manera extemporánea (salvo justificación validada por el tutor).");
        System.out.println("5. Las tareas y trabajos se entregan en tiempo y forma; la demora de un trabajo o tarea sin justificación y/o con justificación fuera del límite no se aceptan.");
        System.out.println("6. Usar solo el correo institucional para trabajar bajo la plataforma Google Classroom.");
        System.out.println("7. El plagio o copia de trabajos y/o tareas condiciona la reprobación de la asignatura y se reportará al área correspondiente.");
        System.out.println("8. Deshonestidad académica implica reprobar el parcial sin derecho a examen final.");
        System.out.println("9. En circunstancias de indisciplina o falta de respeto por parte del alumno hacia docentes, administrativos, compañeros o cualquier persona perteneciente a la universidad, se realizará primera llamada de atención; si el alumno hace caso omiso tendrá que abandonar el aula; en caso de reincidencia de este tipo el alumno no tendrá derecho a examen final o parcial.");
        System.out.println("10. El uso de laptops y/o dispositivos móviles queda limitado a uso exclusivo de las actividades que así lo requieran.");
        System.out.println("11. Prohibido el uso de audífonos durante la clase.");
        System.out.println("12. Prohibido consumir líquidos en el salón.");
        System.out.println("13. Prohibido consumir alimentos en el salón.");
        System.out.println("14. Cualquier inconformidad debe ser revisada primeramente por parte del alumno con el docente; de no resolverse, pasar con su respectivo tutor y de ser necesario con la coordinación de su carrera; en caso de no solucionarse pasará a la dirección del programa educativo (debe mantenerse el seguimiento obligatorio).");
        System.out.println("15. Cualquier situación no prevista en el presente reglamento pasar directamente con la dirección del programa educativo.");
        System.out.println("16. El proceso de calificaciones de los estudiantes debe ser transparente; antes de entregar exámenes y promedios se brindará retroalimentación.");
        System.out.println("17. Una vez terminada la primera sesión de la materia, después de que el listado oficial se entregue, por mayoría de los estudiantes presentes se podrá realizar la primera planeación de la materia, una vez tomado o aceptado por el grupo será válido para todo alumno inscrito al curso aunque no esté presente en la primera sesión.");
    }

    public void LineamientosClassroom() {
        System.out.println("Lineamientos Classroom");
        System.out.println("1. Entrega de trabajos.");
        System.out.println("2. Privacidad de datos.");
        System.out.println("3. Uso educativo.");
        System.out.println("4. Contenido seguro.");
    }

    public void FechasdeParciales() {
        System.out.println("Fechas de Parciales");
        System.out.println("1. Parcial 1: 29-09-2025");
        System.out.println("2. Parcial 2: 03-11-2025");
        System.out.println("3. Parcial 3: 01-12-2025");
    }

    public void PorcentajesporParcial() {
        System.out.println("Porcentajes por Parcial");
        System.out.println("TIPO DE EVALUACIÓN \t1P \t2P \t3P");
        System.out.println("Evidencia de Conocimiento \t40% \t40% \t20%");
        System.out.println("Evidencia de Desempeño \t20% \t20% \t10%");
        System.out.println("Evidencia de Producto \t30% \t20% \t40%");
        System.out.println("Proyecto Integrador \t10% \t20% \t30%");
    }

    public static void main(String[] args) {
        inicioPAM metodos = new inicioPAM();
        metodos.reglamentoPOO();
        System.out.println("\n----------");
        metodos.LineamientosClassroom();
        System.out.println("\n--------------");
        metodos.FechasdeParciales();
        System.out.println("\n---------");
        metodos.PorcentajesporParcial();
    }
}
