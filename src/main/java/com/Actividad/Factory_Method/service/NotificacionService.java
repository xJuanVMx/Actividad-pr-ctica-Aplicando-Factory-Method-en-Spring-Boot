package com.Actividad.Factory_Method.service;

import com.Actividad.Factory_Method.interfaces.Notificacion;
import com.Actividad.Factory_Method.factory.NotificacionFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificacionService {
    public String enviar(String tipo){
        Notificacion notificacion = NotificacionFactory.crearNotificacion(tipo);
        return notificacion.enviar();
    }
}
