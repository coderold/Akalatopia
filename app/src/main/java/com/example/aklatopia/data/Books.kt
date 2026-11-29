package com.example.aklatopia.data

import com.example.aklatopia.R
import kotlinx.serialization.Serializable
import kotlin.collections.List

@Serializable
data class BookCategory(val displayName: String, val totalBooks: Int) {
    companion object {
        val CULTURES_AND_TRADITIONS = BookCategory("Cultures and Traditions", 14)
        val EDUCATIONAL_LEARNING = BookCategory("Educational Learning", 12)
        val POETRY_AND_RHYMES = BookCategory("Poetry and Rhymes", 15)
        val SCIENCE_FICTION = BookCategory("Science Fiction", 5)
        val FABLES = BookCategory("Fables", 9)
        val FOLKLORE = BookCategory("Folklore/Tales", 20)

        val allCategories = listOf(
            CULTURES_AND_TRADITIONS,
            EDUCATIONAL_LEARNING,
            POETRY_AND_RHYMES,
            SCIENCE_FICTION,
            FABLES,
            FOLKLORE
        ).also {
            require(it.all { category -> category.displayName.isNotBlank() }) {
                "Invalid category found in allCategories list"
            }
        }
    }   
}

data class Book(
    val id: Int,
    val title: String,
    val cover: Int,
    val desc: String,
    val year: String,
    val author: String,
    val category: BookCategory,
    val synopsis: String,
    val ratings: Double,
    val totalRatings: Int,
    val totalReviews: Int,
)
