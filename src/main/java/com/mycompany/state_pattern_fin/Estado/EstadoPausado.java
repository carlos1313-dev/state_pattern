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
 * Estado concreto: el reproductor está pausado en una pista.
 *
 * Desde aquí se puede reanudar la reproducción, detener o saltar de pista
 * (permaneciendo en pausa). Intentar pausar de nuevo no tiene efecto.
 */
public class EstadoPausado implements EstadoReproductor {

    /**
     * Reanuda la reproducción y transiciona al estado {@link EstadoReproduciendo}.
     */
    @Override
    public void play(ReproductorMusica reproductor) {
        System.out.println("️  Reanudando desde pausa…");
        reproductor.setEstado((EstadoReproductor) new EstadoReproduciendo());
    }

    /**
     * El reproductor ya está pausado; no es necesaria ninguna acción.
     */
    @Override
    public void pause(ReproductorMusica reproductor) {
        System.out.println("️  Ya estaba en pausa.");
    }

    /**
     * Detiene la reproducción desde pausa y transiciona al estado {@link EstadoDetenido}.
     */
    @Override
    public void stop(ReproductorMusica reproductor) {
        System.out.println("️  Deteniendo…");
        reproductor.setEstado((EstadoReproductor) new EstadoDetenido());
    }

    /**
     * Salta a la siguiente pista manteniéndose en pausa.
     * No hay cambio de estado.
     */
    @Override
    public void next(ReproductorMusica reproductor) {
        System.out.println("️  Siguiente pista (seguirá en pausa)...");
        // Permanece en EstadoPausado; no hay transición de estado
    }
}