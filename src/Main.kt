interface DataSource<out T>{
    fun getData(): T
}
class StringSource(private val data: String) : DataSource<String> {
    override fun getData(): String = data
}
class NumberSource(private val data: Int) : DataSource<Int> {
    override fun getData(): Int = data
}
fun printData(source: DataSource<Any>) {
    val data = source.getData()
    println("Данные: $data (тип: ${data::class.simpleName})")
}
fun main() {
    val stringSource = StringSource("Hello World")
    val numberSource = NumberSource(42)

    printData(stringSource)
    printData(numberSource)

   val sources : List<DataSource<Any>> = listOf(stringSource, numberSource)
    println("\nВсе данные:")
    sources.forEach {printData(it)}
}