package ru.practicum.android.diploma.search.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import org.koin.androidx.viewmodel.ext.android.activityViewModel
import ru.practicum.android.diploma.R
import ru.practicum.android.diploma.common.ui.theme.PracticumAndroidDiplomaTheme
import ru.practicum.android.diploma.details.ui.DetailFragment
import ru.practicum.android.diploma.search.presentation.PaginationError
import ru.practicum.android.diploma.search.presentation.SearchViewModel

class SearchFragment : Fragment() {

    private val viewModel: SearchViewModel by activityViewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(
                ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
            )

            setContent {
                PracticumAndroidDiplomaTheme {
                    val query by viewModel.searchQuery.collectAsState()
                    val state by viewModel.state.collectAsState()
                    val filters by viewModel.filters.collectAsState()
                    val context = LocalContext.current

                    LaunchedEffect(Unit) {
                        viewModel.loadFilters()
                    }

                    LaunchedEffect(viewModel) {
                        viewModel.paginationError.collect { error ->
                            val message = when (error) {
                                PaginationError.NO_INTERNET ->
                                    R.string.search_pagination_no_internet

                                PaginationError.SERVER_ERROR ->
                                    R.string.search_pagination_error
                            }

                            Toast.makeText(
                                context,
                                message,
                                Toast.LENGTH_SHORT,
                            ).show()
                        }
                    }

                    Search(
                        query = query,
                        state = state,
                        hasFilters = filters.hasFilters,
                        onQueryChanged = viewModel::onSearchQueryChanged,
                        onClearClick = viewModel::clearSearch,
                        onFilterClick = {
                            findNavController().navigate(
                                R.id.action_searchFragment_to_filterFragment
                            )
                        },
                        onJobClick = { vacancyId ->
                            findNavController().navigate(
                                R.id.action_searchFragment_to_detailFragment,
                                DetailFragment.createArgs(vacancyId),
                            )
                        },
                        onLoadNextPage = viewModel::loadNextPage,
                    )
                }
            }
        }
    }
}
