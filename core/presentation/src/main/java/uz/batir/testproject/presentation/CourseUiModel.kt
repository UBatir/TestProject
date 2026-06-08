package uz.batir.testproject.presentation

import uz.batir.testproject.domain.model.Course
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Locale

data class CourseUiModel(
    val id: Int,
    val title: String,
    val description: String,
    val price: String,
    val rate: String,
    val date: String,
    val hasLike: Boolean,
    val bookmarkIconRes: Int
)

private val priceFormatter = NumberFormat.getNumberInstance(Locale.forLanguageTag("ru-RU"))

fun Course.toUiModel(bookmarkFilledRes: Int, bookmarkOutlineRes: Int) = CourseUiModel(
    id = id,
    title = title,
    description = text,
    price = price.formatPrice(),
    rate = rate,
    date = startDate.formatToRussianDate(),
    hasLike = hasLike,
    bookmarkIconRes = if (hasLike) bookmarkFilledRes else bookmarkOutlineRes
)

private fun String.formatPrice(): String {
    val amount = replace(" ", "").toLongOrNull() ?: return "$this ₽"
    return "${priceFormatter.format(amount)} ₽"
}

private val dateInputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
private val dateOutputFormat = SimpleDateFormat("d MMMM yyyy", Locale.forLanguageTag("ru-RU"))

private fun String.formatToRussianDate(): String {
    return try {
        val date = dateInputFormat.parse(this) ?: return this
        dateOutputFormat.format(date).replaceFirstChar { it.uppercaseChar() }
    } catch (_: Exception) {
        this
    }
}