package com.example.inventoryappmultimod.feature.movement.domain.model

object StockCalculator {

    fun calculateNewWeightedAverageCost(
        currentStock: Double,
        currentWeightedAverageCost: Double,
        quantity: Double,
        entryCost: Double
    ): Double =
        if (currentStock == 0.0) {
            entryCost
        } else {
            ((currentStock * currentWeightedAverageCost) + (quantity * entryCost)) /
                (currentStock + quantity)
        }

    fun calculateProfit(
        quantity: Double,
        salePrice: Double,
        weightedAverageCost: Double
    ): Double = quantity * (salePrice - weightedAverageCost)
}
