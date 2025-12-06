// Базовая модель дополнительного сервиса пиццерии
interface PizzaService {
    // Влияние на итоговый чек
    var priceDiff : Double

    // Показать статистику
    fun displayStats()

    // Предложить сервис
    fun offerService()
}