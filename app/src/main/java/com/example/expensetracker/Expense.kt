package com.example.expensetracker

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expenses")
data class Expense(
    @PrimaryKey(autoGenerate = true)
    val id: Int =0,
    val date: String,
    val expenseCategory: String,
    val expenseDetails: String,
    val expenseAmount: String
)
