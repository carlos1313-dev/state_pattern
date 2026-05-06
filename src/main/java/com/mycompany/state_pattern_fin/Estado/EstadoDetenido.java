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
 * Estado concreto: el reproductor está completamente detenido.
 *
 * Es el estado inicial del reproductor. Desde aquí se puede iniciar
 * la reproducción o saltar de pista (lo que también inicia la reproducción).
 * No tiene sentido pausar ni detener en este estado.
 */
public class EstadoDetenido implements EstadoReproductor {

    /**
     * Inicia la reproducción y transiciona al estado {@link EstadoReproduciendo}.
     */
    @Override
    public void play(ReproductorMusica reproductor) {
        System.out.println("  Iniciando reproducción…");
        reproductor.setEstado(new EstadoReproduciendo());
    }

    /**
     * No es posible pausar cuando el reproductor está detenido.
     */
    @Override
    public void pause(ReproductorMusica reproductor) {
        System.out.println("  No se puede pausar: está detenido.");
    }

    /**
     * El reproductor ya está detenido; no hay nada que detener.
     */
    @Override
    public void stop(ReproductorMusica reproductor) {
        System.out.println("️  Ya estaba detenido.");
    }

    /**
     * Saltar de pista desde estado detenido inicia la reproducción
     * y transiciona al estado {@link EstadoReproduciendo}.
     */
    @Override
    public void next(ReproductorMusica reproductor) {
        System.out.println("️  Saltar pista y reproducir.");
        reproductor.setEstado(new EstadoReproduciendo());
    }
}