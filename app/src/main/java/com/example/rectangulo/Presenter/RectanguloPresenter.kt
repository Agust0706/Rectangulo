package com.example.rectangulo.presenter

import com.example.rectangulo.contract.RectanguloContract

class RectanguloPresenter(
    private val view: RectanguloContract.View,
    private val model: RectanguloContract.Model
) : RectanguloContract.Presenter {

    override fun calcularArea(base: Float, altura: Float) {
        if (model.validarRectangulo(base, altura)) {
            view.showArea(model.calcularArea(base, altura))
        } else {
            view.showError()
        }
    }

    override fun calcularPerimetro(base: Float, altura: Float) {
        if (model.validarRectangulo(base, altura)) {
            view.showPerimetro(model.calcularPerimetro(base, altura))
        } else {
            view.showError()
        }
    }

    override fun calcularTipoRectangulo(base: Float, altura: Float) {
        if (model.validarRectangulo(base, altura)) {
            view.showTipoRectangulo(model.calcularTipoRectangulo(base, altura))
        } else {
            view.showError()
        }
    }
}
