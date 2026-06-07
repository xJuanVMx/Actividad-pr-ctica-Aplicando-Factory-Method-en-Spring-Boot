package com.Actividad.Factory_Method.implementations;

import com.Actividad.Factory_Method.interfaces.Notificacion;

public class NotificacionWhatsApp implements Notificacion {
    @Override
    public String enviar(){
        return "Mensaje enviado por WhatsApp";
    }
}
