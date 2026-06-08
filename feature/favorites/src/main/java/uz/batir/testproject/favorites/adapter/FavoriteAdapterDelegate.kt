package uz.batir.testproject.favorites.adapter

import com.hannesdorfmann.adapterdelegates4.dsl.adapterDelegateViewBinding
import uz.batir.testproject.home.R
import uz.batir.testproject.home.databinding.ItemCourseBinding
import uz.batir.testproject.presentation.CourseUiModel

private val bannerColors = listOf(
    0xFFC25E23.toInt(),
    0xFF3A6EA5.toInt(),
    0xFF2E8B57.toInt(),
    0xFF8B4513.toInt(),
    0xFF4B0082.toInt()
)

internal fun favoriteAdapterDelegate(onLikeClick: (CourseUiModel) -> Unit) =
    adapterDelegateViewBinding<CourseUiModel, CourseUiModel, ItemCourseBinding>(
        viewBinding = { layoutInflater, parent ->
            ItemCourseBinding.inflate(layoutInflater, parent, false)
        }
    ) {
        bind {
            binding.btnBookmark.setOnClickListener { onLikeClick(item) }

            binding.tvTitle.text = item.title
            binding.tvDescription.text = item.description
            binding.tvPrice.text = item.price
            binding.tvRate.text = item.rate
            binding.tvDate.text = item.date

            binding.btnBookmark.setImageResource(item.bookmarkIconRes)

            val pos = bindingAdapterPosition.coerceAtLeast(0)
            binding.ivBanner.setBackgroundColor(bannerColors[pos % bannerColors.size])
        }
    }
