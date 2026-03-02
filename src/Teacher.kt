class Teacher(
    var FIO: String="",
    var exp:Int=0,
    var subject:String="",
    ) {
fun InfoTeacher()
{
    println("Учитель: $FIO,Предмет: $subject, Опыт: $exp.")
}
fun NewSubj(newsubj:String)
{
    subject = newsubj
    println("Учитель $FIO теперь преподает предмет $subject")
}
fun Opit()
{
    if (exp>=0 && exp<=80) {
        when (exp) {
            in 0..4 -> println("Начинающий учитель")
            in 5..9 -> println("Средний учитель")
            in 10..15 -> println("Опытный учитель")
            else -> println("Очень опытный учитель")
        }
    }
    else {
        println("Вы не учитель")}
}

}