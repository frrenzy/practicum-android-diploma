package ru.practicum.android.diploma.search.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import org.koin.androidx.viewmodel.ext.android.activityViewModel
import ru.practicum.android.diploma.common.ui.theme.PracticumAndroidDiplomaTheme
import ru.practicum.android.diploma.search.presentation.SearchViewModel

class FilterFragment : Fragment() {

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
                    val filters by viewModel.filters.collectAsState()

                    Filters(
                        filters = filters,
                        onSalaryChanged = viewModel::onSalaryChanged,
                        onClearSalary = viewModel::clearSalary,
                        onOnlyWithSalaryChanged = viewModel::onOnlyWithSalaryChanged,
                        onApplyClick = {
                            viewModel.applyFilters()
                            findNavController().popBackStack()
                        },
                        onResetClick = viewModel::resetFilters,
                        onBackClick = {
                            findNavController().popBackStack()
                        },
                    )
                }
            }
        }
    }
}
