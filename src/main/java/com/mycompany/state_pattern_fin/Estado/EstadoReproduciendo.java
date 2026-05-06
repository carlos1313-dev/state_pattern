/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.state_pattern_fin.Estado;

/**
 *
 * @author sangr
 */
/**
 * Estado concreto: el reproductor está reproduciendo música activamente.
 *
 * Desde aquí se puede pausar, detener o saltar de pista.
 * Intentar reproducir de nuevo no tiene efecto adicional.
 */
public class EstadoReproduciendo implements EstadoReproductor {

    /**
     * El reproductor ya está en reproducción; no es necesaria ninguna acción.
     */
    @Override
    public void play(ReproductorMusica reproductor) {
        System.out.println("️  Ya se está reproduciendo.");
    }

    /**
     * Pausa la reproducción y transiciona al estado {@link EstadoPausado}.
     */
    @Override
    public void pause(ReproductorMusica reproductor) {
        System.out.println("️  Pausando…");
        reproductor.setEstado(new EstadoPausado());
    }

    /**
     * Detiene la reproducción y transiciona al estado {@link EstadoDetenido}.
     */
    @Override
    public void stop(ReproductorMusica reproductor) {
        System.out.println("️  Deteniendo…");
        reproductor.setEstado((EstadoReproductor) new EstadoDetenido());
    }

    /**
     * Salta a la siguiente pista manteniendo el estado de reproducción.
     * No hay cambio de estado.
     */
    @Override
    public void next(ReproductorMusica reproductor) {
        System.out.println("️  Siguiente pista…");
        // Permanece en EstadoReproduciendo; no hay transición de estado
    }
}