package ru.practicum.android.diploma.common.data.db

import androidx.room.ProvidedTypeConverter
import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import ru.practicum.android.diploma.common.data.Address
import ru.practicum.android.diploma.common.data.Contacts
import ru.practicum.android.diploma.common.data.Employer
import ru.practicum.android.diploma.common.data.Employment
import ru.practicum.android.diploma.common.data.Experience
import ru.practicum.android.diploma.common.data.FilterArea
import ru.practicum.android.diploma.common.data.FilterIndustry
import ru.practicum.android.diploma.common.data.Salary
import ru.practicum.android.diploma.common.data.Schedule

@ProvidedTypeConverter
class DbTypeConverter(private val gson: Gson) {
    @TypeConverter
    fun fromSalary(obj: Salary?): String = gson.toJson(obj)

    @TypeConverter
    fun toSalary(value: String): Salary? = gson.fromJson(value, Salary::class.java)

    @TypeConverter
    fun fromAddress(obj: Address?): String = gson.toJson(obj)

    @TypeConverter
    fun toAddress(value: String): Address? = gson.fromJson(value, Address::class.java)

    @TypeConverter
    fun fromExperience(obj: Experience?): String = gson.toJson(obj)

    @TypeConverter
    fun toExperience(value: String): Experience? = gson.fromJson(value, Experience::class.java)

    @TypeConverter
    fun fromSchedule(obj: Schedule?): String = gson.toJson(obj)

    @TypeConverter
    fun toSchedule(value: String): Schedule? = gson.fromJson(value, Schedule::class.java)

    @TypeConverter
    fun fromEmployment(obj: Employment?): String = gson.toJson(obj)

    @TypeConverter
    fun toEmployment(value: String): Employment? = gson.fromJson(value, Employment::class.java)

    @TypeConverter
    fun fromContacts(obj: Contacts?): String = gson.toJson(obj)

    @TypeConverter
    fun toContacts(value: String): Contacts? = gson.fromJson(value, Contacts::class.java)

    @TypeConverter
    fun fromEmployer(obj: Employer): String = gson.toJson(obj)

    @TypeConverter
    fun toEmployer(value: String): Employer = gson.fromJson(value, Employer::class.java)

    @TypeConverter
    fun fromFilterArea(obj: FilterArea): String = gson.toJson(obj)

    @TypeConverter
    fun toFilterArea(value: String): FilterArea = gson.fromJson(value, FilterArea::class.java)

    @TypeConverter
    fun fromFilterIndustry(obj: FilterIndustry): String = gson.toJson(obj)

    @TypeConverter
    fun toFilterIndustry(value: String): FilterIndustry = gson.fromJson(value, FilterIndustry::class.java)

    @TypeConverter
    fun fromStringList(obj: List<String>): String = gson.toJson(obj)

    @TypeConverter
    fun toStringList(value: String): List<String> = gson.fromJson(value, object : TypeToken<List<String>>() {}.type)
}
