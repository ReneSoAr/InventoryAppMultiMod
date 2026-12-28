package com.example.inventoryappmultimod.feature.movement.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class StockCalculatorTest {

    @Test
    fun `WAC uses entry cost when current stock is zero`() {
        val result = StockCalculator.calculateNewWeightedAverageCost(
            currentStock = 0.0,
            currentWeightedAverageCost = 0.0,
            quantity = 4.0,
            entryCost = 10.0
        )

        assertEquals(10.0, result, 0.0)
    }

    @Test
    fun `WAC is weighted average when stock exists`() {
        val result = StockCalculator.calculateNewWeightedAverageCost(
            currentStock = 10.0,
            currentWeightedAverageCost = 5.0,
            quantity = 10.0,
            entryCost = 15.0
        )

        assertEquals(10.0, result, 0.0)
    }

    @Test
    fun `WAC handles fractional quantities`() {
        val result = StockCalculator.calculateNewWeightedAverageCost(
            currentStock = 5.0,
            currentWeightedAverageCost = 10.0,
            quantity = 4.0,
            entryCost = 12.0
        )

        assertEquals((5.0 * 10.0 + 4.0 * 12.0) / 9.0, result, 0.0001)
    }

    @Test
    fun `profit is quantity times price minus cost`() {
        val result = StockCalculator.calculateProfit(
            quantity = 2.0,
            salePrice = 20.0,
            weightedAverageCost = 10.0
        )

        assertEquals(20.0, result, 0.0)
    }

    @Test
    fun `profit can be negative when sold below cost`() {
        val result = StockCalculator.calculateProfit(
            quantity = 3.0,
            salePrice = 5.0,
            weightedAverageCost = 10.0
        )

        assertEquals(-15.0, result, 0.0)
    }
}
