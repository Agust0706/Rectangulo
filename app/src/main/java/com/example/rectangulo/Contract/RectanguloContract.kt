package com.example.rectangulo.contract

interface RectanguloContract {

    interface View {
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showTipoRectangulo(tipo: String)
        fun showError()
    }

    interface Model {
        fun calcularArea(base: Float, altura: Float): Float
        fun calcularPerimetro(base: Float, altura: Float): Float
        fun calcularTipoRectangulo(base: Float, altura: Float): String
        fun validarRectangulo(base: Float, altura: Float): Boolean
    }

    interface Presenter {
        fun calcularArea(base: Float, altura: Float)
        fun calcularPerimetro(base: Float, altura: Float)
        fun calcularTipoRectangulo(base: Float, altura: Float)
    }
}
