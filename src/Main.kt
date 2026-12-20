fun main() {
    val name = "Kotlin"
    val sumtime: Int = 3660
    fun timone(visittime: Int, text: String) {
        return if (0 < visittime && visittime < 60) {
            println(" ${text}")
        } else if (60 < visittime && visittime < 60 * 60) {
            return println(" ${text}")
        } else if (60 * 60 < visittime && visittime < 60 * 60 * 24) {
            return println("${text}")
        } else if (60 * 60 * 24 < visittime && visittime < 60 * 60 * 24 * 2) {
            return println(" ${text}")
        } else if (60 * 60 * 24 < visittime && visittime < 60 * 60 * 24 * 3) {
            return println(" ${text}")

        } else {

            print("Был(а) давно")
        }
    }

    fun textminute(summsec: Int): String {
        val minute = summsec / 60
        val extminute = when (minute) {
            1, 21, 31, 41, 51 -> "Был(а)  $minute минуту назад"
            2, 22, 32, 42, 52 -> "Был(а) в $minute минуты назад"
            5, 25, 35, 45, 55 -> "Был(а) в $minute минут назад"
            11, 12, 13, 14 -> "Был(а) в $minute минут назад"
            else -> "Был(а) в $minute минуты назад"

        }
        return extminute
    }

    fun texthour(summsec: Int): String {
        val hour = summsec / 3600
        val exthour = when (hour) {
            1, 21 -> "Был(а)  $hour час назад"
            2, 3, 4, 22, 23, 24 -> "Был(а)  $hour часа назад"
            5 - 20 -> "Был(а)  $hour часов назад"
            else -> "Был(а) $hour часов назад"
        }
        return exthour
    }

    fun choicetime(sumtime: Int): String {
        return if (sumtime < 3600) {
            textminute(summsec = sumtime)
        } else {
            texthour(summsec = sumtime)

        }

    }

    var text = choicetime(sumtime)

    timone(visittime = sumtime, text = text)

}
