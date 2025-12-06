// Сервис скидки при наличии фото чека
class CheckPhotoService(private var saleAmount : Double) : PizzaService {
    private var photoCount = 0
    override var priceDiff: Double
        get() = -calculatePriceDiff()
        set(value) {}

    override fun displayStats() {
        println("Применено скидок: $photoCount (${calculatePriceDiff()}р)")
    }

    override fun offerService() {
        println("У вас есть фотография чека?")

        println("1. Да\n2. Нет")

        if (readln() == "1") {
            println("Вам будет скидка $saleAmount рублей с покупки")
            photoCount++
        }
    }

    private fun calculatePriceDiff() : Double {
        return photoCount * saleAmount
    }
}