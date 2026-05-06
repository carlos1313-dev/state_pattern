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
 * Interfaz que define el contrato del patrón State para el reproductor.
 *
 * Cada estado concreto implementa estas acciones con su propio
 * comportamiento, eliminando la necesidad de condicionales (switch/if)
 * dispersos en el contexto.
 *
 * @see ReproductorMusica
 */
public interface EstadoReproductor {

    /**
     * Acción de reproducir o reanudar la pista actual.
     *
     * @param reproductor el contexto que permite hacer transiciones de estado
     */
    void play(ReproductorMusica reproductor);

    /**
     * Acción de pausar la reproducción en curso.
     *
     * @param reproductor el contexto que permite hacer transiciones de estado
     */
    void pause(ReproductorMusica reproductor);

    /**
     * Acción de detener por completo la reproducción.
     *
     * @param reproductor el contexto que permite hacer transiciones de estado
     */
    void stop(ReproductorMusica reproductor);

    /**
     * Acción de saltar a la siguiente pista.
     * El comportamiento varía según el estado actual.
     *
     * @param reproductor el contexto que permite hacer transiciones de estado
     */
    void next(ReproductorMusica reproductor);
}