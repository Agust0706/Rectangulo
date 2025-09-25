package com.example.rectangulo.model

import com.example.rectangulo.contract.RectanguloContract

class RectanguloModel : RectanguloContract.Model {

    override fun calcularArea(base: Float, altura: Float): Float {
        return base * altura
    }

    override fun calcularPerimetro(base: Float, altura: Float): Float {
        return 2 * (base + altura)
    }

    override fun calcularTipoRectangulo(base: Float, altura: Float): String {
        if (base == altura)
            return "Cuadrado"
        else
            return "Rectángulo"
    }

    override fun validarRectangulo(base: Float, altura: Float): Boolean {
        return base > 0 && altura > 0
    }
}
