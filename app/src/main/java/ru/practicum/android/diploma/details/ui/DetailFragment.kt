package ru.practicum.android.diploma.details.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import ru.practicum.android.diploma.common.ui.theme.PracticumAndroidDiplomaTheme

class DetailFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val jobId = getJobIdFromArgs() ?: ""

        return ComposeView(requireActivity()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                PracticumAndroidDiplomaTheme {
                    Detail(jobId = jobId) { findNavController().navigateUp() }
                }
            }
        }
    }

    private fun getJobIdFromArgs() = requireArguments().getString(JOB_ID_KEY)

    companion object {
        private const val JOB_ID_KEY = "job_id"

        fun createArgs(jobId: String) = Bundle().apply {
            putString(JOB_ID_KEY, jobId)
        }
    }
}
