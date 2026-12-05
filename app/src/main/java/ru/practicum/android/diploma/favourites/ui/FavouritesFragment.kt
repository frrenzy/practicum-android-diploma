package ru.practicum.android.diploma.favourites.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.ui.theme.PracticumAndroidDiplomaTheme
import ru.practicum.android.diploma.details.ui.DetailFragment

class FavouritesFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val openJobDetail = { findNavController().navigate(R.id.action_favouritesFragment_to_detailFragment) }
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                PracticumAndroidDiplomaTheme {
                    Favourites { jobId ->
                        findNavController().navigate(
                            R.id.action_favouritesFragment_to_detailFragment,
                            DetailFragment.createArgs(jobId)
                        )
                    }
                }
            }
        }
    }
}
