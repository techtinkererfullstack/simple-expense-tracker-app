package com.example.expensetracker

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update


@Dao
interface ExpenseDao {
    @Insert
    fun insert(expense: Expense)
    @Query("SELECT * FROM expenses")
    fun getAllExpenses(): List<Expense>
    @Delete
    fun delete(expense: Expense)
    @Update
    fun update(expense: Expense)
}

