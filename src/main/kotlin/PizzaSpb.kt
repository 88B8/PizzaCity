// Модель сущности пиццерии в Санкт-Петербурге
class PizzaSpb(neapolitanPizzaPrice : Double, romanPizzaPrice : Double,
    sicilianPizzaPrice : Double, tyroleanPizzaPrice : Double) : PizzaCity(
        neapolitanPizzaPrice, romanPizzaPrice,
        sicilianPizzaPrice, tyroleanPizzaPrice)
{
    init {
        services.add(DrinkService(200.00))
    }

    override fun neopolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Спасибо за покупку неаполитанской пиццы в Санкт-Петербурге")
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Спасибо за покупку римской пиццы в Санкт-Петербурге")
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Санкт-Петербурге")
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Спасибо за покупку тирольской пиццы в Санкт-Петербурге")
    }
}