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
 * Contexto del patrón State: representa el reproductor de música.
 *
 * Mantiene una referencia al estado actual y delega todas las acciones
 * al objeto de estado correspondiente. No contiene ninguna lógica
 * condicional (if/switch); cada estado sabe cómo comportarse y cómo
 * realizar la transición al siguiente estado.
 *
 * <p>Patrón aplicado: <b>State</b></p>
 *
 * @see EstadoReproductor
 * @see EstadoDetenido
 * @see EstadoReproduciendo
 * @see EstadoPausado
 */
public class ReproductorMusica {

    /**
     * Estado actual del reproductor.
     * Se inicializa en {@link EstadoDetenido} como estado de arranque.
     */
    private EstadoReproductor estado;

    /**
     * Construye un nuevo reproductor en estado detenido.
     */
    public ReproductorMusica() {
        this.estado = (EstadoReproductor) new EstadoDetenido();
    }

    /**
     * Cambia el estado interno del reproductor.
     * Este método es invocado por los estados concretos para realizar
     * transiciones; no debe llamarse directamente desde el cliente.
     *
     * @param nuevoEstado el nuevo estado al que transicionar
     */
    public void setEstado(EstadoReproductor nuevoEstado) {
        this.estado = nuevoEstado;
    }

    /**
     * Solicita reproducir o reanudar. Delega al estado actual.
     */
    public void play() {
        estado.play(this);
    }

    /**
     * Solicita pausar la reproducción. Delega al estado actual.
     */
    public void pause() {
        estado.pause(this);
    }

    /**
     * Solicita detener la reproducción. Delega al estado actual.
     */
    public void stop() {
        estado.stop(this);
    }

    /**
     * Solicita saltar a la siguiente pista. Delega al estado actual.
     */
    public void next() {
        estado.next(this);
    }
}