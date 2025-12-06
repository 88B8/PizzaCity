import kotlin.system.exitProcess

fun main() {
    val pizzaSpb = PizzaSpb(
        175.0, 241.5,
        167.5, 215.0
    )

    val pizzaMoscow = PizzaMoscow(
        215.0, 250.5,
        180.5, 240.0
    )

    while (true) {
        println("Добрый день! Выберите город")
        println("1. Москва\n2. Санкт-Петербург\n0. Выход из программы")

        val currentPizzaCity: PizzaCity = when (readln()) {
            "1" -> pizzaMoscow
            "2" -> pizzaSpb
            "0" -> break
            else -> {
                println("ERROR")
                continue
            }
        }

        println("Выберите пиццу:")
        println("1. Неаполитанская пицца\n2. Римская пицца\n3. Сицилийская пицца\n4. Тирольская пицца\n0. Показать статистику")

        selectPizza(currentPizzaCity)
    }
}

private fun selectPizza(currentPizzaCity: PizzaCity) {
    when (readln()) {
        "1" -> {
            currentPizzaCity.neopolitanPizzaSale()
            currentPizzaCity.offerExtraService()
        }

        "2" -> {
            currentPizzaCity.romanPizzaSale()
            currentPizzaCity.offerExtraService()
        }

        "3" -> {
            currentPizzaCity.sicilianPizzaSale()
            currentPizzaCity.offerExtraService()
        }

        "4" -> {
            currentPizzaCity.tyroleanPizzaSale()
            currentPizzaCity.offerExtraService()
        }

        "0" -> currentPizzaCity.showStatistics()
        else -> {
            println("ERROR")
            exitProcess(1)
        }
    }
}