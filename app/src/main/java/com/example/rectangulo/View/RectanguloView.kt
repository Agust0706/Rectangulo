package com.example.rectangulo.view

import com.example.rectangulo.contract.RectanguloContract

class RectanguloView : RectanguloContract.View {

    private lateinit var presenter: RectanguloContract.Presenter

    fun setPresenter(presentador: RectanguloContract.Presenter) {
        presenter = presentador
    }

    fun inicio() {
        println("--- Calculadora de Rectángulos ---")
        println("Captura la base:")
        val base = readln().toFloat()
        println("Captura la altura:")
        val altura = readln().toFloat()

        println("... Menú de opciones ...")
        println("[1] Calcular Área")
        println("[2] Calcular Perímetro")
        println("[3] Determinar Tipo de Rectángulo")
        println("[4] Salir")
        val op: String = readln().toString()

        when (op) {
            "1" -> presenter.calcularArea(base, altura)
            "2" -> presenter.calcularPerimetro(base, altura)
            "3" -> presenter.calcularTipoRectangulo(base, altura)
            "4" -> return
        }
    }

    override fun showArea(area: Float) {
        println("El Área del rectángulo es: $area m2")
    }

    override fun showPerimetro(perimetro: Float) {
        println("El Perímetro del rectángulo es: $perimetro")
    }

    override fun showTipoRectangulo(tipo: String) {
        println("El tipo de figura es: $tipo")
    }

    override fun showError() {
        println("Los valores no forman un rectángulo")
    }
}
