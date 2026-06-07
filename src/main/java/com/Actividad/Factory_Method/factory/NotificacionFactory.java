package com.Actividad.Factory_Method.factory;

import com.Actividad.Factory_Method.interfaces.Notificacion;
import com.Actividad.Factory_Method.implementations.NotificacionEmail;
import com.Actividad.Factory_Method.implementations.NotificacionSMS;
import com.Actividad.Factory_Method.implementations.NotificacionWhatsApp;

public class NotificacionFactory {
    public static Notificacion crearNotificacion(String tipo){
         if (tipo.equalsIgnoreCase("sms")) {
            return new NotificacionSMS();
        }
        if (tipo.equalsIgnoreCase("email")) {
            return new NotificacionEmail();
        }
        if (tipo.equalsIgnoreCase("whatsapp")) {
            return new NotificacionWhatsApp();
        }
       
        throw new IllegalArgumentException("Tipo de Notificacion no válido");
    }
    }
    

