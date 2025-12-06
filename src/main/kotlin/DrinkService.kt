class DrinkService(private var drinkPrice : Double) : PizzaService {
    private var drinkCount = 0

    override var priceDiff: Double
        get() = calculatePriceDiff()
        set(value) {}

    override fun displayStats() {
        val total = drinkCount * drinkPrice
        println("Прибыль с напитков: $total")
    }

    override fun offerService() {
        println("Вы будете кофе?")
        println("1. Да\n2. Нет")

        if (readln() == "1") {
            println("С вас $drinkPrice рублей")
            drinkCount++
        }
    }

    private fun calculatePriceDiff(): Double {
        return drinkPrice * drinkCount
    }
}