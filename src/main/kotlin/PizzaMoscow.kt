// Модель сущности пиццерии в Санкт-Петербурге
class PizzaMoscow(neapolitanPizzaPrice : Double, romanPizzaPrice : Double,
               sicilianPizzaPrice : Double, tyroleanPizzaPrice : Double) : PizzaCity(
    neapolitanPizzaPrice, romanPizzaPrice,
    sicilianPizzaPrice, tyroleanPizzaPrice)
{
    init {
        services.add(CheckPhotoService(50.00))
    }

    override fun neopolitanPizzaSale() {
        neapolitanPizzaCount++
        println("Спасибо за покупку неаполитанской пиццы в Москве")
    }

    override fun romanPizzaSale() {
        romanPizzaCount++
        println("Спасибо за покупку римской пиццы в Москве")
    }

    override fun sicilianPizzaSale() {
        sicilianPizzaCount++
        println("Спасибо за покупку сицилийской пиццы в Москве")
    }

    override fun tyroleanPizzaSale() {
        tyroleanPizzaCount++
        println("Спасибо за покупку тирольской пиццы в Москве")
    }
}