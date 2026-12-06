package ru.practicum.android.diploma.search.data.impl

import android.content.SharedPreferences
import androidx.core.content.edit
import ru.practicum.android.diploma.search.domain.api.FilterRepository
import ru.practicum.android.diploma.search.domain.models.SearchFilters

class FilterRepositoryImpl(
    private val sharedPreferences: SharedPreferences,
) : FilterRepository {

    override fun getFilters(): SearchFilters {
        val salary = if (sharedPreferences.contains(KEY_SALARY)) {
            sharedPreferences.getInt(KEY_SALARY, 0)
        } else {
            null
        }

        val onlyWithSalary = sharedPreferences.getBoolean(
            KEY_ONLY_WITH_SALARY,
            false,
        )

        return SearchFilters(
            salary = salary,
            onlyWithSalary = onlyWithSalary,
        )
    }

    override fun saveFilters(filters: SearchFilters) {
        sharedPreferences.edit {
            if (filters.salary != null) {
                putInt(KEY_SALARY, filters.salary)
            } else {
                remove(KEY_SALARY)
            }

            putBoolean(
                KEY_ONLY_WITH_SALARY,
                filters.onlyWithSalary,
            )
        }
    }

    override fun clearFilters() {
        sharedPreferences.edit {
            remove(KEY_SALARY)
            remove(KEY_ONLY_WITH_SALARY)
        }
    }

    companion object {
        private const val KEY_SALARY = "filter_salary"
        private const val KEY_ONLY_WITH_SALARY = "filter_only_with_salary"
    }
}
