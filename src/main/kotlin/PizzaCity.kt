// Базовая модель сущности пиццерии
abstract class PizzaCity(
    private val neapolitanPizzaPrice : Double, private val romanPizzaPrice : Double,
    private val sicilianPizzaPrice : Double, private val tyroleanPizzaPrice : Double,
    )
{
    protected val services = mutableListOf<PizzaService>()

    var neapolitanPizzaCount = 0
    var romanPizzaCount = 0
    var sicilianPizzaCount = 0
    var tyroleanPizzaCount = 0

    abstract fun neopolitanPizzaSale()
    abstract fun romanPizzaSale()
    abstract fun sicilianPizzaSale()
    abstract fun tyroleanPizzaSale()

    fun offerExtraService() {
        for (service in services) {
            service.offerService()
        }
    }

    fun showStatistics() {
        println("Продано сицилийской пиццы: $sicilianPizzaCount")
        println("Продано римской пиццы: $romanPizzaCount")
        println("Продано неаполитанской пиццы: $neapolitanPizzaCount")
        println("Продано тирольской пиццы: $tyroleanPizzaCount")

        var money = neapolitanPizzaCount * neapolitanPizzaPrice + romanPizzaCount * romanPizzaPrice
            + sicilianPizzaCount * sicilianPizzaPrice + tyroleanPizzaCount * tyroleanPizzaPrice

        for (service in services) {
            money += service.priceDiff
        }

        for (service in services) {
            service.displayStats()
        }

        println("Всего заработано денег: $money")
    }
}