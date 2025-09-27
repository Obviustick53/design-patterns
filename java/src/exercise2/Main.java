package src.exercise2;

import src.exercise2.notification.Alert;
import src.exercise2.notification.Message;
import src.exercise2.notification.Notification;
import src.exercise2.notification.Warning;
import src.exercise2.platform.Desktop;
import src.exercise2.platform.Mobile;
import src.exercise2.platform.Web;

public class Main {
    public static void main(String[] args) {
        // Notificación tipo Mensaje en plataforma Web
        Notification messageNotification = new Message(new Web());
        messageNotification.send("Tienes un nuevo mensaje.");

        // Notificación tipo Alerta en plataforma Móvil
        Notification alertaNotification = new Alert(new Mobile());
        alertaNotification.send("¡Batería baja!");

        // Notificación tipo Confirmación en Escritorio
        Notification warningNotification = new Warning(new Desktop());
        warningNotification.send("¿Deseas guardar los cambios?");
    }
}
