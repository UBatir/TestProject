package uz.batir.testproject.favorites.adapter

import androidx.recyclerview.widget.DiffUtil
import com.hannesdorfmann.adapterdelegates4.ListDelegationAdapter
import uz.batir.testproject.presentation.CourseUiModel

internal class FavoritesAdapter(
    onLikeClick: (CourseUiModel) -> Unit
) : ListDelegationAdapter<List<CourseUiModel>>(favoriteAdapterDelegate(onLikeClick)) {

    fun submitList(newList: List<CourseUiModel>) {
        val oldList = items.orEmpty()

        val diff = DiffUtil.calculateDiff(object : DiffUtil.Callback() {
            override fun getOldListSize() = oldList.size
            override fun getNewListSize() = newList.size

            override fun areItemsTheSame(oldPos: Int, newPos: Int) =
                oldList[oldPos].id == newList[newPos].id

            override fun areContentsTheSame(oldPos: Int, newPos: Int) =
                oldList[oldPos] == newList[newPos]
        })

        items = newList
        diff.dispatchUpdatesTo(this)
    }
}
