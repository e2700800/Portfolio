fun main() {
    print("Please enter your name: ")
    val name = readln()
    print("Please enter your age: ")
    val age = readln().toInt()
    print("Please select a movie rating. " +
            "Choose between G, PG, PG-13, R, or NC-17: ")
    val rating = readln().trim().uppercase()
    if (age < 0) {
        println("Please enter an age of zero or greater.")
    } else if (rating == "G") {
        println("Congratulations, $name. " +
                "You ARE allowed to see the movie.")
    } else if (rating == "PG") {
        println("$name, you are allowed to see the movie, " +
                "but parental guidance is suggested.")
        println("Some material may not be suitable for children.")
    } else if (rating == "PG-13") {
        if (age >= 13) {
            println("Congratulations, $name. " +
                    "You ARE allowed to see the movie.")
        } else {
            println("Sorry, $name. You are not old enough to watch " +
                    "the movie without parental guidance.")
            println("Some material may be inappropriate " +
                    "for children under 13.")
        }
    } else if (rating == "R") {
        if (age >= 17) {
            println("Congratulations, $name. " +
                    "You ARE allowed to see the movie.")
        } else {
            println("Sorry, $name. You cannot watch this movie " +
                    "without a parent or adult guardian accompanying you.")
            println("R-rated movies contain adult material that " +
                    "may be inappropriate for viewers under 17.")
        }
    } else if (rating == "NC-17") {
        if (age >= 18) {
            println("Congratulations, $name. " +
                    "You ARE allowed to see the movie.")
        } else {
            println("Sorry, $name. You are too young to watch this movie.")
            println("NC-17 movies contain adult content. No one 17 " +
                    "or younger is admitted, even with a parent.")
        }
    } else {
        println("Invalid rating. " +
                "Please enter G, PG, PG-13, R, or NC-17.")
    }
}
