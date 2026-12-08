package info.firozansari.stringcalculator

class NegativeNumbersNotAllowedException(val negatives: List<Int>) :
    IllegalArgumentException("Negatives not allowed: ${negatives.joinToString(", ")}")
