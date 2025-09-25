package com.example.rectangulo

import com.example.rectangulo.model.RectanguloModel
import com.example.rectangulo.presenter.RectanguloPresenter
import com.example.rectangulo.view.RectanguloView

fun main() {
    val vista = RectanguloView()
    val modelo = RectanguloModel()
    val presentador = RectanguloPresenter(vista, modelo)
    vista.setPresenter(presentador)

    println("Punto de entrada...")
    vista.inicio()
}
