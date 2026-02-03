fun  main() {
    val num = listOf(1, 2, 3, 2, 4, 3)
    val mNum = num.distinct().toMutableList()
    mNum.add(10)
    val result = mNum.toList()
    println(result)


    val counts = words()
}


fun words(): Map<String, Int> {
    val words = listOf(
        "apple", "banana", "apple",
        "orange", "banana", "apple"
    )
    val wordCount = mutableMapOf<String, Int>()
    for (word in words) {
        wordCount[word] = wordCount.getOrDefault(word, 0) + 1
    }
    val replayWords = mutableSetOf<String>()
    for((word, count) in wordCount) {
        if (count > 1) {
            replayWords.add(word)
        }
    }
    println("Количество вхождений: $wordCount")
    println("Слова, встречающиеся более одного раза: $replayWords")

    return wordCount
}
