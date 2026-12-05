package ru.practicum.android.diploma.search.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.details.ui.DetailFragment

class SearchFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                Search(
                    onFilterClick = { findNavController().navigate(R.id.action_searchFragment_to_filterFragment) },
                    onJobClick = {
                        findNavController().navigate(
                            R.id.action_searchFragment_to_detailFragment,
                            DetailFragment.createArgs("0029ca08-25f9-3cd5-9db0-1e2132504d70")
                        )
                    }
                )
            }
        }
    }
}
