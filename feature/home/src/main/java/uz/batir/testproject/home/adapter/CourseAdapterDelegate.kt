package uz.batir.testproject.home.adapter

import com.hannesdorfmann.adapterdelegates4.dsl.adapterDelegateViewBinding
import uz.batir.testproject.home.databinding.ItemCourseBinding
import uz.batir.testproject.presentation.CourseUiModel

internal fun courseAdapterDelegate(
    onLikeClick: (CourseUiModel) -> Unit
) = adapterDelegateViewBinding<CourseUiModel, CourseUiModel, ItemCourseBinding>(
    viewBinding = { layoutInflater, parent ->
        ItemCourseBinding.inflate(
            layoutInflater,
            parent,
            false
        )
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
