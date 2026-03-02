fun main()
{
    val teachers = Array(3) {i->Teacher()}
    for(i in 0..2) {print("Введите имя учителя ${i+1}")
    teachers[i].FIO = readln()!!
    }
    for(i in 0..2) {print("Введите предмет учителя ${i+1}")
        teachers[i].subject = readln()!!
    }
    for(i in 0..2) {print("Введите опыт учителя ${i+1}")
        teachers[i].exp = readln()!!.toInt()
    }
    println("Список учителей:")
    for (i in 0..2)
    {
        teachers[i].InfoTeacher()
        teachers[i].Opit()
        teachers[i].NewSubj("Физика")
    }

}